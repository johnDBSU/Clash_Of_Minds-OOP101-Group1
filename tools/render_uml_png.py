# Python 3, tools/render_uml_png.py, Windows 11 x64
# Renders a crisp high-resolution UML Class Diagram PNG for Clash of Minds.
import math
from pathlib import Path
from PIL import Image, ImageDraw, ImageFont

OUT_PROJ = Path(r"C:\Users\acebr\Documents\Z2NDYR\Clash_Of_Minds-OOP101-Group1\screenshots\uml_class_diagram.png")
OUT_ART = Path(r"C:\Users\acebr\.gemini\antigravity\brain\f2a9f678-3b58-452c-b38d-a978528e0fb1\uml_class_diagram.png")

W, H = 2600, 1780
BG = (248, 250, 252)
TEXT = (15, 23, 42)
MUTED = (71, 85, 105)
LINE = (51, 65, 85)
CARD_BG = (255, 255, 255)
SHADOW = (226, 232, 240)

PAL = {
    "entry":    ((37, 99, 235),   (239, 246, 255)),  # blue
    "abstract": ((124, 58, 237),  (245, 243, 255)),  # purple
    "hero":     ((8, 145, 178),   (236, 254, 255)),  # cyan
    "enemy":    ((220, 38, 38),   (254, 242, 242)),  # red
    "quiz":     ((217, 119, 6),   (255, 251, 235)),  # amber
    "enum":     ((219, 39, 119),  (253, 242, 248)),  # pink
    "util":     ((5, 150, 105),   (236, 253, 245)),  # emerald
}


def load_font(size: int, bold: bool = False, mono: bool = False):
    candidates = []
    if mono:
        candidates = ["consolab.ttf" if bold else "consola.ttf", "courbd.ttf" if bold else "cour.ttf"]
    else:
        candidates = ["segoeuib.ttf" if bold else "segoeui.ttf", "arialbd.ttf" if bold else "arial.ttf"]
    for name in candidates:
        p = Path("C:/Windows/Fonts") / name
        if p.is_file():
            return ImageFont.truetype(str(p), size)
    return ImageFont.load_default()


F_TITLE = load_font(40, bold=True)
F_SUB = load_font(20, bold=False)
F_CLS = load_font(22, bold=True)
F_STEREO = load_font(15, bold=True)
F_MEM = load_font(16, mono=True)
F_LBL = load_font(15, bold=True)
F_LEG = load_font(16, bold=False)


class Box:
    def __init__(self, key, title, stereotype, fields, methods, kind, x, y, w):
        self.key = key
        self.title = title
        self.stereotype = stereotype
        self.fields = fields
        self.methods = methods
        self.kind = kind
        self.x = x
        self.y = y
        self.w = w

        header_h = 56 if stereotype else 40
        fields_h = max(14, len(fields) * 21 + 14) if fields else 14
        methods_h = max(14, len(methods) * 21 + 14) if methods else 14
        self.header_h = header_h
        self.fields_h = fields_h
        self.h = header_h + fields_h + methods_h

    @property
    def cx(self): return self.x + self.w // 2
    @property
    def cy(self): return self.y + self.h // 2
    @property
    def top(self): return (self.cx, self.y)
    @property
    def bottom(self): return (self.cx, self.y + self.h)
    @property
    def left(self): return (self.x, self.cy)
    @property
    def right(self): return (self.x + self.w, self.cy)


