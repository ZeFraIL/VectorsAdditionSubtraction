# HistoryFragment

## Opis
`HistoryFragment` realizuje **Historię 2.0**: wczytuje zapisane obliczenia z SQLite w wątku roboczym oraz oferuje chipy filtrowania operacji (**Wszystkie**, **Dodawanie**, **Odejmowanie**), bieżący licznik wpisów, otwieranie w `SummaryFragment` jednym stuknięciem, **przesuwanie w celu usunięcia (i przycisk usuwania) ze Snackbar Cofnij (Undo)**, **Wyczyść wszystko** z oknem potwierdzenia, tekstowe udostępnianie pojedynczego wpisu oraz **Eksport CSV** przez `VectorShareHelper`.

## Metody
### `onCreateView(LayoutInflater, ViewGroup, Bundle)`
- **Opis**: ładuje `fragment_history.xml`.

### `onViewCreated(View, Bundle)`
- **Opis**: inicjalizuje `HistoryAdapter`, gesty przesuwania `ItemTouchHelper`, grupę chipów filtrowania `ChipGroup`, akcje **Eksport CSV** oraz **Wyczyść wszystko**, a następnie ładuje rekordy.

### `loadRecords()`
- **Opis**: wywołuje `DatabaseHelper.getRecordsByOperation` w wątku w tle i aktualizuje listę, stan pusty oraz licznik.

### `deleteRecordWithUndo(View, VectorRecord, int)`
- **Opis**: usuwa wpis z adaptera i SQLite, wyświetlając `Snackbar`, którego akcja **Cofnij (Undo)** przywraca dokładny rekord przez `DatabaseHelper.restoreRecord`.

### `confirmClearAll()`
- **Opis**: wyświetla okno potwierdzenia Material przed wyczyszczeniem wszystkich zapisanych obliczeń.

### `onDestroy()`
- **Opis**: zamyka wątek roboczy `ExecutorService`.
