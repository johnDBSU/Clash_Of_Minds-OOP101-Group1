# Python 3, tools/build_code_knight.py, emits ANSI-colored Unicode CodeKnight sprite
from pathlib import Path

RST = "\x1b[0m"
STEEL = "\x1b[38;2;184;212;232m"
ARMOR = "\x1b[38;2;107;163;204m"
DARK = "\x1b[38;2;64;102;140m"
CYAN = "\x1b[38;2;0;245;255m"
GLOW = "\x1b[38;2;150;255;255m"
GOLD = "\x1b[38;2;255;210;102m"
CAPE = "\x1b[38;2;45;110;210m"

lines = [
    f"             {CYAN}▲{RST}   {CYAN}▲{RST}",
    f"            {STEEL}╱ ╲{ARMOR}_{STEEL}╱ ╲{RST}",
    f"           {STEEL}╔═══════╗{RST}        {GLOW}╱╲{RST}",
    f"           {STEEL}║ {DARK}▀▄ ▄▀ {STEEL}║{RST}       {CYAN}╱▒▒╲{RST}",
    f"           {STEEL}║  {GLOW}◉ ◉  {STEEL}║{RST}      {CYAN}╱▒▒▒▒╲{RST}",
    f"    {GOLD}╔═════╗{STEEL}╚═══╤═══╝{RST}     {CYAN}╱▒▒{GLOW}╱{RST}",
    f"    {GOLD}║ {CYAN}╔═╗ {GOLD}║{ARMOR} ╱══╧══╲{RST}     {CYAN}╱▒▒{GLOW}╱{RST}",
    f"    {GOLD}║ {CYAN}║<║ {GOLD}║{ARMOR}╱ {STEEL}╔═{GLOW}◈{STEEL}═╗ {ARMOR}╲{RST}   {CYAN}╱▒▒{GLOW}╱{RST}",
    f"    {GOLD}║ {CYAN}║/║ {GOLD}║{CAPE}  {STEEL}║{ARMOR}███{STEEL}║  {ARMOR}╲ {GOLD}╱╬═╝{RST}",
    f"    {GOLD}║ {CYAN}║>║ {GOLD}║{CAPE}  {GOLD}╠═══╣{RST}   {ARMOR}╲{GOLD}╬╯{RST}",
    f"    {GOLD}║ {CYAN}╚═╝ {GOLD}║{CAPE}  {ARMOR}║   ║{CAPE}   ╲{RST}",
    f"    {GOLD}╚══╤══╝{RST}  {ARMOR}║ {DARK}╷ {ARMOR}║{CAPE}    ╲{RST}",
    f"       {GOLD}▼{RST}    {STEEL}╔╝ {DARK}│ {STEEL}╚╗{RST}",
    f"           {STEEL}═╝  {DARK}┴  {STEEL}╚═{RST}",
]

out = Path(r"C:\Users\acebr\Documents\Z2NDYR\Clash_Of_Minds-OOP101-Group1\sprites\code_knight.txt")
out.parent.mkdir(parents=True, exist_ok=True)
out.write_text("\n".join(lines) + "\n", encoding="utf-8")
print(f"wrote {out} ({len(lines)} lines)")
