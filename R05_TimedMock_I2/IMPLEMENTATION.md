# Rescue route | 65 minutes | 45 marks

Part 2 of 2   /   Run Reference.jar first. The 3 x 4 board, Check button, labels and listeners are supplied. Work only in the TODO methods. Leave the generated form code alone.

## A1   Maze constructor, isWall and setWall (5)

Throw IllegalArgumentException for nonpositive dimensions (1). Allocate separate boolean grids for walls and temporary marks (2). Read and write walls by row and column (2).

## A2   Maze.hasPath (13)

Reject out-of-bounds cells, walls and marks before accepting the bottom-right goal (5). Mark the current cell (2). Search recursively up, down, left and right (4). Undo marks even on success (2).

## B1 - B3   BoardPanel (12)

side() fits the largest integer squares at the top left on resize (3). edit(x,y,button) maps pixels to cells, sets walls on left press and clears on right (3). Return false for unused margins, negative coordinates, zero side or other buttons. Otherwise return true (2). In paintComponent draw white free cells, black walls and grey outlines (4).

## C   AttemptLog.record, get and toString (9)

Use a HashMap<String,Integer> (2). Increment the given key once (3). Return zero for missing keys (2). Match this initial format exactly (2)   Success: 0 | Failure: 0

## D   Main.checkRoute (6)

Call board.maze.hasPath(0,0) once (2). Record Success or Failure once (2). Set statusLabel to that word and totalsLabel to the log text (2). Valid edits already restore Ready without clearing totals.

Check the open board. Block the start and check again. Clear it and check once more. Expect Success: 2 | Failure: 1. Block the goal and repeat Check twice. Verify that clicks outside the grid leave the status unchanged.
