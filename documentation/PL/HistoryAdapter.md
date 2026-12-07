# HistoryAdapter

## Opis
`HistoryAdapter` wiąże obiekty `VectorRecord` z kartami Material 3 z `item_vector_record.xml`. Każda karta prezentuje kolorową etykietę `+` / `−`, zlokalizowaną nazwę operacji, kapsułkę długości, współrzędne wejściowe i wynikowe, obliczony kąt $\theta$ i iloczyn skalarny $v_1 \cdot v_2$ oraz szybkie przyciski **Udostępnij** i **Usuń**, natomiast stuknięcie karty otwiera wektory na płótnie podsumowania.

## Interfejsy
### `OnRecordActionListener`
- `onOpenRecord(VectorRecord)` — otwiera wpis w `SummaryFragment`.
- `onShareRecord(VectorRecord)` — udostępnia sformatowany raport matematyczny dla wpisu.
- `onDeleteRecord(VectorRecord, int)` — usuwa wpis z obsługą Cofnij (Undo).

## Metody
### `setRecords(List<VectorRecord>)` / `getRecords()`
- **Opis**: podmienia lub zwraca kopię aktualnie wyświetlanej listy (używane do filtrowania i eksportu CSV).

### `getRecordAt(int)` / `removeAt(int)` / `insertAt(int, VectorRecord)`
- **Opis**: obsługują usuwanie gestem przesunięcia oraz przywracanie Undo dokładnie na pierwotną pozycję.

### `onBindViewHolder(ViewHolder, int)`
- **Opis**: stylizuje etykiety operacji, formatuje współrzędne i metryki za pomocą `VectorMath` oraz podpina nasłuchiwacze otwierania, udostępniania i usuwania.
