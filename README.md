# Canvas CLI Assessment

Java CLI implementation of the Canvas assessment.

Commands:
- `C w h` - create a canvas
- `L x1 y1 x2 y2` - horizontal/vertical line
- `R x1 y1 x2 y2` - rectangle
- `B x y c` - bucket fill
- `Q` - quit

Coordinates are 1-based as shown in the assessment. Only horizontal and
vertical lines are supported. Bucket fill uses iterative BFS. State is kept
in memory, so every application invocation starts clean.

## Run

Requires Java 17+.

```bash
./start.sh
```

Example:
```text
C 20 4
L 1 2 6 2
L 6 3 6 4
R 14 1 18 3
B 10 3 o
Q
```

## Test

```bash
./test.sh
```

No third-party dependencies are required.
