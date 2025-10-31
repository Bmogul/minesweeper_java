# Minesweeper

A classic Minesweeper game implementation in Java using Swing GUI framework. Created in 2020 as a senior year high school project for Data Structures and Algorithms coursework.

## What is Minesweeper?

Minesweeper is a logic puzzle game where the player must uncover all squares on a grid that don't contain mines, while avoiding clicking on any mines. Each revealed square shows a number indicating how many adjacent squares contain mines. The player uses this information to deduce safe squares and mark potential mine locations.

## Features

- **Three difficulty levels:**
  - Beginner: 9x9 grid with 10 mines
  - Intermediate: 16x16 grid with 40 mines
  - Expert: 16x30 grid with 99 mines

- **GUI features:**
  - Timer to track game duration
  - Mine counter display
  - Reset button with smiley face icon
  - Menu bar for game modes and icon themes
  - Custom mine-sweeper font

- **Icon themes:** Basic, Futuristic, and Fantasy (menu options provided)

## High-Level Structure

### Main Class: `Minesweeper`
The single-class architecture extends `JPanel` and implements `ActionListener` and `MouseListener` for event handling.

```
Minesweeper.java (550 lines)
├── GUI Components
│   ├── JFrame (main window)
│   ├── JMenuBar (game mode selection)
│   ├── Score panel (mines counter, reset button, timer)
│   └── Grid of JToggleButtons (game board)
├── Game Logic
│   ├── Board initialization
│   ├── Mine placement
│   ├── Adjacent mine counting
│   ├── Cell expansion (flood fill)
│   └── Game state management
└── Event Handlers
    ├── Mouse events (clicks)
    ├── Action events (menu items, reset)
    └── Timer updates
```

### Key Data Structures

- **`JToggleButton[][] togglers`**: 2D array representing the game grid
- **`ArrayList<JToggleButton> mineList`**: List tracking all mine locations
- **Client Properties**: Each button stores metadata:
  - `row`: Grid row position
  - `column`: Grid column position
  - `state`: Cell value (0-8 for adjacent mine count, 9 for mine)

### Assets
- `mine.png`, `flagged.png`, `flagC.png` - Game icons
- `smileyC.png` through `smileyC4.png` - Reset button states
- `block.png`, `empty.png` - Cell states
- `mine-sweeper.ttf` - Custom font

## Theory & Algorithms

### 1. Mine Placement (Random Distribution)
**Algorithm:** Random sampling without replacement

```
setBoard(JToggleButton selected):
  - Generate random (row, col) coordinates
  - If cell is empty (state=0) and not the first clicked cell:
    - Mark as mine (state=9)
    - Add to mineList
  - Repeat until required mine count reached
```

**Theory:** Ensures the first click is always safe by excluding it from mine placement. Uses rejection sampling for uniform random distribution.

### 2. Adjacent Mine Counting
**Algorithm:** 8-directional neighbor checking

For each non-mine cell:
```
for each cell (i, j):
  count = 0
  for x in [-1, 0, 1]:
    for y in [-1, 0, 1]:
      if (i+x, j+y) is valid and contains mine:
        count++
  cell.state = count
```

**Theory:** Implements a kernel convolution pattern, checking all 8 adjacent cells (Moore neighborhood) to compute mine proximity values.

### 3. Cell Expansion (Flood Fill)
**Algorithm:** Recursive depth-first search (DFS)

```
expand(r, c):
  if cell already revealed: return
  reveal cell(r, c)

  if cell.state > 0:
    display number
  else:  // state = 0, no adjacent mines
    for each neighbor (r1, c1):
      if not revealed:
        expand(r1, c1)  // recursive call
```

**Theory:** Uses recursive flood fill to automatically reveal connected regions of zero-mine cells. This is a DFS traversal of the implicit graph where edges connect adjacent cells. The algorithm stops recursion at cells with adjacent mines (state > 0), forming natural boundaries.

**Time Complexity:** O(R × C) worst case where R and C are grid dimensions
**Space Complexity:** O(R × C) due to recursion stack in worst case

### 4. Game State Management
**States tracked:**
- `gameEnd`: Boolean flag (true = game not active)
- `firstClick`: Ensures safe first move
- `timePassed`: Elapsed seconds since game start
- Button selection states: Revealed vs unrevealed cells

### 5. Event-Driven Architecture
Uses Java Swing's observer pattern:
- **MouseListener**: Handles left-click (reveal) and right-click (flag) events
- **ActionListener**: Processes menu selections and reset button
- **Timer**: Updates display every second using `TimerTask`

## Technical Implementation Details

### Color Coding for Numbers
Numbers 1-8 have distinct colors indicating adjacent mine count:
- 1: Blue
- 2: Green
- 3: Red
- 4: Purple
- 5: Maroon
- 6: Cyan
- 7: Black
- 8: Gray

### Edge Case Handling
- Array bounds checking using try-catch blocks
- First-click safety mechanism
- Disabled flagging after game over
- State validation before cell operations

## How to Run

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- All asset files (PNG images and TTF font) in same directory

### Compilation
```bash
javac Minesweeper.java
```

### Execution
```bash
java Minesweeper
```

## Code Notes

This was written as a learning project in 2020 during senior year of high school. The code demonstrates:
- Understanding of Java Swing GUI programming
- Implementation of classic game algorithms (flood fill, random placement)
- Event-driven programming patterns
- Data structure usage (2D arrays, ArrayLists)
- Recursion for graph traversal

Some architectural decisions reflect the learning context:
- Single-class design (could be refactored into MVC pattern)
- Mix of imperative and event-driven styles
- Commented-out experimental code preserved
- Direct GUI manipulation rather than separation of concerns

## Known Limitations

- Right-click flagging functionality commented out in `mouseReleased()` (lines 240-274)
- Icon theme switching menu items don't have implementations
- No win condition checking implemented
- Timer doesn't stop on game over
- No persistent high scores or statistics

## Future Enhancements (2020 project scope)

Potential improvements that could be added:
- Complete flagging mechanism
- Win condition detection
- Difficulty customization
- Sound effects
- High score tracking
- Better separation of game logic and UI code

---

*Project created as part of Data Structures and Algorithms coursework at SBHS (2020)*
