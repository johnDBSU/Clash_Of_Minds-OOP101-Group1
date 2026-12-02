# Python 3, tools/img2sixel.py, pure-Python Sixel encoder (zero external binaries)
import argparse
import sys
from pathlib import Path
from PIL import Image

sys.path.insert(0, str(Path(__file__).resolve().parent))
from img2cli import remove_background, crop_and_resize


def encode_sixel(img: Image.Image, max_colors: int = 64) -> str:
    """Encode an RGBA Pillow image into a VT340 Sixel escape sequence."""
    rgba = img.convert("RGBA")
    w, h = rgba.size

    # Composite transparent pixels onto dark terminal bg (#0C0C0C) for clean edges
    bg = Image.new("RGBA", (w, h), (12, 12, 12, 255))
    bg.alpha_composite(rgba)
    rgb = bg.convert("RGB")

    pal_img = rgb.quantize(colors=max_colors, method=Image.Quantize.MEDIANCUT)
    palette = pal_img.getpalette()
    pixels = list(pal_img.getdata())

    out = ["\x1bPq"]
    out.append(f'"1;1;{w};{h}')

    used = sorted(set(pixels))
    for idx in used:
        r = int(palette[idx * 3] * 100 / 255)
        g = int(palette[idx * 3 + 1] * 100 / 255)
        b = int(palette[idx * 3 + 2] * 100 / 255)
        out.append(f"#{idx};2;{r};{g};{b}")

    for band_y in range(0, h, 6):
        band_rows = min(6, h - band_y)
        band_colors = set()
        for dy in range(band_rows):
            row_off = (band_y + dy) * w
            band_colors.update(pixels[row_off : row_off + w])

        first = True
        for color in sorted(band_colors):
            if not first:
                out.append("$")  # carriage return within same 6-pixel band
            first = False
            out.append(f"#{color}")

            run_char = ""
            run_len = 0
            for x in range(w):
                bits = 0
                for dy in range(band_rows):
                    if pixels[(band_y + dy) * w + x] == color:
                        bits |= 1 << dy
                ch = chr(63 + bits)
                if ch == run_char:
                    run_len += 1
                else:
                    if run_len > 3:
                        out.append(f"!{run_len}{run_char}")
                    elif run_len > 0:
                        out.append(run_char * run_len)
                    run_char = ch
                    run_len = 1
            if run_len > 3:
                out.append(f"!{run_len}{run_char}")
            elif run_len > 0:
                out.append(run_char * run_len)
        out.append("-")  # newline to next 6-pixel band

    out.append("\x1b\\")
    return "".join(out)


def main() -> int:
    parser = argparse.ArgumentParser(description="Convert character image to Sixel CLI graphic.")
    parser.add_argument("input", help="Input image path")
    parser.add_argument("-o", "--output", help="Output .sixel file")
    parser.add_argument("--size", type=int, default=180, help="Target square pixel size")
    parser.add_argument("--colors", type=int, default=64, help="Sixel palette size (max 256)")
    parser.add_argument("--tolerance", type=int, default=70, help="Background color tolerance")
    parser.add_argument("--print", dest="do_print", action="store_true", help="Print Sixel to stdout")
    args = parser.parse_args()

    img = Image.open(Path(args.input))
    clean = remove_background(img, tolerance=args.tolerance)
    fitted = crop_and_resize(clean, args.size, args.size)
    sixel = encode_sixel(fitted, max_colors=args.colors)

    if args.output:
        out_path = Path(args.output)
        out_path.parent.mkdir(parents=True, exist_ok=True)
        out_path.write_text(sixel, encoding="utf-8")

    if args.do_print:
        sys.stdout.write(sixel + "\n")

    return 0


if __name__ == "__main__":
    raise SystemExit(main())
