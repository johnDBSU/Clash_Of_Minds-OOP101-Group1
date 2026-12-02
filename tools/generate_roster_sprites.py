# Python 3, tools/generate_roster_sprites.py, Windows 11 x64
# Generates native 34x34 chibi retro pixel-art sprites for Clash of Minds
# matching CodeKnight's style, exporting PNG previews and 34x17 ANSI half-block .txt files.
from pathlib import Path
from PIL import Image
import sys

sys.path.insert(0, str(Path(__file__).resolve().parent))
from img2cli import to_halfblock

ROOT = Path(r"C:\Users\acebr\Documents\Z2NDYR\Clash_Of_Minds-OOP101-Group1")
ASSETS_DIR = ROOT / "assets"
SPRITES_DIR = ROOT / "sprites"
PREVIEW_DIR = Path(r"C:\Users\acebr\.gemini\antigravity\brain\f2a9f678-3b58-452c-b38d-a978528e0fb1")

COMMON_PAL = {
    ".": (0, 0, 0, 0),
    "K": (16, 16, 22, 255),        # crisp black outline
    "W": (248, 250, 252, 255),     # pure white highlight / shirt
    "S": (252, 206, 164, 255),     # warm skin
    "s": (228, 168, 126, 255),     # skin shadow
    "B": (244, 134, 124, 255),     # cheek blush
    "E": (28, 24, 38, 255),        # deep eye
    "G": (180, 192, 206, 255),     # silver / light gray
    "g": (116, 128, 144, 255),     # dark gray
    "Y": (255, 212, 64, 255),      # bright gold / yellow
    "y": (214, 152, 28, 255),      # deep gold / amber
    "R": (224, 62, 68, 255),       # vibrant red
    "r": (156, 34, 42, 255),       # dark red
    "C": (64, 216, 240, 255),      # bright cyan
    "c": (36, 136, 184, 255),      # teal / dark cyan
    "N": (52, 92, 168, 255),       # navy / royal blue
    "n": (32, 56, 112, 255),       # dark navy
    "P": (132, 78, 188, 255),      # scholar purple
    "p": (86, 46, 136, 255),       # dark purple
    "T": (56, 186, 128, 255),      # emerald / teal hoodie
    "t": (34, 128, 86, 255),       # dark green
    "O": (244, 138, 44, 255),      # java orange
    "D": (132, 86, 52, 255),       # warm brown / wood / hair
    "d": (84, 52, 32, 255),        # dark brown
    "H": (44, 42, 62, 255),        # dark hair
    "h": (78, 76, 108, 255),       # dark hair highlight
    "M": (214, 218, 226, 255),     # paper / silver hair
    "m": (152, 160, 174, 255),     # paper shadow
}

# Each grid is 34 columns x 34 rows (renders as 34 cols x 17 rows in half-block mode)

QUICK_CODER = [
    "..............KK...KK.............",
    ".............KHHK.KHHK............",
    "...........KKHhhHKHhhHK...........",
    "..........KHHhhHHHHhhHHKK.........",
    ".........KHHhHHHHHHHHHHhHK........",
    "........KRRRRRRRRRRRRRRRRRK.......",
    ".......KRRYYRRRRRRRRRRRRRRK...KK..",
    ".......KRRRRRRRRRRRRRRRRRRK..KYYK.",
    "........KHHHHHHHHHHHHHHHHK..KYYK..",
    "........KSSsKKKKKKKKKKsSSK.KYYK...",
    "........KSSKWEKSSSSKWEKSSKKYYKK...",
    "........KSSKEEKSSSSKEEKSSKYYYK....",
    "........KSSBBSSsSSsSSBBSSKKYYK....",
    "........KSSSSSSKKKKSSSSSSK.KYYK...",
    ".........KSSSSSSSSSSSSSSK...KK....",
    "..........KSSSSSSSSSSSSK..........",
    "...........KKSSSSSSSSKK...........",
    ".........KKTTKKKKKKKKTTKK.........",
    "........KTTTTKWWKKWWKTTTTK........",
    ".......KTTtTTKTTTTTTKTTtTTK.......",
    "..KKKKKKKKKKTKTTYYTTKTtTTTK.......",
    ".KGGGGGGGGGGKTTYYYYTTKTTTTK.......",
    ".KGCWCWCWCWGKTTTYYTTTKtTTK........",
    ".KGGGGGGGGGGKTTTTTTTTKTTK.........",
    ".KGWCWCWCWCGKttTTTTttKKK..........",
    ".KGGGGGGGGGGKttttttttK............",
    "..KKKKKKKKKKKnnnnnnnnK............",
    "............KnnnnnnnnK............",
    "............KnnKKKKnnK............",
    "............KnnK..KnnK............",
    "...........KRRRK..KRRRK...........",
    "...........KRWWK..KRWWK...........",
    "...........KKKKK..KKKKK...........",
    "..................................",
]

