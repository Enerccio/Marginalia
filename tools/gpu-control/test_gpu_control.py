"""Tests of gpu_control.py against a stand-in for the Docker daemon (a Unix socket) and a stand-in for the service in the container.

    python3 -m unittest tools/gpu-control/test_gpu_control.py
"""
import json
import os
import socketserver
import tempfile
import threading
import time
import unittest
import urllib.error
import urllib.request
from http.server import BaseHTTPRequestHandler, HTTPServer, ThreadingHTTPServer

os.environ["GPU_CONTROL_TOKEN"] = "secret"
os.environ["START_TIMEOUT"] = "5"
import gpu_control  # noqa: E402


class FakeDocker(socketserver.ThreadingMixIn, socketserver.UnixStreamServer):
    daemon_threads = True

    def __init__(self, path):
        self.containers = {"chatterbox": {"status": "exited", "ready_at": 0.0}}
        self.calls = []
        self.inspect_forbidden = False
        super().__init__(path, FakeDockerHandler)


class FakeDockerHandler(BaseHTTPRequestHandler):
    protocol_version = "HTTP/1.0"

    def log_message(self, *a):
        pass

    def answer(self, code, body=None):
        data = json.dumps(body).encode() if body is not None else b""
        self.send_response(code)
        self.send_header("Content-Length", str(len(data)))
        self.end_headers()
        self.wfile.write(data)

    def do_GET(self):
        self.server.calls.append(("GET", self.path))
        if self.server.inspect_forbidden:
            return self.answer(403, {"message": "forbidden"})
        name = self.path.split("/")[2]
        c = self.server.containers.get(name)
        if c is None:
            return self.answer(404, {"message": "No such container"})
        self.answer(200, {"State": {"Status": c["status"]}})

    def do_POST(self):
        self.server.calls.append(("POST", self.path))
        name, action = self.path.split("?")[0].split("/")[2:4]
        c = self.server.containers.get(name)
        if c is None:
            return self.answer(404, {"message": "No such container"})
        if action == "start":
            if c["status"] == "running":
                return self.answer(304)
            c["status"], c["ready_at"] = "running", time.monotonic() + 0.5   # the service needs a moment
            return self.answer(204)
        if action == "restart":
            c["status"], c["ready_at"], c["hung"] = "running", time.monotonic() + 0.3, False
            return self.answer(204)
        if action == "stop":
            if c["status"] != "running":
                return self.answer(304)
            c["status"] = "exited"
            return self.answer(204)
        self.answer(404)


class ServiceHandler(BaseHTTPRequestHandler):
    """The health url of the service in the container: 200 once the container says it is ready."""
    docker = None

    def log_message(self, *a):
        pass

    def do_GET(self):
        c = self.docker.containers["chatterbox"]
        ok = c["status"] == "running" and time.monotonic() >= c["ready_at"] and not c.get("hung")
        self.send_response(200 if ok else 503)
        self.send_header("Content-Length", "0")
        self.end_headers()


class FakeRouter(ThreadingHTTPServer):
    """A llama-server in router mode: GET /models, POST /models/unload (the model leaves memory after a moment)."""

    def __init__(self):
        self.models = {}
        self.unloads = []
        self.loads = []
        self.refuse = False
        self.lock = threading.Lock()
        super().__init__(("127.0.0.1", 0), FakeRouterHandler)

    def state(self, name):
        with self.lock:
            m = self.models[name]
            if m["status"] == "unloading" and time.monotonic() >= m["gone_at"]:
                m["status"] = "unloaded"
            if m["status"] == "loading" and "ready_at" in m and time.monotonic() >= m["ready_at"]:
                m["status"] = "loaded"
            return m["status"]


class FakeRouterHandler(BaseHTTPRequestHandler):
    def log_message(self, *a):
        pass

    def answer(self, code, body):
        data = json.dumps(body).encode()
        self.send_response(code)
        self.send_header("Content-Length", str(len(data)))
        self.end_headers()
        self.wfile.write(data)

    def do_GET(self):
        if self.path != "/models":
            return self.answer(404, {})
        self.answer(200, {"data": [{"id": n, "status": {"value": self.server.state(n)}} for n in list(self.server.models)]})

    def do_POST(self):
        body = json.loads(self.rfile.read(int(self.headers["Content-Length"])))
        name = body["model"]
        if self.path == "/models/load":
            self.server.loads.append(name)
            with self.server.lock:
                self.server.models[name].update(status="loading", ready_at=time.monotonic() + 0.3)
            return self.answer(200, {"success": True})
        self.server.unloads.append((name, self.headers.get("Authorization")))
        if self.server.refuse:
            return self.answer(500, {"error": "no"})
        if self.server.state(name) not in ("loaded", "loading"):
            return self.answer(400, {"error": "model is not loaded"})
        with self.server.lock:
            self.server.models[name].update(status="unloading", gone_at=time.monotonic() + 0.3)
        self.answer(200, {"success": True})


