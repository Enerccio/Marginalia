package com.github.enerccio.marginalia.extensions.mangagenerator.comic.ui;

/** The scripts of the brush. {@code $0} is the box with the picture and the canvas over it; the canvas has the size of the picture. */
final class PartCanvas {

    /** {@code $1} the width of the brush in thousandths of the width of the picture. */
    static final String START = """
            const box = $0, img = box.querySelector('img'), canvas = box.querySelector('canvas'), ctx = canvas.getContext('2d');
            const part = box._part = {strokes: [], brush: $1, held: null};
            const path = (to, stroke, colour) => {
              to.strokeStyle = to.fillStyle = colour; to.lineWidth = stroke.width; to.lineCap = to.lineJoin = 'round';
              to.beginPath();
              const [first, ...rest] = stroke.points;
              to.moveTo(first.x, first.y);
              // a click is a dot
              (rest.length ? rest : [{x: first.x + 0.01, y: first.y}]).forEach(p => to.lineTo(p.x, p.y));
              to.stroke();
            };
            part.redraw = () => { ctx.clearRect(0, 0, canvas.width, canvas.height); part.strokes.forEach(stroke => path(ctx, stroke, '#ff2d6f')); };
            part.path = path;
            const size = () => { if (img.naturalWidth) { canvas.width = img.naturalWidth; canvas.height = img.naturalHeight; part.redraw(); } };
            img.addEventListener('load', size);
            size();
            const at = e => {
              const r = canvas.getBoundingClientRect();
              return {x: (e.clientX - r.left) * canvas.width / r.width, y: (e.clientY - r.top) * canvas.height / r.height};
            };
            canvas.onpointerdown = e => {
              if (e.button) return;
              e.preventDefault();
              canvas.setPointerCapture(e.pointerId);
              part.held = {width: canvas.width * part.brush / 1000, points: [at(e)]};
              part.strokes.push(part.held);
              part.redraw();
            };
            canvas.onpointermove = e => { if (part.held) { part.held.points.push(at(e)); part.redraw(); } };
            canvas.onpointerup = canvas.onpointercancel = () => { part.held = null; };
            """;

    static final String BRUSH = "$0._part.brush = $1;";

    static final String UNDO = "$0._part.strokes.pop(); $0._part.redraw();";

    /** The marks as the address of a PNG, empty without any. */
    static final String MARKS = """
            const canvas = $0.querySelector('canvas'), part = $0._part;
            if (!part.strokes.length) return '';
            const marks = document.createElement('canvas');
            marks.width = canvas.width; marks.height = canvas.height;
            const ctx = marks.getContext('2d');
            ctx.fillStyle = '#000000'; ctx.fillRect(0, 0, marks.width, marks.height);
            part.strokes.forEach(stroke => part.path(ctx, stroke, '#ffffff'));
            return marks.toDataURL('image/png');
            """;

    private PartCanvas() {
    }
}
