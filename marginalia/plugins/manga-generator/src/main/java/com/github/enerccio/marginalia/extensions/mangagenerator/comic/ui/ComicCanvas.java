package com.github.enerccio.marginalia.extensions.mangagenerator.comic.ui;

/** The scripts that draw a page in the browser. */
final class ComicCanvas {

    /** Draws a page: {@code draw(ctx, page, pictures)} gives the bubbles with their places, for the mouse. */
    private static final String LIBRARY = """
            const FONT = '"Comic Neue", "Comic Sans MS", "Chalkboard SE", "Hiragino Maru Gothic ProN", "Noto Sans CJK JP", sans-serif';
            const PAPER = '#ffffff', INK = '#111111';
            const picture = (box, uuid) => uuid && Array.from(box.children).find(img => img.dataset.uuid === uuid);
            // words, or characters where a language has no spaces
            const pieces = text => text.split(/\\s+/).filter(word => word).flatMap(word => {
              if (!/[\\u3040-\\u30ff\\u3400-\\u9fff\\uff00-\\uffef]/.test(word)) return [{text: word, space: true}];
              const signs = [];
              for (const sign of word) {
                // these don't start a line
                if (signs.length && /[\\u3001\\u3002\\uff01\\uff1f\\uff0c\\u30fc\\u3063\\u30c3\\u300d\\u300f!?.,\\u2026]/.test(sign)) signs[signs.length - 1].text += sign;
                else signs.push({text: sign, space: !signs.length});
              }
              return signs;
            });
            const wrap = (ctx, parts, width) => {
              const lines = [];
              let line = '';
              for (const part of parts) {
                const longer = line ? line + (part.space ? ' ' : '') + part.text : part.text;
                if (line && ctx.measureText(longer).width > width) { lines.push(line); line = part.text; } else line = longer;
              }
              if (line) lines.push(line);
              return lines;
            };
            const letter = (ctx, text, frame) => {
              const sound = text.kind === 'SOUND', caption = text.kind === 'CAPTION';
              const size = sound ? 58 : caption ? 29 : 31;
              const font = (sound ? 'italic 900 ' : caption ? '' : 'bold ') + size + 'px ' + FONT;
              ctx.font = font;
              const parts = pieces(text.text);
              const most = Math.min(frame.w * (caption ? 0.8 : 0.5), caption ? 760 : 460);
              const height = size * 1.22;
              let width = Math.min(most, Math.max(120, ...parts.map(part => ctx.measureText(part.text).width)));
              let lines = wrap(ctx, parts, width);
              // wider until it looks like a bubble, not like a tower
              while (width < most && lines.length * height > width * (caption ? 0.25 : 0.62)) {
                width = Math.min(most, width + 20);
                lines = wrap(ctx, parts, width);
              }
              width = Math.max(1, ...lines.map(line => ctx.measureText(line).width));
              const rx = caption ? width / 2 + 18 : sound ? width / 2 + 8 : width / 2 * 1.22 + 26;
              const ry = caption ? lines.length * height / 2 + 12 : sound ? lines.length * height / 2 : lines.length * height / 2 * 1.28 + 18;
              const inside = (value, from, length, radius) => length < 2 * radius + 12 ? from + length / 2 : Math.min(Math.max(value, from + radius + 6), from + length - radius - 6);
              const x = inside(frame.x + text.x / 1000 * frame.w, frame.x, frame.w, rx);
              const y = inside(frame.y + text.y / 1000 * frame.h, frame.y, frame.h, ry);
              const mouth = text.mx == null ? null : {x: frame.x + text.mx / 1000 * frame.w, y: frame.y + text.my / 1000 * frame.h};
              return {font, lines, height, rx, ry, x, y, mouth};
            };
            const bubble = (ctx, text, b) => {
              ctx.save();
              ctx.lineWidth = 4; ctx.strokeStyle = INK; ctx.fillStyle = PAPER; ctx.lineJoin = 'round';
              let tip = null;
              if (text.kind === 'CAPTION') {
                ctx.fillStyle = '#fff8dc';
                ctx.beginPath(); ctx.rect(b.x - b.rx, b.y - b.ry, 2 * b.rx, 2 * b.ry); ctx.fill(); ctx.stroke();
              } else if (text.kind !== 'SOUND') {
                const thought = text.kind === 'THOUGHT';
                // the paper covers the inner half of the outline of a bubble with a tail
                ctx.lineWidth = thought || !b.mouth ? 4 : 8;
                if (b.mouth) {
                  const dx = b.mouth.x - b.x, dy = b.mouth.y - b.y, far = Math.hypot(dx, dy) || 1;
                  const edge = 1 / Math.sqrt((dx / far / b.rx) ** 2 + (dy / far / b.ry) ** 2);
                  // it points to the mouth and stops before it
                  const reach = Math.max(edge + 14, Math.min(edge + 150, edge + (far - edge) * 0.72));
                  if (far > edge) {
                    tip = {x: b.x + dx / far * reach, y: b.y + dy / far * reach};
                    if (thought) {
                      for (const [at, radius] of [[0.3, 13], [0.85, 8]]) {
                        const d = edge + (reach - edge) * at + 8;
                        ctx.beginPath(); ctx.arc(b.x + dx / far * d, b.y + dy / far * d, radius, 0, 7); ctx.fill(); ctx.stroke();
                      }
                    } else {
                      const half = Math.min(26, b.ry * 0.5), nx = -dy / far * half, ny = dx / far * half, root = edge * 0.8;
                      const rx = b.x + dx / far * root, ry = b.y + dy / far * root;
                      ctx.beginPath(); ctx.moveTo(rx + nx, ry + ny); ctx.lineTo(tip.x, tip.y); ctx.lineTo(rx - nx, ry - ny); ctx.closePath(); ctx.stroke();
                      ctx.beginPath(); ctx.ellipse(b.x, b.y, b.rx, b.ry, 0, 0, 7); ctx.stroke();
                      ctx.beginPath(); ctx.moveTo(rx + nx, ry + ny); ctx.lineTo(tip.x, tip.y); ctx.lineTo(rx - nx, ry - ny); ctx.closePath(); ctx.fill();
                    }
                  }
                }
                ctx.beginPath(); ctx.ellipse(b.x, b.y, b.rx, b.ry, 0, 0, 7); ctx.fill();
                if (!tip || thought) ctx.stroke();
              }
              ctx.font = b.font; ctx.textAlign = 'center'; ctx.textBaseline = 'middle'; ctx.fillStyle = INK;
              b.lines.forEach((line, i) => {
                const y = b.y + (i - (b.lines.length - 1) / 2) * b.height;
                if (text.kind === 'SOUND') { ctx.strokeStyle = PAPER; ctx.lineWidth = 12; ctx.strokeText(line, b.x, y); }
                ctx.fillText(line, b.x, y);
              });
              ctx.restore();
              return tip;
            };
            const draw = (ctx, page, box) => {
              ctx.fillStyle = PAPER; ctx.fillRect(0, 0, page.width, page.height);
              const placed = [];
              page.frames.forEach((frame, number) => {
                const img = picture(box, frame.picture);
                ctx.save();
                ctx.beginPath(); ctx.rect(frame.x, frame.y, frame.w, frame.h); ctx.clip();
                if (img && img.complete && img.naturalWidth) {
                  const scale = Math.max(frame.w / img.naturalWidth, frame.h / img.naturalHeight);
                  const w = img.naturalWidth * scale, h = img.naturalHeight * scale;
                  ctx.drawImage(img, frame.x + (frame.w - w) / 2, frame.y + (frame.h - h) / 2, w, h);
                } else {
                  ctx.fillStyle = '#e8e8e8'; ctx.fillRect(frame.x, frame.y, frame.w, frame.h);
                  ctx.fillStyle = '#a0a0a0'; ctx.font = '120px ' + FONT; ctx.textAlign = 'center'; ctx.textBaseline = 'middle';
                  ctx.fillText(number + 1, frame.x + frame.w / 2, frame.y + frame.h / 2);
                }
                frame.texts.forEach((text, index) => {
                  const b = letter(ctx, text, frame);
                  placed.push({...b, frame, index, text, tip: bubble(ctx, text, b)});
                });
                ctx.restore();
                ctx.lineWidth = 6; ctx.strokeStyle = INK; ctx.strokeRect(frame.x, frame.y, frame.w, frame.h);
              });
              return placed;
            };
            """;

