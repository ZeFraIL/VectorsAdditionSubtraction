# PracticeFragment

## Opis
`PracticeFragment` (`fragment_practice.xml`) zapewnia interaktywny trener quizowy dla wektorów oparty na `PracticeEngine`. Użytkownicy wybierają poziom **Łatwy / Średni / Trudny**, odpowiadają poprzez **rysowanie na siatce** (z przyciąganiem do najbliższej liczby całkowitej) lub **wpisywanie `(x, y)`** z dwukierunkową synchronizacją w czasie rzeczywistym, korzystają z przerywanych **Wskazówek** konstrukcyjnych, sprawdzają odpowiedzi z porównaniem wizualnym i zapisują **Najlepszą serię (Best Streak)** w `SharedPreferences`.

## Metody
### `onCreateView(LayoutInflater, ViewGroup, Bundle)`
- **Opis**: ładuje `fragment_practice.xml`.

### `onViewCreated(View, Bundle)`
- **Opis**: przywraca `best_streak` z `SharedPreferences`, podpina rysowanie dotykiem na płótnie i synchronizację pól przez `TextWatcher`, podłącza grupę chipów trudności `ChipGroup`, przyciski **Wskazówka** oraz **Sprawdź odpowiedź / Następne zadanie** i uruchamia pierwsze wyzwanie.

### `startNewTask()`
- **Opis**: generuje nowe zadanie `PracticeTask`, czyści pola wejściowe/komunikaty/nakładki płótna, rysuje `v₁` i `v₂` oraz wywołuje `autoScale()`.

### `checkUserAnswer()`
- **Opis**: sprawdza narysowaną lub wpisaną odpowiedź, aktualizuje statystyki i zapisany rekord serii, wyświetla oczekiwany wektor wraz z przerywanymi liniami konstrukcyjnymi (oraz wektor użytkownika oznaczony `✗` w przypadku błędu), a główny przycisk przełącza na **Następne zadanie**.
