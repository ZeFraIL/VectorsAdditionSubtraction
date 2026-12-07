# PracticeEngine

## Description
`PracticeEngine` is the pure Java game/quiz engine powering Practice Mode. It generates non-degenerate integer vector tasks across 3 difficulty tiers, validates user answers within a configurable tolerance, and tracks score, accuracy, current streak, and best streak. Verified by `PracticeEngineTest`.

## Enums & Models
- `Difficulty`: `EASY` (`[-4, 4]`), `MEDIUM` (`[-8, 8]`), `HARD` (`[-12, 12]`).
- `Operation`: `ADDITION` (`v₁ + v₂`), `SUBTRACTION` (`v₁ − v₂`), `REVERSE_SUBTRACTION` (`v₂ − v₁`, unlocked in `HARD`).
- `PracticeTask`: Immutable task holding `x1, y1, x2, y2`, `operation`, `difficulty`, and computed `getExpectedX()`, `getExpectedY()`, and `getOperationExpression()`.

## Methods
- `generateTask(Difficulty)` — generates random non-zero `v₁`, `v₂` with non-zero expected result and `v₁ ≠ ±v₂`.
- `isAnswerCorrect(PracticeTask, float userX, float userY, float tolerance)` — checks Euclidean distance to the expected endpoint.
- `recordAttempt(boolean correct)` / `setInitialBestStreak(int)` — updates solved count, attempts, current streak, best streak, and accuracy percentage.
