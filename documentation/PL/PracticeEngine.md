# PracticeEngine

## Opis
`PracticeEngine` to czysty silnik quizu/treningu napisany w Javie, napędzający tryb praktyki. Generuje niezdegenerowane całkowitoliczbowe zadania wektorowe na 3 poziomach trudności, weryfikuje odpowiedzi użytkownika z zadaną tolerancją oraz śledzi wynik, skuteczność, bieżącą serię i najlepszą serię. Zweryfikowany przez `PracticeEngineTest`.

## Enumy i modele
- `Difficulty`: `EASY` (`[-4, 4]`), `MEDIUM` (`[-8, 8]`), `HARD` (`[-12, 12]`).
- `Operation`: `ADDITION` (`v₁ + v₂`), `SUBTRACTION` (`v₁ − v₂`), `REVERSE_SUBTRACTION` (`v₂ − v₁`, odblokowane na poziomie `HARD`).
- `PracticeTask`: niemutowalny model zadania przechowujący `x1, y1, x2, y2`, `operation`, `difficulty` oraz obliczeniowe metody `getExpectedX()`, `getExpectedY()` i `getOperationExpression()`.

## Metody
- `generateTask(Difficulty)` — losuje niezerowe wektory `v₁`, `v₂` z niezerowym oczekiwanym wynikiem i warunkiem `v₁ ≠ ±v₂`.
- `isAnswerCorrect(PracticeTask, float userX, float userY, float tolerance)` — sprawdza odległość euklidesową od oczekiwanego końca wektora.
- `recordAttempt(boolean correct)` / `setInitialBestStreak(int)` — aktualizuje liczbę poprawnych rozwiązań, prób, bieżącą serię, najlepszą serię i procent skuteczności.