def draw_box(draw: ImageDraw.ImageDraw, b: Box):
    accent, tint = PAL[b.kind]
    # Drop shadow
    draw.rounded_rectangle([b.x + 5, b.y + 5, b.x + b.w + 5, b.y + b.h + 5], radius=10, fill=SHADOW)
    # Main card
    draw.rounded_rectangle([b.x, b.y, b.x + b.w, b.y + b.h], radius=10, fill=CARD_BG, outline=accent, width=3)
    # Header fill
    draw.rounded_rectangle([b.x + 2, b.y + 2, b.x + b.w - 2, b.y + b.header_h], radius=8, fill=tint)
    draw.rectangle([b.x + 2, b.y + b.header_h - 8, b.x + b.w - 2, b.y + b.header_h], fill=tint)
    draw.line([(b.x, b.y + b.header_h), (b.x + b.w, b.y + b.header_h)], fill=accent, width=2)

    cur_y = b.y + 8
    if b.stereotype:
        st = f"<<{b.stereotype}>>"
        sw = draw.textlength(st, font=F_STEREO)
        draw.text((b.x + (b.w - sw) / 2, cur_y), st, fill=accent, font=F_STEREO)
        cur_y += 20
    tw = draw.textlength(b.title, font=F_CLS)
    draw.text((b.x + (b.w - tw) / 2, cur_y), b.title, fill=TEXT, font=F_CLS)

    # Fields
    fy = b.y + b.header_h + 7
    for f in b.fields:
        draw.text((b.x + 12, fy), f, fill=TEXT, font=F_MEM)
        fy += 21

    # Divider between fields and methods
    div_y = b.y + b.header_h + b.fields_h
    draw.line([(b.x + 1, div_y), (b.x + b.w - 1, div_y)], fill=(203, 213, 225), width=2)

    # Methods
    my = div_y + 7
    for m in b.methods:
        draw.text((b.x + 12, my), m, fill=TEXT, font=F_MEM)
        my += 21


def draw_dashed_line(draw, p1, p2, color=LINE, width=2, dash=10, gap=7):
    x1, y1 = p1
    x2, y2 = p2
    dist = math.hypot(x2 - x1, y2 - y1)
    if dist == 0:
        return
    dx, dy = (x2 - x1) / dist, (y2 - y1) / dist
    pos = 0
    while pos < dist:
        end = min(pos + dash, dist)
        draw.line([(x1 + dx * pos, y1 + dy * pos), (x1 + dx * end, y1 + dy * end)], fill=color, width=width)
        pos += dash + gap


def draw_polyline(draw, pts, dashed=False, color=LINE, width=2):
    for i in range(len(pts) - 1):
        if dashed:
            draw_dashed_line(draw, pts[i], pts[i + 1], color=color, width=width)
        else:
            draw.line([pts[i], pts[i + 1]], fill=color, width=width)


def draw_arrow_head(draw, p_from, p_to, kind="open", color=LINE):
    x1, y1 = p_from
    x2, y2 = p_to
    ang = math.atan2(y2 - y1, x2 - x1)
    size = 15
    a1 = ang + math.radians(150)
    a2 = ang - math.radians(150)
    p1 = (x2 + size * math.cos(a1), y2 + size * math.sin(a1))
    p2 = (x2 + size * math.cos(a2), y2 + size * math.sin(a2))
    if kind == "inherit":
        draw.polygon([(x2, y2), p1, p2], fill=BG, outline=color, width=2)
    else:
        draw.line([(x2, y2), p1], fill=color, width=2)
        draw.line([(x2, y2), p2], fill=color, width=2)


def draw_diamond(draw, p_at, p_toward, filled=True, color=LINE):
    x1, y1 = p_at
    x2, y2 = p_toward
    ang = math.atan2(y2 - y1, x2 - x1)
    d = 12
    w = 7
    tip = (x1, y1)
    far = (x1 + 2 * d * math.cos(ang), y1 + 2 * d * math.sin(ang))
    mid = (x1 + d * math.cos(ang), y1 + d * math.sin(ang))
    perp = ang + math.pi / 2
    left = (mid[0] + w * math.cos(perp), mid[1] + w * math.sin(perp))
    right = (mid[0] - w * math.cos(perp), mid[1] - w * math.sin(perp))
    draw.polygon([tip, left, far, right], fill=color if filled else BG, outline=color, width=2)


