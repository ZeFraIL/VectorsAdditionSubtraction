# HistoryAdapter

## Description
`HistoryAdapter` binds `VectorRecord` items to `item_vector_record.xml` Material 3 cards. Each card shows a color-coded `+` / `−` badge, localized operation title, length pill, input/result coordinates, computed angle $\theta$ and dot product $v_1 \cdot v_2$, and quick **Share** and **Delete** icon buttons, while tapping the card opens the vectors on the Summary canvas.

## Interfaces
### `OnRecordActionListener`
- `onOpenRecord(VectorRecord)` — opens the record on `SummaryFragment`.
- `onShareRecord(VectorRecord)` — shares a formatted math report for the record.
- `onDeleteRecord(VectorRecord, int)` — deletes the record with Undo support.

## Methods
### `setRecords(List<VectorRecord>)` / `getRecords()`
- **Description**: Replaces or returns a snapshot of the currently displayed list (used for filtering and CSV export).

### `getRecordAt(int)` / `removeAt(int)` / `insertAt(int, VectorRecord)`
- **Description**: Supports swipe-to-delete and exact-position Undo restoration.

### `onBindViewHolder(ViewHolder, int)`
- **Description**: Styles operation badges, formats coordinates/metrics via `VectorMath`, and wires open/share/delete listeners.