WISE_SCHOLAR = [
    "..................................",
    "............KKKKKKKKKK............",
    ".........KKKPPPPPPPPPPKKK.........",
    ".......KKPPPPPPPPPPPPPPPPKK.......",
    "......KPPPPPPPPYYYYPPPPPPPPK......",
    ".......KKPPPPPPYYYYPPPPPPKKY......",
    ".........KKKPPPPPPPPPPKKK..YK.....",
    "..........KKppppppppppKK...YK.....",
    ".........KDDddDDDDDDddDDK..YK.....",
    "........KDDdDDDDDDDDDDdDDK.YK.....",
    "........KSSKKKKKKKKKKKKSSK.KK.....",
    "........KSKCWCKSSSSKCWCKSK........",
    "........KSKCECKKKKKKCECKSK........",
    "........KSSKKKSSSSSSKKKSSK........",
    "........KSSBBSSsSSsSSBBSSK........",
    ".........KSSSSSKKKKSSSSSK.........",
    "..........KSSSSSSSSSSSSK..........",
    "...........KKSSSSSSSSKK...........",
    ".........KKPPKKKKKKKKPPKK.........",
    "........KPPPPKYYKKYYKPPPPK........",
    ".......KPPpPPKPYYYYPKPPpPPK.KKKKK.",
    ".......KPPpPPKPPYYPPKPPpPPKKMMMMMK",
    ".......KPPPPPKPPPPPPKPPPPPKMWMOWMK",
    "........KPPPKPPpPPpPPKPPPKMWMOWOMK",
    "........KppPKPPpPPpPPKppPKMWMOWMK.",
    ".........KKKPPPPPPPPPPKKK.KMMMMMK.",
    "..........KPPPPPPPPPPPPK..KDDDDDK.",
    "..........KppppppppppppK...KKKKK..",
    "..........KppYYppppYYppK..........",
    "..........KppppKKKKppppK..........",
    "..........KdddK....KdddK..........",
    "..........KDDDKK..KKDDDK..........",
    "..........KKKKKK..KKKKKK..........",
    "..................................",
]