class Servers(unittest.TestCase):
    """The stand-ins and the controller, shared by the test classes."""

    @classmethod
    def setUpClass(cls):
        cls.dir = tempfile.mkdtemp()
        cls.docker = FakeDocker(os.path.join(cls.dir, "docker.sock"))
        threading.Thread(target=cls.docker.serve_forever, daemon=True).start()
        ServiceHandler.docker = cls.docker
        cls.service = ThreadingHTTPServer(("127.0.0.1", 0), ServiceHandler)
        threading.Thread(target=cls.service.serve_forever, daemon=True).start()
        gpu_control.DOCKER_SOCKET = os.path.join(cls.dir, "docker.sock")
        os.environ["GPU_CONTROL_CONTAINERS"] = f"chatterbox=http://127.0.0.1:{cls.service.server_port}/health"
        cls.router = FakeRouter()
        threading.Thread(target=cls.router.serve_forever, daemon=True).start()
        os.environ["GPU_CONTROL_LLAMA"] = f"http://127.0.0.1:{cls.router.server_port}/v1"
        cls.control = ThreadingHTTPServer(("127.0.0.1", 0), gpu_control.Handler)
        threading.Thread(target=cls.control.serve_forever, daemon=True).start()
        cls.base = f"http://127.0.0.1:{cls.control.server_port}"

    @classmethod
    def tearDownClass(cls):
        for server in (cls.control, cls.service, cls.docker, cls.router):
            server.shutdown()

    def call(self, method, path, token="secret", body=None):
        headers = {"X-Control-Token": token} if token else {}
        data = json.dumps(body).encode() if body is not None else None
        request = urllib.request.Request(self.base + path, data=data, method=method, headers=headers)
        try:
            with urllib.request.urlopen(request, timeout=20) as response:
                return response.status, json.loads(response.read())
        except urllib.error.HTTPError as e:
            return e.code, json.loads(e.read())

    def setUp(self):
        self.docker.containers["chatterbox"].update(status="exited", ready_at=0.0, hung=False)
        self.docker.calls.clear()
        self.docker.inspect_forbidden = False
        self.router.models = {"big-32b": {"status": "loaded"}, "joi-4b": {"status": "loaded"},
                              "embed": {"status": "unloaded"}, "other": {"status": "loading"}}
        self.router.unloads.clear()
        self.router.loads.clear()
        self.router.refuse = False
        os.environ.pop("GPU_CONTROL_LLAMA_KEY", None)



