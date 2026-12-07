# Tetris

My Tetris, originally written in Java for AP Computer Science (2021–22), now being
rebuilt for the web. A playable version lives on my site at emilykwan.com/tetris.

## What's here

```
java/            The original Java project (final version, May 2022)
  Tetris.java      game loop, controls, line clears, scoring and levels   (mine)
  Tetrad.java      the 7 pieces, movement, rotation about a pivot block    (mine)
  Block.java       a single block on the grid           (course starter code, completed by me)
  MyBoundedGrid.java  the 20×10 grid                     (course starter code, completed by me)
  Location.java    row/column location                   (course starter code)
  BlockDisplay.java   Swing window that draws the grid   (course starter code)
  ArrowListener.java  keyboard interface                 (course starter code)
```

Starter code credits are in each file's header (Dave Feinberg, Richard Page,
Susan King, Alyce Brady, Chris Nevison, Cay Horstmann, Anu Datar, Ryan Adolf,
Adheet Gahesh and the APCS Development Committee).

## Run the Java version

Needs a JDK (Java 8+).

```bash
cd java
javac *.java
java Tetris
```

Controls: ← → move, ↓ soft drop, ↑ rotate, space hard drop.

## How it works

- **Pieces.** `Tetrad` picks one of 7 shapes at random. Each is 4 `Block`s placed at
  fixed spawn locations; `blocks[0]` is the pivot.
- **Moving.** `translate(dr, dc)` lifts the blocks off the grid, checks that the target
  cells are in bounds and empty, then either places them there or puts them back.
- **Rotating.** `rotate()` turns every block 90° clockwise around the pivot:
  `(r, c) → (pr − pc + c, pr + pc − r)`. The O piece doesn't rotate.
- **Line clears.** After a piece lands, every full row is removed and everything above
  shifts down one row.
- **Scoring.** 40 / 100 / 300 / 1200 × level for 1 / 2 / 3 / 4 rows (the original
  Nintendo scoring). Every 10 cleared rows is a new level, and pieces fall faster.

## Known bugs in the Java version

These are fixed in the web version:

1. `play()` sleeps **10 seconds** before each new piece (`Thread.sleep(10000)`; the
   comment says 1000).
2. The fall delay is `1000 − 250 × level`, which hits 0 at level 4 and goes negative at
   level 5, so `Thread.sleep` throws and the game crashes.
3. Multi-row clears score 40 per row instead of 100/300/1200, because
   `completedAtOnce` resets after every row.
4. No game over: a new piece can spawn on top of existing blocks.

## Ideas for next versions

- Next-piece preview, hold, ghost piece
- 7-bag randomizer instead of pure random
- Wall kicks so pieces can rotate next to walls
- High score saved in the browser