LUCKY_ROOKIE = [
    "..................................",
    "...........KKKKKKKKKKKK...........",
    ".........KKOOOOOOOOOOOOKK.........",
    "........KOOYYOOOOOOOOOOOOOK.......",
    ".......KOOYYYYOOOOOOOOOOOOOK......",
    ".......KOOOOOOOOOOOOOOOOOOOK......",
    "......KRRRRRRRRRRRRRRRRRRRRKKK....",
    "......KrrrrrrrrrrrrrrrrrrrrrrrK...",
    "........KDDdDDDDDDDDDDdDDK.KKK....",
    "........KSSsDDDDDDDDDDsSSK........",
    "........KSSKWEKSSSSKWEKSSK........",
    "........KSSKEEKSSSSKEEKSSK........",
    "........KSSBBSSSSSSSSBBSSK........",
    "........KSSSSSKWWWWKSSSSSK........",
    ".........KSSSSSKKKKSSSSSK.........",
    "..........KSSSSSSSSSSSSK..........",
    "...........KKSSSSSSSSKK...........",
    ".........KKOOKKKKKKKKOOKK.........",
    "........KOOOOKWWKKWWKOOOOK........",
    ".......KOOyOOKOOOOOOKOOyOOK.KKKKKK",
    ".......KOOyOOKOOYYOOKOOyOOKKWWWWWK",
    ".......KOOOOOKOYKKYOKOOOOOKWKWWKWK",
    ".......KOOOOOKOOYYOOKOOOOOKWWWKWWK",
    "........KOOOKOOOOOOOOOKOOOKWKWWKWK",
    "........KyyOKOOOOOOOOOKyyOKWWWWWWK",
    ".........KKKNNNNNNNNNNKKK..KKKKKK.",
    "...........KNNNNNNNNNNK...........",
    "...........KnnNNNNNNnnK...........",
    "...........KnnnKKKKnnnK...........",
    "...........KnnnK..KnnnK...........",
    "..........KWWWWK..KWWWWK..........",
    "..........KGOOGK..KGOOGK..........",
    "..........KKKKKK..KKKKKK..........",
    "..................................",
]

STUDENT = [
    "..................................",
    "............KKK..KKK..............",
    "..........KKDDDKDDDDKK............",
    ".........KDDdDDDDDDdDDK...........",
    "........KDDdDDDDDDDDdDDK..........",
    ".......KDDDDDDDDDDDDDDDDK.........",
    ".......KDDdDDDDDDDDDDdDDK.........",
    ".......KDDKDDdDDDDdDDKDDK.........",
    "........KSSsDDDDDDDDsSSK..........",
    "........KSSKWEKSSSSKWEKSSK........",
    "........KSSKEEKSSSSKEEKSSK........",
    "........KSSmmmKSSSSKmmmSSK........",
    "........KSSSSSSsSSsSSSSSSK........",
    "........KSSSSSSKKKKSSSSSSK........",
    ".........KSSSSKssssKSSSSK.........",
    "..........KSSSSSSSSSSSSK..........",
    "...........KKSSSSSSSSKK...........",
    ".........KKGGKKKKKKKKGGKK.........",
    "........KGGGGKWWKKWWKGGGGK........",
    "..KKKKKKKGGgGKGGKKGGKGgGGK.KKKKK..",
    ".KMMMMMMKGGgGKGGKKGGKGgGGKKWWWWWK.",
    ".KMgMgMMKGGGGKGGGGGGKGGGGKWDDDDWK.",
    ".KMMMMMMKGGGGKGGKKGGKGGGGKWDWWDWK.",
    ".KMgMgMMKGGGKKGGKKGGKKGGGKWDWWDWK.",
    ".KMMMMMMKggGKGGGGGGGGKggGKWDDDDWK.",
    "..KKKKKK.KKKNNNNNNNNNNKKK..KKKKK..",
    "...........KNNNNNNNNNNK...........",
    "...........KnnNNNNNNnnK...........",
    "...........KnnnKKKKnnnK...........",
    "...........KnnnK..KnnnK...........",
    "..........KggggK..KggggK..........",
    "..........KWWWWK..KWWWWK..........",
    "..........KKKKKK..KKKKKK..........",
    "..................................",
]

