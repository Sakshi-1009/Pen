# Pen Design - OOP Demonstration

## Overview
This project showcases an object-oriented approach to modeling different types of pens using Java interfaces, enums, and encapsulation. Each pen type follows a common contract but exhibits unique behavior when writing, opening/closing, and refilling.

## Architecture

```
+------------------+
|   <<enum>>       |
|   InkColor       |
|------------------|
| BLACK            |
| BLUE             |
| RED              |
| GREEN            |
+------------------+

+--------------------+
|   Refill           |
|--------------------|
| -inkColor: InkColor|
| -capacity: int     |
| -remaining: int    |
|--------------------|
| +useInk(int)       |
| +replenish()       |
| +hasInk(): boolean |
| +getRemaining()    |
+--------------------+
         |
         | composed by
         v
+--------------------------------------+
|       <<interface>> Pen              |
|--------------------------------------|
| +open(): void                        |
| +write(text: String): void           |
| +shut(): void                        |
| +changeRefill(r: Refill): void       |
| +isUncapped(): boolean               |
+--------------------------------------+
     ^            ^            ^
     |            |            |
+--------------+ +-------------+ +-------------+
| BallPointPen | | FountainPen | |  MarkerPen  |
|--------------| |-------------| |-------------|
| -currentRefill| | -inkReservoir| | -markerInk |
| -uncapped     | | -capOff      | | -lidOpen   |
|--------------| |-------------| |-------------|
| click to open| | remove cap   | | remove lid  |
| 1 ink/char   | | 2 ink/char   | | 3 ink/char  |
| swap refill  | | replenish ink| | throws error|
+--------------+ +-------------+ +-------------+
```

## Design Principles

### Polymorphism via Interfaces
Every pen type adheres to the `Pen` interface, guaranteeing a consistent API: `open()`, `write()`, `shut()`, and `changeRefill()`. The internal implementation varies per pen type.

### Comparison of Pen Types

| Aspect         | BallPointPen       | FountainPen         | MarkerPen           |
|----------------|--------------------|--------------------|---------------------|
| Mechanism      | Click to retract   | Remove/place cap   | Remove/place lid    |
| Ink consumption| 1 unit per letter  | 2 units per letter | 3 units per letter  |
| Refilling      | Swap cartridge     | Replenish reservoir| Not allowed (throws)|

### Ink Tracking via Refill
The `Refill` class manages ink color, current level, and max capacity. When ink runs out during a write operation, the pen outputs as many characters as possible and prints a warning.

### Refill Strategy Differences
- **BallPointPen**: Replaces the entire refill cartridge with a fresh one
- **FountainPen**: Tops up the existing reservoir to full capacity (akin to dipping in an ink bottle)
- **MarkerPen**: Raises `UnsupportedOperationException` since markers are disposable

## Building & Running

```bash
cd pen-design
javac -d out src/com/example/pen/*.java
java -cp out com.example.pen.App
```
