# HistoryFragment

## Description
`HistoryFragment` implements **History 2.0**: it loads saved calculations from SQLite on a background thread and provides operation filter chips (**All**, **Addition**, **Subtraction**), a live record counter, tap-to-open on `SummaryFragment`, **swipe-to-delete (and button delete) with Snackbar Undo**, **Clear all** with confirmation dialog, individual record text sharing, and **Export CSV** via `VectorShareHelper`.

## Methods
### `onCreateView(LayoutInflater, ViewGroup, Bundle)`
- **Description**: Inflates `fragment_history.xml`.

### `onViewCreated(View, Bundle)`
- **Description**: Initializes `HistoryAdapter`, `ItemTouchHelper` swipe gestures, filter `ChipGroup`, **Export CSV**, and **Clear all** actions, then loads records.

### `loadRecords()`
- **Description**: Queries `DatabaseHelper.getRecordsByOperation` on a background thread and updates the list and empty/count UI.

### `deleteRecordWithUndo(View, VectorRecord, int)`
- **Description**: Removes the record from the adapter and SQLite, displaying a `Snackbar` whose **Undo** action restores the exact record via `DatabaseHelper.restoreRecord`.

### `confirmClearAll()`
- **Description**: Shows a Material confirmation dialog before clearing all saved calculations.

### `onDestroy()`
- **Description**: Shuts down the background `ExecutorService`.
