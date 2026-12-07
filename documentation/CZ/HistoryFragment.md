# HistoryFragment

## Popis
`HistoryFragment` implementuje **Historii 2.0**: načítá uložené výpočty ze SQLite na vlákně na pozadí a poskytuje filtrovací čipy podle operace (**Vše**, **Sčítání**, **Odčítání**), živé počítadlo záznamů, otevření v `SummaryFragment` klepnutím, **přejetí pro smazání (a tlačítko smazat) se Snackbar Zpět (Undo)**, **Vymazat vše** s potvrzovacím dialogem, textové sdílení jednotlivého záznamu a **Export CSV** přes `VectorShareHelper`.

## Metody
### `onCreateView(LayoutInflater, ViewGroup, Bundle)`
- **Popis**: načte `fragment_history.xml`.

### `onViewCreated(View, Bundle)`
- **Popis**: inicializuje `HistoryAdapter`, gesta přejetí `ItemTouchHelper`, skupinu filtrovacích čipů `ChipGroup`, akce **Export CSV** a **Vymazat vše**, a poté načte záznamy.

### `loadRecords()`
- **Popis**: spustí `DatabaseHelper.getRecordsByOperation` na vlákně na pozadí a aktualizuje seznam, prázdný stav i počítadlo.

### `deleteRecordWithUndo(View, VectorRecord, int)`
- **Popis**: odstraní záznam z adaptéru i SQLite a zobrazí `Snackbar`, jehož akce **Zpět (Undo)** obnoví přesný záznam přes `DatabaseHelper.restoreRecord`.

### `confirmClearAll()`
- **Popis**: zobrazí Material potvrzovací dialog před smazáním všech uložených výpočtů.

### `onDestroy()`
- **Popis**: ukončí `ExecutorService` na pozadí.