class GpuControlTest(Servers):
    def test_start_waits_until_the_service_answers(self):
        started = time.monotonic()
        code, body = self.call("POST", "/chatterbox/start")
        self.assertEqual(200, code)
        self.assertTrue(body["ready"])
        self.assertGreaterEqual(time.monotonic() - started, 0.4)      # not when the container started, when the service was ready

    def test_start_of_a_running_container_is_fine(self):
        self.call("POST", "/chatterbox/start")
        code, _ = self.call("POST", "/chatterbox/start")
        self.assertEqual(200, code)

    def test_stop_returns_when_it_has_exited(self):
        self.call("POST", "/chatterbox/start")
        code, body = self.call("POST", "/chatterbox/stop")
        self.assertEqual((200, "exited"), (code, body["status"]))
        self.assertEqual("exited", self.docker.containers["chatterbox"]["status"])
        self.assertEqual(200, self.call("POST", "/chatterbox/stop")[0])        # stopping a stopped one is fine

    def test_status(self):
        self.assertEqual((200, False), (lambda r: (r[0], r[1]["ready"]))(self.call("GET", "/chatterbox/status")))
        self.call("POST", "/chatterbox/start")
        self.assertTrue(self.call("GET", "/chatterbox/status")[1]["ready"])

    def test_a_bad_token_is_refused_and_nothing_is_called(self):
        self.assertEqual(401, self.call("POST", "/chatterbox/stop", token="nope")[0])
        self.assertEqual(401, self.call("POST", "/chatterbox/stop", token=None)[0])
        self.assertEqual([], self.docker.calls)

    def test_only_the_listed_containers(self):
        self.assertEqual(404, self.call("POST", "/postgres/stop")[0])
        self.assertEqual(404, self.call("POST", "/..%2Fetc/stop")[0])
        self.assertEqual([], self.docker.calls)

    def test_a_start_that_never_gets_ready_times_out(self):
        self.docker.containers["chatterbox"]["status"] = "exited"
        old = gpu_control.START_TIMEOUT
        gpu_control.START_TIMEOUT = 1
        try:
            self.docker.containers["chatterbox"]["ready_at"] = 0.0
            original = gpu_control.answers
            gpu_control.answers = lambda url: False
            code, _ = self.call("POST", "/chatterbox/start")
        finally:
            gpu_control.START_TIMEOUT = old
            gpu_control.answers = original
        self.assertEqual(504, code)

    def test_a_proxy_that_does_not_show_containers_still_starts_and_stops(self):
        self.docker.inspect_forbidden = True               # the safe socket proxy: POST start / stop allowed, GET /containers/... denied
        started = time.monotonic()
        code, body = self.call("POST", "/chatterbox/start")
        self.assertEqual(200, code)
        self.assertGreaterEqual(time.monotonic() - started, 0.4)      # the health address of the service decided
        self.assertEqual("running", self.docker.containers["chatterbox"]["status"])
        self.assertEqual(200, self.call("POST", "/chatterbox/stop")[0])
        self.assertEqual("exited", self.docker.containers["chatterbox"]["status"])

    def test_docker_down_is_a_502(self):
        old = gpu_control.DOCKER_SOCKET
        gpu_control.DOCKER_SOCKET = os.path.join(self.dir, "missing.sock")
        try:
            self.assertEqual(502, self.call("POST", "/chatterbox/stop")[0])
        finally:
            gpu_control.DOCKER_SOCKET = old

    def posts(self):
        return [path.split("/")[3].split("?")[0] for method, path in self.docker.calls if method == "POST"]

    def test_ensure_does_nothing_when_the_service_answers(self):
        self.call("POST", "/chatterbox/start")
        self.docker.calls.clear()
        code, body = self.call("POST", "/chatterbox/ensure")
        self.assertEqual((200, "none"), (code, body["action"]))
        self.assertEqual([], self.posts())                               # no docker call at all

    def test_ensure_starts_a_stopped_container_and_waits_for_it(self):
        started = time.monotonic()
        code, body = self.call("POST", "/chatterbox/ensure")
        self.assertEqual((200, "started", True), (code, body["action"], body["ready"]))
        self.assertGreaterEqual(time.monotonic() - started, 0.4)
        self.assertEqual(["start"], self.posts())

    def test_ensure_restarts_a_running_container_whose_service_is_dead(self):
        self.call("POST", "/chatterbox/start")
        self.docker.containers["chatterbox"]["hung"] = True
        self.docker.calls.clear()
        old = gpu_control.ENSURE_GRACE
        gpu_control.ENSURE_GRACE = 0.3
        try:
            code, body = self.call("POST", "/chatterbox/ensure")
        finally:
            gpu_control.ENSURE_GRACE = old
        self.assertEqual((200, "restarted"), (code, body["action"]))
        self.assertEqual(["start", "restart"], self.posts())

    def test_ensure_through_a_proxy_without_inspect(self):
        self.docker.inspect_forbidden = True
        code, body = self.call("POST", "/chatterbox/ensure")
        self.assertEqual((200, "started"), (code, body["action"]))
        self.docker.calls.clear()
        self.assertEqual("none", self.call("POST", "/chatterbox/ensure")[1]["action"])
        self.assertEqual([], self.posts())

    def test_llama_unload_keeps_the_named_models_and_waits_for_the_memory(self):
        started = time.monotonic()
        code, body = self.call("POST", "/llama/unload", body={"keep": ["joi-4b"]})
        self.assertEqual(200, code)
        self.assertEqual(["big-32b", "other"], sorted(body["unloaded"]))
        self.assertEqual(["joi-4b"], body["kept"])
        self.assertGreaterEqual(time.monotonic() - started, 0.25)      # answered once the router said they left memory
        self.assertEqual("unloaded", self.router.state("big-32b"))
        self.assertEqual("loaded", self.router.state("joi-4b"))
        self.assertNotIn("embed", [n for n, _ in self.router.unloads])  # not in memory: no call

    def test_llama_unload_before_every_job_is_cheap_when_only_the_kept_model_is_loaded(self):
        self.router.models = {"big-32b": {"status": "unloaded"}, "joi-4b": {"status": "loaded"}}
        started = time.monotonic()
        code, body = self.call("POST", "/llama/unload", body={"keep": ["joi-4b"]})
        self.assertEqual((200, [], ["joi-4b"]), (code, body["unloaded"], body["kept"]))
        self.assertLess(time.monotonic() - started, 0.25)          # no unload, no wait
        self.assertEqual([], self.router.unloads)
        self.assertEqual("loaded", self.router.state("joi-4b"))

    def test_llama_keep_in_the_query_and_several_names(self):
        code, body = self.call("POST", "/llama/unload?keep=joi-4b,big-32b")
        self.assertEqual((200, ["other"]), (code, body["unloaded"]))
        self.assertEqual(["big-32b", "joi-4b"], sorted(body["kept"]))

    def test_llama_unload_without_keep_unloads_everything(self):
        code, body = self.call("POST", "/llama/unload")
        self.assertEqual((200, ["big-32b", "joi-4b", "other"]), (code, sorted(body["unloaded"])))
        self.assertEqual([], body["kept"])

    def test_llama_unload_sends_the_key(self):
        os.environ["GPU_CONTROL_LLAMA_KEY"] = "llama-key"
        self.call("POST", "/llama/unload", body={"keep": ["joi-4b"]})
        self.assertEqual({"Bearer llama-key"}, {auth for _, auth in self.router.unloads})

    def test_llama_bad_keep_is_a_400_and_nothing_is_unloaded(self):
        self.assertEqual(400, self.call("POST", "/llama/unload", body={"keep": [1]})[0])
        self.assertEqual([], self.router.unloads)

    def test_llama_a_refused_unload_is_a_502(self):
        self.router.refuse = True
        self.assertEqual(502, self.call("POST", "/llama/unload", body={"keep": ["joi-4b"]})[0])

    def test_llama_memory_that_is_not_freed_is_a_504(self):
        old = gpu_control.UNLOAD_TIMEOUT
        gpu_control.UNLOAD_TIMEOUT = 0.5
        self.router.models["big-32b"] = {"status": "unloading", "gone_at": time.monotonic() + 60}
        try:
            self.assertEqual(504, self.call("POST", "/llama/unload", body={"keep": ["joi-4b"]})[0])
        finally:
            gpu_control.UNLOAD_TIMEOUT = old

    def test_llama_models_and_the_token(self):
        code, body = self.call("GET", "/llama/models")
        self.assertEqual(200, code)
        self.assertEqual("loaded", {m["id"]: m["status"] for m in body["models"]}["joi-4b"])
        self.assertEqual(401, self.call("POST", "/llama/unload", token="nope")[0])
        self.assertEqual([], self.router.unloads)

    def test_llama_only_unloads_just_the_named_models(self):
        code, body = self.call("POST", "/llama/unload", body={"only": ["joi-4b"]})
        self.assertEqual((200, ["joi-4b"]), (code, body["unloaded"]))
        self.assertEqual(["joi-4b"], [name for name, _ in self.router.unloads])      # big-32b and other stay as they were
        self.assertEqual("loaded", self.router.state("big-32b"))

    def test_llama_only_with_an_empty_list_unloads_nothing(self):
        code, body = self.call("POST", "/llama/unload", body={"only": []})
        self.assertEqual((200, []), (code, body["unloaded"]))
        self.assertEqual([], self.router.unloads)

    def test_restart_waits_until_the_service_answers(self):
        self.call("POST", "/chatterbox/start")
        code, body = self.call("POST", "/chatterbox/restart")
        self.assertEqual((200, True), (code, body["ready"]))
        self.assertIn(("POST", "/containers/chatterbox/restart?t=%d" % gpu_control.STOP_TIMEOUT), self.docker.calls)

    def test_overview_shows_everything_the_page_needs(self):
        self.call("POST", "/chatterbox/start")
        code, body = self.call("GET", "/overview")
        self.assertEqual(200, code)
        self.assertEqual([("chatterbox", "running", True)], [(c["name"], c["status"], c["ready"]) for c in body["containers"]])
        self.assertTrue(body["llama"]["configured"])
        self.assertEqual("loaded", {m["id"]: m["status"] for m in body["llama"]["models"]}["joi-4b"])
        self.assertEqual(401, self.call("GET", "/overview", token="nope")[0])

    def test_overview_survives_an_unreachable_router(self):
        old = os.environ["GPU_CONTROL_LLAMA"]
        os.environ["GPU_CONTROL_LLAMA"] = "http://127.0.0.1:1"
        try:
            code, body = self.call("GET", "/overview")
        finally:
            os.environ["GPU_CONTROL_LLAMA"] = old
        self.assertEqual(200, code)
        self.assertEqual(1, len(body["llama"]["errors"]))
        self.assertEqual(1, len(body["containers"]))

    def test_vram_is_read_from_sysfs(self):
        root = tempfile.mkdtemp()
        for card, used in (("card0", 1073741824), ("card1", None)):
            device = os.path.join(root, card, "device")
            os.makedirs(device)
            if used is not None:
                for name, value in (("mem_info_vram_used", used), ("mem_info_vram_total", 4 * used)):
                    with open(os.path.join(device, name), "w") as f:
                        f.write(f"{value}\n")
        old = gpu_control.SYSFS_DRM
        gpu_control.SYSFS_DRM = root
        try:
            self.assertEqual([{"card": "card0", "used": 1073741824, "total": 4294967296}], gpu_control.vram())
        finally:
            gpu_control.SYSFS_DRM = old

    def test_the_page_needs_no_token_and_holds_no_data(self):
        with urllib.request.urlopen(self.base + "/") as response:
            html = response.read().decode()
            self.assertEqual(200, response.status)
            self.assertIn("text/html", response.headers["Content-Type"])
            self.assertIn("default-src 'none'", response.headers["Content-Security-Policy"])
        self.assertIn("X-Control-Token", html)
        self.assertNotIn("secret", html)
        self.assertEqual([], self.docker.calls)

    def test_llama_load_waits_until_the_model_is_loaded(self):
        started = time.monotonic()
        code, body = self.call("POST", "/llama/load", body={"models": ["embed"]})
        self.assertEqual((200, ["embed"]), (code, body["loaded"]))
        self.assertEqual("loaded", self.router.state("embed"))
        self.assertGreaterEqual(time.monotonic() - started, 0.3)
        self.assertEqual([], self.router.unloads)             # it unloads nothing

    def test_llama_load_of_a_loaded_model_asks_the_router_nothing(self):
        code, body = self.call("POST", "/llama/load", body={"models": ["joi-4b"]})
        self.assertEqual((200, []), (code, body["loaded"]))
        self.assertEqual([], self.router.loads)

    def test_llama_load_of_an_unknown_model_is_a_404_and_loads_nothing(self):
        self.assertEqual(404, self.call("POST", "/llama/load", body={"models": ["embed", "nope"]})[0])
        self.assertEqual([], self.router.loads)
        self.assertEqual(400, self.call("POST", "/llama/load", body={})[0])

    def test_llama_load_that_never_finishes_is_a_504(self):
        old = gpu_control.LOAD_TIMEOUT
        gpu_control.LOAD_TIMEOUT = 0.5
        self.router.models["embed"] = {"status": "unloaded"}
        self.router.models["embed"].pop("ready_at", None)
        orig = self.router.state
        try:
            self.router.state = lambda name: "loading" if name == "embed" else orig(name)
            self.call("POST", "/llama/unload", body={"only": []})
            code, _ = self.call("POST", "/llama/load", body={"models": ["embed"]})
        finally:
            self.router.state = orig
            gpu_control.LOAD_TIMEOUT = old
        self.assertEqual(504, code)