PROFESSOR = [
    "..................................",
    "..........KKKKKKKKKKKKKK..........",
    "........KKMMMMMMMMMMMMMMKK........",
    ".......KMMmMMMMMMMMMMMMmMMK.......",
    "......KMMmMMmMMMMMMMMmMMmMMK......",
    "......KMMMMMMMMMMMMMMMMMMMMK......",
    "......KMMmMMSSSSSSSSSSMMmMMK......",
    ".......KMMSSKKKKKKKKKKSSMMK.......",
    ".......KSSKKGGKSSSSKGGKKSSK.......",
    ".......KSKGGWEKSSSSKWEGGKSK.......",
    ".......KSKGGEEKSSSSKEEGGKSK.......",
    ".......KSSKKKKSSSSSSKKKKSSK.......",
    ".......KSSSSSSsSSSSsSSSSSSK.......",
    "........KSSSMMMMMMMMMMSSSK........",
    "........KSSMMMmKKKKmMMMSSK........",
    ".........KSSMMMMMMMMMMSSK.........",
    "..........KKSSSSSSSSSSKK..........",
    "........KKddKKKKKKKKKKddKK........",
    ".......KddddKWWRRRRWWKddddK.......",
    "......KddDddKWWWRRWWWKddDddK.KKKKK",
    "......KddDddKddWRRWddKddDddKKMMMMK",
    "......KddDddKddWRRWddKddDddKMRRRMK",
    "......KddDddKddWRRWddKddDddKMRMMMK",
    ".......KdddKddddRRddddKdddKKMRRMMK",
    ".......KdddKddddRRddddKdddKKMRMMMK",
    "........KKKddddddddddddKKK..KKKKKK",
    "..........KddddddddddddK..........",
    "..........KggggggggggggK..........",
    "..........KggggKKKKggggK..........",
    "..........KggggK..KggggK..........",
    ".........KddddK....KddddK.........",
    ".........KDDDDK....KDDDDK.........",
    ".........KKKKKK....KKKKKK.........",
    "..................................",
]


def grid_to_image(grid: list[str]) -> Image.Image:
    h = len(grid)
    w = max(len(r) for r in grid)
    img = Image.new("RGBA", (w, h), (0, 0, 0, 0))
    px = img.load()
    for y, row in enumerate(grid):
        for x, ch in enumerate(row):
            px[x, y] = COMMON_PAL.get(ch, (0, 0, 0, 0))
    return img


def main() -> int:
    ASSETS_DIR.mkdir(parents=True, exist_ok=True)
    SPRITES_DIR.mkdir(parents=True, exist_ok=True)

    roster = [
        ("quick_coder", QUICK_CODER),
        ("wise_scholar", WISE_SCHOLAR),
        ("lucky_rookie", LUCKY_ROOKIE),
        ("student", STUDENT),
        ("professor", PROFESSOR),
    ]

    previews = []
    for name, grid in roster:
        img = grid_to_image(grid)
        # Save crisp 10x PNG asset for reference
        asset_png = ASSETS_DIR / f"{name}_pixel.png"
        img.resize((img.width * 10, img.height * 10), Image.Resampling.NEAREST).save(asset_png)

        # Save 34x17 truecolor half-block CLI sprite (exact 1:1 pixels, zero blur)
        sprite_txt = to_halfblock(img, cols=34, rows=17, crisp=True)
        out_txt = SPRITES_DIR / f"{name}.txt"
        out_txt.write_text(sprite_txt, encoding="utf-8")

        # Build preview tile on dark terminal background
        tile = Image.new("RGBA", (34, 34), (16, 16, 22, 255))
        tile.alpha_composite(img)
        previews.append((name, tile.resize((34 * 8, 34 * 8), Image.Resampling.NEAREST)))
        print(f"generated {name}: {out_txt} ({len(sprite_txt)} bytes)")

    # Build a single contact sheet PNG for fast visual QA
    tile_w, tile_h = 34 * 8, 34 * 8
    pad = 12
    sheet = Image.new("RGBA", (len(previews) * (tile_w + pad) + pad, tile_h + pad * 2), (10, 10, 14, 255))
    for i, (_, tile) in enumerate(previews):
        sheet.paste(tile, (pad + i * (tile_w + pad), pad))
    sheet_path = PREVIEW_DIR / "roster_sprites_qa.png"
    sheet.save(sheet_path)
    print(f"contact sheet: {sheet_path}")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
