# HistoryFragment

## Опис
`HistoryFragment` реалізує **Історію 2.0**: завантажує збережені обчислення з SQLite у фоновому потоці та надає чипи фільтрації за операцією (**Усі**, **Додавання**, **Віднімання**), живий лічильник записів, відкриття на `SummaryFragment` одним натисканням, **свайп для видалення (і кнопку видалення) зі Snackbar Undo**, **Очистити все** з діалогом підтвердження, текстове поширення окремого запису та **Експорт CSV** через `VectorShareHelper`.

## Методи
### `onCreateView(LayoutInflater, ViewGroup, Bundle)`
- **Опис**: інфлейтить `fragment_history.xml`.

### `onViewCreated(View, Bundle)`
- **Опис**: ініціалізує `HistoryAdapter`, свайп-жести `ItemTouchHelper`, групу фільтр-чипів `ChipGroup`, дії **Експорт CSV** і **Очистити все**, після чого завантажує записи.

### `loadRecords()`
- **Опис**: виконує `DatabaseHelper.getRecordsByOperation` у фоновому потоці та оновлює список, порожній стан і лічильник.

### `deleteRecordWithUndo(View, VectorRecord, int)`
- **Опис**: видаляє запис з адаптера та SQLite, показуючи `Snackbar`, кнопка **Скасувати (Undo)** якого відновлює точний запис через `DatabaseHelper.restoreRecord`.

### `confirmClearAll()`
- **Опис**: показує Material-діалог підтвердження перед видаленням усіх збережених обчислень.

### `onDestroy()`
- **Опис**: зупиняє фоновий `ExecutorService`.
