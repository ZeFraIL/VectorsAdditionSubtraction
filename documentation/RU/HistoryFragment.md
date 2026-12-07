# HistoryFragment

## Описание
`HistoryFragment` реализует **Историю 2.0**: загружает сохранённые вычисления из SQLite в фоновом потоке и предоставляет чипы фильтрации (**Все**, **Сложение**, **Вычитание**), счётчик записей, открытие любой записи на графике `SummaryFragment`, **свайп-удаление (и удаление кнопкой) с Отменой (Undo) в Snackbar**, диалог подтверждения **Очистить всё**, отправку отдельной записи и **Экспорт CSV** через `VectorShareHelper`.

## Методы
### `onCreateView(LayoutInflater, ViewGroup, Bundle)`
- **Описание**: Загружает `fragment_history.xml`.

### `onViewCreated(View, Bundle)`
- **Описание**: Инициализирует `HistoryAdapter`, жесты свайпа `ItemTouchHelper`, `ChipGroup` фильтров, кнопки **Экспорт CSV** и **Очистить всё**, затем загружает записи.

### `loadRecords()`
- **Описание**: Запрашивает `DatabaseHelper.getRecordsByOperation` в фоновом потоке и обновляет список, счётчик и состояние пустого экрана.

### `deleteRecordWithUndo(View, VectorRecord, int)`
- **Описание**: Удаляет запись из адаптера и SQLite и показывает `Snackbar` с кнопкой **Отменить**, восстанавливающей запись через `DatabaseHelper.restoreRecord`.

### `confirmClearAll()`
- **Описание**: Открывает диалог подтверждения перед полной очисткой истории.

### `onDestroy()`
- **Описание**: Завершает фоновый `ExecutorService`.
