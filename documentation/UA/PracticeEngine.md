# PracticeEngine

## Опис
`PracticeEngine` — це чистий Java-рушій вікторини/тренажера для режиму практики. Він генерує невироджені цілочислові векторні завдання на 3 рівнях складності, перевіряє відповіді користувача із заданим допуском та відстежує рахунок, точність, поточну й найкращу серії. Перевірений тестами `PracticeEngineTest`.

## Enum-и та моделі
- `Difficulty`: `EASY` (`[-4, 4]`), `MEDIUM` (`[-8, 8]`), `HARD` (`[-12, 12]`).
- `Operation`: `ADDITION` (`v₁ + v₂`), `SUBTRACTION` (`v₁ − v₂`), `REVERSE_SUBTRACTION` (`v₂ − v₁`, відкривається на рівні `HARD`).
- `PracticeTask`: незмінна модель завдання з `x1, y1, x2, y2`, `operation`, `difficulty` та обчислюваними методами `getExpectedX()`, `getExpectedY()` і `getOperationExpression()`.

## Методи
- `generateTask(Difficulty)` — генерує випадкові ненульові `v₁`, `v₂` з ненульовим очікуваним результатом і умовою `v₁ ≠ ±v₂`.
- `isAnswerCorrect(PracticeTask, float userX, float userY, float tolerance)` — перевіряє евклідову відстань до очікуваної кінцевої точки.
- `recordAttempt(boolean correct)` / `setInitialBestStreak(int)` — оновлює кількість правильних відповідей, спроб, поточну серію, найкращу серію та відсоток точності.