if __name__ == "__main__":
    unittest.main()


class WsClient:
    """A minimal WebSocket client (masked frames) for the tests of /gpu/lease."""

    def __init__(self, port, token="secret"):
        import socket as socket_
        self.sock = socket_.create_connection(("127.0.0.1", port), timeout=10)
        lines = ["GET /gpu/lease HTTP/1.1", f"Host: 127.0.0.1:{port}", "Upgrade: websocket", "Connection: Upgrade",
                 "Sec-WebSocket-Key: dGhlIHNhbXBsZSBub25jZQ==", "Sec-WebSocket-Version: 13"]
        if token:
            lines.append(f"X-Control-Token: {token}")
        self.sock.sendall(("\r\n".join(lines) + "\r\n\r\n").encode())
        self.file = self.sock.makefile("rb")
        self.status = int(self.file.readline().split()[1])
        self.headers = {}
        while True:
            line = self.file.readline().decode().strip()
            if not line:
                break
            name, _, value = line.partition(":")
            self.headers[name.strip().lower()] = value.strip()

    def send(self, message, opcode=0x1):
        payload = json.dumps(message).encode() if opcode == 0x1 else message
        mask = b"\x01\x02\x03\x04"
        header = bytes([0x80 | opcode, 0x80 | len(payload)]) if len(payload) < 126 else \
            bytes([0x80 | opcode, 0x80 | 126]) + len(payload).to_bytes(2, "big")
        self.sock.sendall(header + mask + bytes(b ^ mask[i % 4] for i, b in enumerate(payload)))

    def receive(self, timeout=10):
        """The next text message as a dict (pings are answered and skipped); None when the server closed."""
        self.sock.settimeout(timeout)
        while True:
            head = self.file.read(2)
            if len(head) < 2:
                return None
            opcode, length = head[0] & 0x0F, head[1] & 0x7F
            if length == 126:
                length = int.from_bytes(self.file.read(2), "big")
            payload = self.file.read(length)
            if opcode == 0x8:
                return None
            if opcode == 0x9:
                self.send(payload, 0xA)
                continue
            return json.loads(payload)

    def close(self):
        self.file.close()       # the file holds the socket open too
        self.sock.close()


