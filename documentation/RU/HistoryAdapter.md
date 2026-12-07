# HistoryAdapter

## Описание
`HistoryAdapter` связывает объекты `VectorRecord` с Material 3 карточками `item_vector_record.xml`. Каждая карточка отображает цветной значок `+` / `−`, локализованное название операции, бейдж длины, координаты исходных и результирующего векторов, вычисленные угол $\theta$ и скалярное произведение $v_1 \cdot v_2$, а также кнопки **Поделиться** и **Удалить**. Нажатие на карточку открывает векторы на `SummaryFragment`.

## Интерфейсы
### `OnRecordActionListener`
- `onOpenRecord(VectorRecord)` — открывает запись на графике `SummaryFragment`.
- `onShareRecord(VectorRecord)` — делится текстовым отчётом по записи.
- `onDeleteRecord(VectorRecord, int)` — удаляет запись с поддержкой Undo.

## Методы
### `setRecords(List<VectorRecord>)` / `getRecords()`
- **Описание**: Обновляет отображаемый список или возвращает его снимок (используется для фильтров и экспорта CSV).

### `getRecordAt(int)` / `removeAt(int)` / `insertAt(int, VectorRecord)`
- **Описание**: Поддерживают свайп-удаление и точное восстановление позиции при Undo.

### `onBindViewHolder(ViewHolder, int)`
- **Описание**: Оформляет бейджи операций, вычисляет метрики через `VectorMath` и привязывает обработчики открытия, отправки и удаления.