    /** {@code $0} the box of the canvas, {@code $1} the pictures, {@code $2} the page. */
    static final String SHOW = LIBRARY + """
            const root = $0, box = $1, page = JSON.parse($2), canvas = root.querySelector('canvas');
            canvas.width = page.width; canvas.height = page.height;
            const ctx = canvas.getContext('2d');
            let placed = [], held = null;
            const redraw = () => { placed = draw(ctx, page, box); };
            for (const img of box.children) img.addEventListener('load', () => { if (canvas._page === page) redraw(); });
            canvas._page = page;
            redraw();
            const at = e => {
              const r = canvas.getBoundingClientRect();
              return {x: (e.clientX - r.left) * canvas.width / r.width, y: (e.clientY - r.top) * canvas.height / r.height};
            };
            const find = p => {
              for (const b of [...placed].reverse()) {
                if (b.tip && Math.hypot(p.x - b.tip.x, p.y - b.tip.y) < 34) return {bubble: b, tail: true};
                if (Math.abs(p.x - b.x) < b.rx && Math.abs(p.y - b.y) < b.ry) return {bubble: b, tail: false};
              }
              return null;
            };
            const part = value => Math.round(Math.min(1000, Math.max(0, value * 1000)));
            canvas.onpointerdown = e => {
              const p = at(e), hit = find(p);
              if (!hit) return;
              e.preventDefault();
              canvas.setPointerCapture(e.pointerId);
              held = {...hit, dx: p.x - hit.bubble.x, dy: p.y - hit.bubble.y, moved: false};
            };
            canvas.onpointermove = e => {
              const p = at(e);
              if (!held) { canvas.style.cursor = find(p) ? 'move' : ''; return; }
              const {frame, text} = held.bubble;
              held.moved = true;
              if (held.tail) { text.mx = part((p.x - frame.x) / frame.w); text.my = part((p.y - frame.y) / frame.h); }
              else { text.x = part((p.x - held.dx - frame.x) / frame.w); text.y = part((p.y - held.dy - frame.y) / frame.h); }
              redraw();
            };
            canvas.onpointerup = canvas.onpointercancel = () => {
              if (held && held.moved) {
                const {frame, text, index} = held.bubble;
                root.dispatchEvent(new CustomEvent('comic-moved', {detail: {panel: frame.panel, index, x: text.x, y: text.y, mx: text.mx ?? -1, my: text.my ?? -1}}));
              }
              held = null;
            };
            """;

    /** {@code $0} the pictures, {@code $1} the pages. */
    static final String DOWNLOAD = LIBRARY + """
            const box = $0, pages = JSON.parse($1);
            for (const img of box.children) { try { await img.decode(); } catch (e) { /* drawn as an empty frame */ } }
            for (const [number, page] of pages.entries()) {
              const canvas = document.createElement('canvas');
              canvas.width = page.width; canvas.height = page.height;
              draw(canvas.getContext('2d'), page, box);
              const blob = await new Promise(done => canvas.toBlob(done, 'image/png'));
              const link = document.createElement('a');
              link.href = URL.createObjectURL(blob);
              link.download = (pages.length > 1 ? String(number + 1).padStart(3, '0') + ' ' : '') + page.name.replace(/[\\\\/:*?"<>|]+/g, '-') + '.png';
              link.click();
              setTimeout(() => URL.revokeObjectURL(link.href), 60000);
              // browsers drop downloads that come too fast
              await new Promise(done => setTimeout(done, 400));
            }
            """;

    private ComicCanvas() {
    }
}