class FakeLease:
    def __init__(self, name):
        self.owner = name
        self.sent = []

    # the arbiter sends through lease.send; a gpu_control.Lease wraps a socket, here the messages are kept
    def send_json(self, message):
        self.sent.append(message)


def fake_lease(name):
    return gpu_control.Lease(FakeLease(name), name)


class CardArbiterTest(unittest.TestCase):
    """The queue of the card without a server: the switch is a stand-in that records what it was asked."""

    def setUp(self):
        self.switches = []
        self.gate = threading.Event()
        self.gate.set()
        self.fail = None

        def switch(need, previous):
            self.gate.wait(5)
            self.switches.append((need.models, need.containers, previous == need))
            if self.fail and need.containers:
                raise RuntimeError(self.fail)
            return {"unloaded": [], "stopped": [], "started": [], "loaded": need.models, "switched": previous != need}

        self.arbiter = gpu_control.CardArbiter(switch)

    def wait_for(self, lease, kind, timeout=5):
        deadline = time.monotonic() + timeout
        while time.monotonic() < deadline:
            for message in lease.ws.sent:
                if message["type"] == kind:
                    return message
            time.sleep(0.01)
        self.fail_test(f"{lease.owner} got no {kind}: {lease.ws.sent}")

    def fail_test(self, text):
        raise AssertionError(text)

    def types(self, lease):
        return [m["type"] for m in lease.ws.sent]

    def test_the_first_asker_gets_the_card_after_the_switch(self):
        joi = fake_lease("joi")
        self.arbiter.ask(joi, "joi", "Voice", gpu_control.Need(["joi-4b"], ["chatterbox"]))
        granted = self.wait_for(joi, "granted")
        self.assertEqual(["joi-4b"], granted["loaded"])
        self.assertEqual([(["joi-4b"], ["chatterbox"], False)], self.switches)
        self.assertIs(joi, self.arbiter.holder)

    def test_a_second_asker_waits_and_the_holder_is_asked_once_to_release(self):
        joi, marginalia, third = fake_lease("joi"), fake_lease("marginalia"), fake_lease("third")
        self.arbiter.ask(joi, "joi", "Voice", gpu_control.Need(["joi-4b"]))
        self.wait_for(joi, "granted")
        self.arbiter.ask(marginalia, "marginalia", "Text", gpu_control.Need(["big-32b"]))
        self.arbiter.ask(third, "third", "Images", gpu_control.Need([], ["comfyui"]))
        self.assertEqual({"type": "release_requested", "by": "marginalia"}, self.wait_for(joi, "release_requested"))
        self.assertEqual(1, self.types(joi).count("release_requested"))
        self.assertEqual({"type": "queued", "position": 1, "holder": "joi"}, marginalia.ws.sent[0])
        self.assertEqual({"type": "queued", "position": 2, "holder": "joi"}, third.ws.sent[0])
        self.assertNotIn("granted", self.types(marginalia))

        self.arbiter.release(joi)
        self.wait_for(marginalia, "granted")
        self.assertIs(marginalia, self.arbiter.holder)
        # the third one moved up, and the new holder is asked to let go at once (someone waits)
        self.assertIn({"type": "queued", "position": 1, "holder": "marginalia"}, third.ws.sent)
        self.assertEqual("third", self.wait_for(marginalia, "release_requested")["by"])

    def test_the_holder_that_asks_again_goes_to_the_end_of_the_queue(self):
        joi, marginalia = fake_lease("joi"), fake_lease("marginalia")
        self.arbiter.ask(joi, "joi", "Voice", gpu_control.Need(["joi-4b"]))
        self.wait_for(joi, "granted")
        self.arbiter.ask(marginalia, "marginalia", "Text", gpu_control.Need(["big-32b"]))
        self.arbiter.ask(joi, "joi", "Voice", gpu_control.Need(["joi-4b"]))
        self.wait_for(marginalia, "granted")
        self.assertIn({"type": "queued", "position": 1, "holder": "marginalia"}, joi.ws.sent)

    def test_the_same_need_again_is_passed_as_the_card_it_holds(self):
        joi = fake_lease("joi")
        self.arbiter.ask(joi, "joi", "Voice", gpu_control.Need(["joi-4b"], ["chatterbox"]))
        self.wait_for(joi, "granted")
        self.arbiter.release(joi)
        joi.ws.sent.clear()
        self.arbiter.ask(joi, "joi", "Voice", gpu_control.Need(["joi-4b"], ["chatterbox"]))
        self.assertFalse(self.wait_for(joi, "granted")["switched"])
        self.assertEqual(True, self.switches[-1][2])

    def test_a_failed_switch_fails_the_asker_and_the_queue_goes_on(self):
        joi, marginalia = fake_lease("joi"), fake_lease("marginalia")
        self.fail = "chatterbox is not ready"
        self.gate.clear()
        self.arbiter.ask(joi, "joi", "Voice", gpu_control.Need([], ["chatterbox"]))
        self.arbiter.ask(marginalia, "marginalia", "Text", gpu_control.Need(["big-32b"]))
        self.gate.set()
        self.assertEqual("chatterbox is not ready", self.wait_for(joi, "failed")["error"])
        self.wait_for(marginalia, "granted")
        self.assertIsNone(self.arbiter.overview()["waiting"] or None)

    def test_leaving_the_queue_and_leaving_during_the_switch(self):
        joi, marginalia, third = fake_lease("joi"), fake_lease("marginalia"), fake_lease("third")
        self.gate.clear()
        self.arbiter.ask(joi, "joi", "Voice", gpu_control.Need(["joi-4b"]))
        self.arbiter.ask(marginalia, "marginalia", "Text", gpu_control.Need(["big-32b"]))
        self.arbiter.ask(third, "third", "Images", gpu_control.Need(["x"]))
        self.arbiter.release(marginalia)          # leaves the queue
        self.arbiter.release(joi)                 # leaves while its switch runs: not granted
        self.gate.set()
        self.wait_for(third, "granted")
        self.assertNotIn("granted", self.types(joi))
        self.assertNotIn("granted", self.types(marginalia))
        self.assertEqual([["joi-4b"], ["x"]], [s[0] for s in self.switches])
        self.assertEqual("third", self.arbiter.overview()["holder"]["owner"])


