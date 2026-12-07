# HistoryAdapter

## Опис
`HistoryAdapter` прив'язує елементи `VectorRecord` до карток Material 3 `item_vector_record.xml`. Кожна картка показує кольоровий бейдж `+` / `−`, локалізовану назву операції, пілюлю довжини, координати вхідних векторів і результату, обчислений кут $\theta$ та скалярний добуток $v_1 \cdot v_2$, а також швидкі кнопки **Поділитися** й **Видалити**, тоді як натискання на картку відкриває вектори на екрані підсумку.

## Інтерфейси
### `OnRecordActionListener`
- `onOpenRecord(VectorRecord)` — відкриває запис у `SummaryFragment`.
- `onShareRecord(VectorRecord)` — ділиться форматованим математичним звітом для запису.
- `onDeleteRecord(VectorRecord, int)` — видаляє запис із підтримкою Undo.

## Методи
### `setRecords(List<VectorRecord>)` / `getRecords()`
- **Опис**: замінює або повертає копію поточного списку (використовується для фільтрації та експорту CSV).

### `getRecordAt(int)` / `removeAt(int)` / `insertAt(int, VectorRecord)`
- **Опис**: забезпечують свайп-видалення та відновлення Undo на точну позицію.

### `onBindViewHolder(ViewHolder, int)`
- **Опис**: стилізує бейджі операції, форматує координати й метрики через `VectorMath` і підключає слухачі відкриття, поширення та видалення.
