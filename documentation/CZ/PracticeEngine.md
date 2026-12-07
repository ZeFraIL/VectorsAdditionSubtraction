# PracticeEngine

## Popis
`PracticeEngine` je čistý Java kvízový a tréninkový engine pro režim procvičování. Generuje nedegenerované celočíselné vektorové úlohy ve 3 úrovních obtížnosti, vyhodnocuje odpovědi uživatele v rámci nastavené tolerance a sleduje skóre, přesnost, aktuální sérii a nejlepší sérii. Ověřen testy `PracticeEngineTest`.

## Enumy a modely
- `Difficulty`: `EASY` (`[-4, 4]`), `MEDIUM` (`[-8, 8]`), `HARD` (`[-12, 12]`).
- `Operation`: `ADDITION` (`v₁ + v₂`), `SUBTRACTION` (`v₁ − v₂`), `REVERSE_SUBTRACTION` (`v₂ − v₁`, odemčeno v úrovni `HARD`).
- `PracticeTask`: neměnný model úlohy obsahující `x1, y1, x2, y2`, `operation`, `difficulty` a vypočítané metody `getExpectedX()`, `getExpectedY()` a `getOperationExpression()`.

## Metody
- `generateTask(Difficulty)` — generuje náhodné nenulové vektory `v₁`, `v₂` s nenulovým očekávaným výsledkem a podmínkou `v₁ ≠ ±v₂`.
- `isAnswerCorrect(PracticeTask, float userX, float userY, float tolerance)` — ověřuje euklidovskou vzdálenost k očekávanému koncovému bodu.
- `recordAttempt(boolean correct)` / `setInitialBestStreak(int)` — aktualizuje počet správných řešení, pokusů, aktuální sérii, nejlepší sérii a procento přesnosti.
