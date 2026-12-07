# VectorRecord

## Opis
`VectorRecord` to klasa modelu (DTO) reprezentująca pojedyncze zapisane obliczenie wektorowe. Przechowuje współrzędne dwóch wektorów wejściowych, typ wykonanej operacji (dodawanie lub odejmowanie), współrzędne wektora wynikowego oraz jego długość.

## Metody
### `VectorRecord(...)` (Konstruktor)
- **Opis**: Tworzy nową instancję `VectorRecord` ze wszystkimi polami pobranymi z bazy danych.

### `getId()`
- **Opis**: Zwraca unikalny identyfikator rekordu w bazie danych.

### `getX1()`, `getY1()`
- **Opis**: Zwracają składowe X i Y pierwszego wektora.

### `getX2()`, `getY2()`
- **Opis**: Zwracają składowe X i Y drugiego wektora.

### `getOperation()`
- **Opis**: Zwraca napis określający operację (`"Addition"` lub `"Subtraction"`).

### `getResultX()`, `getResultY()`
- **Opis**: Zwracają składowe X i Y wektora wynikowego.

### `getLength()`
- **Opis**: Zwraca obliczoną długość wektora wynikowego.
