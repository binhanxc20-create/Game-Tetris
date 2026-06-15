# OOP.20252 - Group 22 - Simple Tetris

A classic Tetris game built with Java Swing to demonstrate object-oriented
programming principles (Encapsulation, Inheritance, Polymorphism, Abstraction),
the Model-View-Controller architecture, and the Factory Method design pattern.
No game library is used.

**Supervisor:** Dr. Nguyen Thi Thu Trang
**Demo video:** https://youtu.be/y1e8vxomm74

## Members

| Name | Student ID | Role |
|------|------------|------|
| Đặng Thành Đạt | 202417106 | Leader, game core and integration |
| Lại Quốc Bình An | 202417090 | Mino logic, factory, and game state |
| Lê Đức Anh | 202417095 | Tetromino shapes |
| Phan Trung Trực | 202417208 | View, UI, and demo video |
| Trần Quang Trung | 202417209 | Score, playfield, input, and slides |

## Project Structure

- `sourcecode/` - Java source code
- `design/` - UML diagrams (Astah files and PNG exports)
- `report/` - Project report (.docx)
- `presentation/` - Presentation slides (.pptx)

## How to Run

Requires JDK 8 or newer. Tested on JDK 17.

**Windows (PowerShell):**

```powershell
New-Item -ItemType Directory -Force build
javac -d build (Get-ChildItem sourcecode -Recurse -Filter *.java).FullName
java -cp build main.Main
```

**macOS / Linux (bash):**

```bash
mkdir -p build
javac -d build $(find sourcecode -name "*.java")
java -cp build main.Main
```

## Controls

| Key | Action |
|-----|--------|
| Left arrow / A | Move left |
| Right arrow / D | Move right |
| Up arrow / W | Rotate |
| Down arrow / S | Soft drop |
| Space | Hard drop |
| P | Pause / Resume |
| H | Help |
| B | Back to menu |
| N | New game |
| Q | Quit |

## Tetromino Colors

| Piece | Class | Color |
|-------|-------|-------|
| I (Bar) | `Mino_Bar` | Cyan |
| L | `Mino_L1` | Orange |
| J | `Mino_L2` | Blue |
| O (Square) | `Mino_Square` | Yellow |
| T | `Mino_T` | Magenta |
| Z | `Mino_Z1` | Red |
| S | `Mino_Z2` | Green |
