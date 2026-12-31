package com.github.enerccio.marginalia.extensions.mangagenerator.comic.ui;

/**
 * The scripts of the stick figures. {@code $0} is the box with the canvas and the picture under it. The canvas is larger than the panel by {@link #MARGIN} on each
 * side: joints that the frame cuts off can be reached there.
 */
final class PoseCanvas {

    /** As a part of the width and of the height of the panel; the picture under the canvas has its place from the stylesheet. */
    static final double MARGIN = 0.2;

    static final String[] COLOURS = {"#ff5a5a", "#4aa3ff", "#5fd35f", "#ffb52e", "#c78bff"};

    /** {@code $1} the figures as JSON, {@code $2} the names by the id of the character as JSON, {@code $3} the colours with commas between them, {@code $4} the margin. */
    static final String START = """
            const box = $0, canvas = box.querySelector('canvas'), ctx = canvas.getContext('2d'), names = JSON.parse($2), colours = $3.split(','), margin = $4;
            const width = canvas.width / (1 + 2 * margin), height = canvas.height / (1 + 2 * margin);
            const pose = box._pose = {figures: JSON.parse($1), held: null};
            // head, neck, right arm, left arm, right leg, left leg
            const bones = [[5,6,1],[6,7,1],[11,12,1],[12,13,1],[1,5,1],[1,11,1],[1,2,0],[1,8,0],[2,3,0],[3,4,0],[8,9,0],[9,10,0],[1,0,0]];
            // what moves along with a joint
            const along = {1: [0,1,2,3,4,5,6,7,8,9,10,11,12,13], 2: [2,3,4], 3: [3,4], 5: [5,6,7], 6: [6,7], 8: [8,9,10], 9: [9,10], 11: [11,12,13], 12: [12,13]};
            const at = p => ({x: (margin + p[0] / 1000) * width, y: (margin + p[1] / 1000) * height});
            const dot = (p, r) => { ctx.beginPath(); ctx.arc(p.x, p.y, r, 0, 2 * Math.PI); ctx.fill(); };
            pose.redraw = () => {
              ctx.clearRect(0, 0, canvas.width, canvas.height);
              const line = height * 0.012;
              ctx.lineCap = 'round';
              pose.figures.forEach((figure, i) => {
                const colour = colours[i % colours.length], p = figure.joints.map(at);
                bones.forEach(([a, b, left]) => {
                  ctx.strokeStyle = colour; ctx.globalAlpha = left ? 0.6 : 1; ctx.lineWidth = line;
                  ctx.beginPath(); ctx.moveTo(p[a].x, p[a].y); ctx.lineTo(p[b].x, p[b].y); ctx.stroke();
                });
                ctx.globalAlpha = 1;
                // the head: a ring around the face, the nose on the side it looks to, a cross from behind
                const size = Math.hypot(p[0].x - p[1].x, p[0].y - p[1].y), facing = figure.facing, side = facing.endsWith('LEFT') ? -1 : facing.endsWith('RIGHT') ? 1 : 0;
                const away = facing.startsWith('BACK'), middle = {x: p[0].x - side * size * (facing.includes('_') ? 0.2 : 0.45), y: p[0].y - size * 0.1};
                ctx.strokeStyle = colour; ctx.lineWidth = line * 0.7;
                ctx.beginPath(); ctx.ellipse(middle.x, middle.y, size * 0.5, size * 0.62, 0, 0, 2 * Math.PI); ctx.stroke();
                if (away) {
                  ctx.beginPath();
                  [[-1,-1,1,1],[-1,1,1,-1]].forEach(([a, b, c, d]) => { ctx.moveTo(middle.x + a * size * 0.25, middle.y + b * size * 0.3); ctx.lineTo(middle.x + c * size * 0.25, middle.y + d * size * 0.3); });
                  ctx.stroke();
                }
                p.forEach((point, k) => { ctx.fillStyle = '#ffffff'; dot(point, line * 0.95); ctx.fillStyle = colour; dot(point, line * 0.65); });
                ctx.font = '600 ' + height * 0.035 + 'px sans-serif'; ctx.textAlign = 'center';
                ctx.lineWidth = height * 0.008; ctx.strokeStyle = '#000000';
                const label = names[figure.character] || '', top = Math.max(height * 0.04, middle.y - size * 0.62 - height * 0.02);
                ctx.strokeText(label, middle.x, top); ctx.fillStyle = colour; ctx.fillText(label, middle.x, top);
              });
              ctx.strokeStyle = '#888888'; ctx.lineWidth = height * 0.004;
              ctx.strokeRect(margin * width, margin * height, width, height);
            };
            const mouse = e => {
              const r = canvas.getBoundingClientRect();
              return {x: ((e.clientX - r.left) * canvas.width / r.width / width - margin) * 1000, y: ((e.clientY - r.top) * canvas.height / r.height / height - margin) * 1000};
            };
            canvas.onpointerdown = e => {
              if (e.button) return;
              const m = mouse(e);
              let best = 45;
              pose.held = null;
              pose.figures.forEach(figure => figure.joints.forEach((p, k) => {
                const far = Math.hypot((p[0] - m.x) * width / height, p[1] - m.y);
                if (far < best) { best = far; pose.held = {figure, joints: along[k] || [k], last: m}; }
              }));
              if (!pose.held) return;
              e.preventDefault();
              canvas.setPointerCapture(e.pointerId);
            };
            canvas.onpointermove = e => {
              if (!pose.held) return;
              const m = mouse(e), held = pose.held;
              held.joints.forEach(k => { held.figure.joints[k][0] += m.x - held.last.x; held.figure.joints[k][1] += m.y - held.last.y; });
              held.last = m;
              pose.redraw();
            };
            canvas.onpointerup = canvas.onpointercancel = () => { pose.held = null; };
            pose.redraw();
            """;

    /** The figures as they are now, as JSON with whole numbers. */
    static final String READ = "return JSON.stringify($0._pose.figures.map(f => ({...f, joints: f.joints.map(p => p.map(Math.round))})));";

    static final String SHOW = "$0._pose.figures = JSON.parse($1); $0._pose.redraw();";

    private PoseCanvas() {
    }
}
