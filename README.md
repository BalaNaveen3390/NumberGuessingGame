# Number Guessing Game (Java)

A console-based Java number guessing game featuring multiple difficulty tiers, dynamic scoring, best-score tracking, and mid-game hints.

## Features

- **Three Difficulty Tiers:**
  - **Easy:** Range `1–100` (10 attempts)
  - **Medium:** Range `1–150` (7 attempts)
  - **Hard:** Range `1–200` (5 attempts)
- **Scoring System:** Deducts 50 points per attempt and awards `(remainingAttempts × 100)` bonus points upon winning, tracking your personal best across rounds.
- **Smart Mid-Game Hints:** Automatically reveals parity (even/odd) and range half (upper/lower) once half of your attempts are used.
- **Input Validation:** Handles out-of-range numbers and non-numeric inputs cleanly without crashing.

## How to Run

```bash
javac NumberGuessingGame.java
java NumberGuessingGame
```