class LeaseSocketTest(Servers):
    """/gpu/lease over a real WebSocket, the switch against the stand-in router and Docker daemon."""

    def setUp(self):
        super().setUp()
        gpu_control.ARBITER = gpu_control.CardArbiter()
        os.environ.pop("GPU_CONTROL_KEEP_RUNNING", None)
        self.clients = []

    def tearDown(self):
        for client in self.clients:
            client.close()

    def connect(self, token="secret"):
        client = WsClient(self.control.server_port, token)
        self.clients.append(client)
        return client

    def test_the_upgrade_needs_the_token(self):
        self.assertEqual(401, self.connect(token=None).status)
        self.assertEqual(401, self.connect(token="wrong").status)
        client = self.connect()
        self.assertEqual(101, client.status)
        self.assertEqual(gpu_control.accept_key("dGhlIHNhbXBsZSBub25jZQ=="), client.headers["sec-websocket-accept"])
        self.assertEqual("s3pPLMBiTxaQ9kYGzzhZRbK+xOo=", client.headers["sec-websocket-accept"])   # the example of RFC 6455

    def test_granted_after_the_card_was_switched(self):
        self.docker.containers["chatterbox"].update(status="running", ready_at=0.0)
        client = self.connect()
        client.send({"type": "acquire", "owner": "marginalia", "lock": "Text", "models": ["embed"], "containers": []})
        granted = client.receive(timeout=20)
        self.assertEqual("granted", granted["type"])
        self.assertEqual(["big-32b", "joi-4b", "other"], sorted(granted["unloaded"]))
        self.assertEqual(["chatterbox"], granted["stopped"])
        self.assertEqual(["embed"], granted["loaded"])
        self.assertEqual("exited", self.docker.containers["chatterbox"]["status"])
        self.assertEqual("loaded", self.router.state("embed"))
        self.assertEqual("marginalia", self.call("GET", "/overview")[1]["lease"]["holder"]["owner"])

    def test_a_container_that_should_keep_running_is_not_stopped(self):
        os.environ["GPU_CONTROL_KEEP_RUNNING"] = "chatterbox"
        self.docker.containers["chatterbox"].update(status="running", ready_at=0.0)
        client = self.connect()
        client.send({"type": "acquire", "owner": "joi", "models": ["joi-4b"]})
        self.assertEqual([], client.receive(timeout=20)["stopped"])
        self.assertEqual("running", self.docker.containers["chatterbox"]["status"])

    def test_the_second_program_waits_and_gets_the_card_when_the_first_disconnects(self):
        joi = self.connect()
        joi.send({"type": "acquire", "owner": "joi", "lock": "Voice", "models": ["joi-4b"], "containers": ["chatterbox"]})
        granted = joi.receive(timeout=20)
        self.assertEqual(["chatterbox"], granted["started"])
        marginalia = self.connect()
        marginalia.send({"type": "acquire", "owner": "marginalia", "lock": "Text", "models": ["big-32b"]})
        self.assertEqual({"type": "queued", "position": 1, "holder": "joi"}, marginalia.receive())
        self.assertEqual({"type": "release_requested", "by": "marginalia"}, joi.receive())
        joi.close()                                      # a crash: the closed connection is the release
        granted = marginalia.receive(timeout=20)
        self.assertEqual("granted", granted["type"])
        self.assertIn("joi-4b", granted["unloaded"])
        self.assertEqual(["chatterbox"], granted["stopped"])

    def test_an_unknown_container_fails_and_bad_messages_are_errors(self):
        client = self.connect()
        client.send({"type": "acquire", "owner": "x", "containers": ["not-listed"]})
        failed = client.receive(timeout=20)
        self.assertEqual("failed", failed["type"])
        self.assertIn("not-listed", failed["error"])
        client.send({"type": "dance"})
        self.assertEqual("error", client.receive()["type"])
        client.send({"type": "acquire", "models": "big-32b"})
        self.assertEqual("error", client.receive()["type"])

    def test_release_keeps_the_connection_for_the_next_acquire(self):
        client = self.connect()
        client.send({"type": "acquire", "owner": "x", "models": ["joi-4b"]})
        self.assertEqual("granted", client.receive(timeout=20)["type"])
        client.send({"type": "release"})
        deadline = time.monotonic() + 5
        while gpu_control.ARBITER.overview()["holder"] and time.monotonic() < deadline:
            time.sleep(0.02)
        self.assertIsNone(gpu_control.ARBITER.overview()["holder"])
        client.send({"type": "acquire", "owner": "x", "models": ["joi-4b"]})
        self.assertFalse(client.receive(timeout=20)["switched"])

    def test_a_silent_connection_is_dropped(self):
        old = gpu_control.LEASE_PING
        gpu_control.LEASE_PING = 0.1
        try:
            client = self.connect()
            client.send({"type": "acquire", "owner": "x", "models": ["joi-4b"]})
            client.sock.settimeout(10)
            self.assertEqual("granted", client.receive(timeout=20)["type"])
            # does not answer the pings: read raw frames without answering
            deadline = time.monotonic() + 5
            while gpu_control.ARBITER.overview()["holder"] and time.monotonic() < deadline:
                time.sleep(0.05)
            self.assertIsNone(gpu_control.ARBITER.overview()["holder"])
        finally:
            gpu_control.LEASE_PING = old
