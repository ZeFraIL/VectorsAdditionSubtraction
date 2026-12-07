# PracticeEngine

## Описание
`PracticeEngine` — чистый Java-движок для режима тренажёра. Генерирует невырожденные целочисленные задачи на 3 уровнях сложности, проверяет ответы пользователя с заданным допуском и ведёт подсчёт счёта, точности, текущей и лучшей серии. Покрыт тестами `PracticeEngineTest`.

## Перечисления и модели
- `Difficulty`: `EASY` (`[-4, 4]`), `MEDIUM` (`[-8, 8]`), `HARD` (`[-12, 12]`).
- `Operation`: `ADDITION` (`v₁ + v₂`), `SUBTRACTION` (`v₁ − v₂`), `REVERSE_SUBTRACTION` (`v₂ − v₁`, на уровне `HARD`).
- `PracticeTask`: Неизменяемая задача с координатами `x1, y1, x2, y2`, операцией, сложностью и методами `getExpectedX()`, `getExpectedY()`, `getOperationExpression()`.

## Методы
- `generateTask(Difficulty)` — генерирует ненулевые `v₁`, `v₂` с ненулевым ответом и `v₁ ≠ ±v₂`.
- `isAnswerCorrect(PracticeTask, float userX, float userY, float tolerance)` — проверяет евклидово расстояние до эталонного конца вектора.
- `recordAttempt(boolean correct)` / `setInitialBestStreak(int)` — обновляет статистику, текущую и лучшую серии, а также процент точности.