def draw_label(draw, text, x, y, color=MUTED):
    tw = draw.textlength(text, font=F_LBL)
    draw.rectangle([x - tw / 2 - 5, y - 10, x + tw / 2 + 5, y + 11], fill=BG)
    draw.text((x - tw / 2, y - 9), text, fill=color, font=F_LBL)


def main():
    img = Image.new("RGB", (W, H), BG)
    draw = ImageDraw.Draw(img)

    # Title bar
    title = "Clash of Minds — UML Class Diagram"
    sub = "OOP 101 (Group 1)  •  Encapsulation  |  Inheritance  |  Polymorphism  |  Abstraction"
    draw.text((60, 32), title, fill=TEXT, font=F_TITLE)
    draw.text((60, 84), sub, fill=MUTED, font=F_SUB)
    draw.line([(60, 120), (W - 60, 120)], fill=(203, 213, 225), width=2)

    # Row 1: Main, Game, BattleManager, QuestionBank, QuestionMode
    boxes = {}
    b_list = [
        Box("Main", "Main", None, [], ["+ main(args: String[]): void"], "entry", 60, 155, 295),
        Box("Game", "Game", None,
            ["- questionBank: QuestionBank", "- random: Random", "- runQuestionsAsked: int", "- runCorrectAnswers: int", "- runEnemiesDefeated: int"],
            ["+ start(): void", "- runGameLoop(): void", "- chooseHero(): Player", "- playAllStages(p: Player): void", "- playStage(p: Player, s: int): boolean", "- addCustomQuestionMenu(): void", "- manageCustomQuestionsMenu(): void"],
            "entry", 425, 155, 420),
        Box("BattleManager", "BattleManager", None,
            ["- player: Player", "- enemy: Enemy", "- questionBank: QuestionBank", "- stageLabel: String", "- questionsAsked: int", "- correctAnswers: int"],
            ["+ run(): boolean", "+ getQuestionsAsked(): int", "+ getCorrectAnswers(): int", "- playerAttackTurn(): void", "- askQuestionWithLuck(q): int"],
            "entry", 930, 155, 390),
        Box("QuestionBank", "QuestionBank", None,
            ["- easyPool: List<Question>", "- hardPool: List<Question>", "- customQuestions: List<Question>", "- mode: QuestionMode"],
            ["+ getRandomQuestion(d): Question", "+ addCustomQuestion(q): boolean", "+ removeCustomQuestion(i): boolean", "+ setMode(m: QuestionMode): void"],
            "quiz", 1425, 155, 420),
        Box("Question", "Question", None,
            ["- text: String", "- choices: String[]", "- answerIndex: int", "- difficulty: Difficulty"],
            ["+ getText(): String", "+ getChoices(): String[]", "+ getAnswerIndex(): int", "+ getDifficulty(): Difficulty"],
            "quiz", 1950, 155, 340),
        Box("QuestionMode", "QuestionMode", "enumeration",
            ["BUILT_IN_AND_CUSTOM", "CUSTOM_ONLY"], [], "enum", 2330, 155, 225),
        Box("Difficulty", "Difficulty", "enumeration",
            ["EASY", "HARD"], [], "enum", 2330, 345, 225),

        # Row 2: Abstract Player, Abstract Enemy, ConsoleUtil, SpriteLoader
        Box("Player", "Player", "abstract",
            ["- name: String", "- maxHp: int", "- attackPower: int", "- perkDescription: String", "- hp: int"],
            ["+ isDefeated(): boolean", "+ heal(amount: int): void", "+ getDamageRoll(): int", "+ takeDamage(raw: int): void", "+ onBattleWon(): void", "+ canUseLuck(): boolean", "+ useLuckCharge(): void", "+ getHudBadge(): String", "+ getArt(): String {abstract}"],
            "abstract", 460, 610, 390),
        Box("Enemy", "Enemy", "abstract",
            ["- name: String", "- maxHp: int", "- attackPower: int", "- hp: int"],
            ["+ isDefeated(): boolean", "+ takeDamage(dmg: int): void", "+ getQuestionDifficulty(): Difficulty*", "+ getIntroLine(): String*", "+ getArt(): String*"],
            "abstract", 1320, 660, 420),
        Box("ConsoleUtil", "ConsoleUtil", "utility",
            ["+ BOX_WIDTH: int = 82", "+ ANSI_RESET: String"],
            ["+ printGameTitle(): void", "+ printBox(...): void", "+ printDoubleBox(...): void", "+ buildBar(hp, max): String", "+ readChoice(p, min, max): int", "+ readNonEmptyLine(p): String"],
            "util", 1950, 610, 370),
        Box("SpriteLoader", "SpriteLoader", "utility",
            ["- SPRITES_DIR: String"],
            ["+ load(id, fallback): String"],
            "util", 1950, 940, 370),

        # Row 3: 4 Concrete Heroes + 2 Concrete Enemies
        Box("CodeKnight", "CodeKnight", None,
            ["- DAMAGE_REDUCTION_PERCENT: int"],
            ["+ takeDamage(raw: int): void", "+ getArt(): String"],
            "hero", 55, 1185, 330),
        Box("QuickCoder", "QuickCoder", None,
            ["- CRIT_CHANCE_PERCENT: int", "- CRIT_MULTIPLIER: int"],
            ["+ getDamageRoll(): int", "+ getArt(): String"],
            "hero", 415, 1185, 315),
        Box("WiseScholar", "WiseScholar", None,
            ["- HEAL_PERCENT: int"],
            ["+ onBattleWon(): void", "+ getArt(): String"],
            "hero", 760, 1185, 290),
        Box("LuckyRookie", "LuckyRookie", None,
            ["- luckCharges: int"],
            ["+ canUseLuck(): boolean", "+ useLuckCharge(): void", "+ getHudBadge(): String", "+ getArt(): String"],
            "hero", 1080, 1185, 305),

        Box("Student", "Student", None,
            ["- spriteId: String"],
            ["+ getQuestionDifficulty(): Difficulty", "+ getIntroLine(): String", "+ getArt(): String"],
            "enemy", 1450, 1185, 395),
        Box("Professor", "Professor", None,
            ["- subject: String"],
            ["+ getSubject(): String", "+ getQuestionDifficulty(): Difficulty", "+ getIntroLine(): String", "+ getArt(): String"],
            "enemy", 1885, 1185, 395),
    ]

    for b in b_list:
        boxes[b.key] = b

    # Draw connectors BEFORE boxes so arrowheads sit cleanly on edges
    # Main -> Game
    p1 = boxes["Main"].right
    p2 = (boxes["Game"].x, boxes["Main"].cy)
    draw_polyline(draw, [p1, p2])
    draw_arrow_head(draw, p1, p2)
    draw_label(draw, "launches", (p1[0] + p2[0]) / 2, p1[1] - 14)

    # Game ..> BattleManager
    p1 = (boxes["Game"].x + boxes["Game"].w, 275)
    p2 = (boxes["BattleManager"].x, 275)
    draw_polyline(draw, [p1, p2], dashed=True)
    draw_arrow_head(draw, p1, p2)
    draw_label(draw, "creates", (p1[0] + p2[0]) / 2, 260)

    # Game *-- QuestionBank (routed cleanly above BattleManager)
    pts = [(boxes["Game"].cx, boxes["Game"].y), (boxes["Game"].cx, 134), (boxes["QuestionBank"].cx, 134), (boxes["QuestionBank"].cx, boxes["QuestionBank"].y)]
    draw_polyline(draw, pts)
    draw_diamond(draw, pts[0], pts[1], filled=True)
    draw_label(draw, "owns (1)", (boxes["Game"].cx + boxes["QuestionBank"].cx) / 2, 134)

    # BattleManager --> QuestionBank
    p1 = (boxes["BattleManager"].x + boxes["BattleManager"].w, 275)
    p2 = (boxes["QuestionBank"].x, 275)
    draw_polyline(draw, [p1, p2])
    draw_arrow_head(draw, p1, p2)
    draw_label(draw, "draws from", (p1[0] + p2[0]) / 2, 260)

    # QuestionBank o-- Question
    p1 = (boxes["QuestionBank"].x + boxes["QuestionBank"].w, 275)
    p2 = (boxes["Question"].x, 275)
    draw_polyline(draw, [p1, p2])
    draw_diamond(draw, p1, p2, filled=False)
    draw_label(draw, "0..*", (p1[0] + p2[0]) / 2, 260)

    # QuestionBank --> QuestionMode (routed over Question)
    pts = [(boxes["QuestionBank"].x + boxes["QuestionBank"].w - 30, boxes["QuestionBank"].y),
           (boxes["QuestionBank"].x + boxes["QuestionBank"].w - 30, 134),
           (boxes["QuestionMode"].cx, 134),
           (boxes["QuestionMode"].cx, boxes["QuestionMode"].y)]
    draw_polyline(draw, pts)
    draw_arrow_head(draw, pts[-2], pts[-1])
    draw_label(draw, "uses", (pts[1][0] + pts[2][0]) / 2, 134)

    # Question --> Difficulty
    p1 = (boxes["Question"].x + boxes["Question"].w, 390)
    p2 = (boxes["Difficulty"].x, 390)
    draw_polyline(draw, [p1, p2])
    draw_arrow_head(draw, p1, p2)

    # BattleManager --> Player
    pts = [(boxes["BattleManager"].x + 110, boxes["BattleManager"].y + boxes["BattleManager"].h),
           (boxes["BattleManager"].x + 110, 565),
           (boxes["Player"].cx + 60, 565),
           (boxes["Player"].cx + 60, boxes["Player"].y)]
    draw_polyline(draw, pts)
    draw_arrow_head(draw, pts[-2], pts[-1])
    draw_label(draw, "uses", (pts[1][0] + pts[2][0]) / 2, 565)

    # BattleManager --> Enemy
    pts = [(boxes["BattleManager"].x + 280, boxes["BattleManager"].y + boxes["BattleManager"].h),
           (boxes["BattleManager"].x + 280, 565),
           (boxes["Enemy"].cx - 40, 565),
           (boxes["Enemy"].cx - 40, boxes["Enemy"].y)]
    draw_polyline(draw, pts)
    draw_arrow_head(draw, pts[-2], pts[-1])
    draw_label(draw, "uses", (pts[1][0] + pts[2][0]) / 2, 565)

    # Game ..> Player
    p1 = (boxes["Game"].cx, boxes["Game"].y + boxes["Game"].h)
    p2 = (boxes["Game"].cx, boxes["Player"].y)
    draw_polyline(draw, [p1, p2], dashed=True)
    draw_arrow_head(draw, p1, p2)
    draw_label(draw, "creates", p1[0], (p1[1] + p2[1]) / 2)

    # Inheritance tree: Heroes -> Player
    hero_bus_y = 1110
    p_bot = (boxes["Player"].cx, boxes["Player"].y + boxes["Player"].h)
    draw_polyline(draw, [(boxes["CodeKnight"].cx, hero_bus_y), (boxes["LuckyRookie"].cx, hero_bus_y)], color=PAL["hero"][0], width=3)
    draw_polyline(draw, [(p_bot[0], hero_bus_y), p_bot], color=PAL["hero"][0], width=3)
    draw_arrow_head(draw, (p_bot[0], hero_bus_y), p_bot, kind="inherit", color=PAL["hero"][0])
    draw_label(draw, "extends", p_bot[0] + 45, (hero_bus_y + p_bot[1]) / 2, color=PAL["hero"][0])
    for hk in ("CodeKnight", "QuickCoder", "WiseScholar", "LuckyRookie"):
        b = boxes[hk]
        draw_polyline(draw, [(b.cx, b.y), (b.cx, hero_bus_y)], color=PAL["hero"][0], width=3)

    # Inheritance tree: Enemies -> Enemy
    enemy_bus_y = 1110
    e_bot = (boxes["Enemy"].cx, boxes["Enemy"].y + boxes["Enemy"].h)
    draw_polyline(draw, [(boxes["Student"].cx, enemy_bus_y), (boxes["Professor"].cx, enemy_bus_y)], color=PAL["enemy"][0], width=3)
    draw_polyline(draw, [(e_bot[0], enemy_bus_y), e_bot], color=PAL["enemy"][0], width=3)
    draw_arrow_head(draw, (e_bot[0], enemy_bus_y), e_bot, kind="inherit", color=PAL["enemy"][0])
    draw_label(draw, "extends", e_bot[0] + 48, (enemy_bus_y + e_bot[1]) / 2, color=PAL["enemy"][0])
    for ek in ("Student", "Professor"):
        b = boxes[ek]
        draw_polyline(draw, [(b.cx, b.y), (b.cx, enemy_bus_y)], color=PAL["enemy"][0], width=3)

    # SpriteLoader dependency from Enemy (routed cleanly from Enemy right edge to SpriteLoader left edge)
    pts = [(boxes["Enemy"].x + boxes["Enemy"].w, boxes["Enemy"].y + boxes["Enemy"].h - 40),
           (1830, boxes["Enemy"].y + boxes["Enemy"].h - 40),
           (1830, boxes["SpriteLoader"].cy),
           boxes["SpriteLoader"].left]
    draw_polyline(draw, pts, dashed=True, color=PAL["util"][0])
    draw_arrow_head(draw, pts[-2], pts[-1], color=PAL["util"][0])
    draw_label(draw, "loads sprites", 1830, (pts[1][1] + pts[2][1]) / 2, color=PAL["util"][0])

    # ConsoleUtil dependency from BattleManager (dashed)
    pts = [(boxes["BattleManager"].x + boxes["BattleManager"].w, 425),
           (1900, 425),
           (1900, boxes["ConsoleUtil"].cy),
           (boxes["ConsoleUtil"].x, boxes["ConsoleUtil"].cy)]
    draw_polyline(draw, pts, dashed=True, color=PAL["util"][0])
    draw_arrow_head(draw, pts[-2], pts[-1], color=PAL["util"][0])
    draw_label(draw, "renders UI", 1830, 425, color=PAL["util"][0])

    # Draw all boxes on top
    for b in b_list:
        draw_box(draw, b)

    # Legend bar at bottom
    leg_y = H - 105
    draw.rounded_rectangle([60, leg_y, W - 60, H - 30], radius=10, fill=CARD_BG, outline=(203, 213, 225), width=2)
    legend_items = [
        ("entry", "Game Flow / Controller"),
        ("abstract", "Abstract Base Class"),
        ("hero", "Hero Subclass (extends Player)"),
        ("enemy", "Enemy Subclass (extends Enemy)"),
        ("quiz", "Question Engine"),
        ("enum", "Enumeration"),
        ("util", "Utility / Loader"),
    ]
    lx = 90
    for kind, label in legend_items:
        acc, tint = PAL[kind]
        draw.rounded_rectangle([lx, leg_y + 24, lx + 24, leg_y + 48], radius=4, fill=tint, outline=acc, width=2)
        draw.text((lx + 34, leg_y + 27), label, fill=TEXT, font=F_LEG)
        lx += int(draw.textlength(label, font=F_LEG)) + 72

    OUT_PROJ.parent.mkdir(parents=True, exist_ok=True)
    img.save(OUT_PROJ)
    img.save(OUT_ART)
    print(f"saved {OUT_PROJ} ({W}x{H})")


if __name__ == "__main__":
    main()
