# HistoryAdapter

## Description
`HistoryAdapter` is a standard `RecyclerView.Adapter` that binds a list of `VectorRecord` objects to the UI. Each record is displayed within a `MaterialCardView` as defined in `item_vector_record.xml`.

## Methods
### `HistoryAdapter(List<VectorRecord>)` (Constructor)
- **Description**: Initializes the adapter with the data list.

### `onCreateViewHolder(...)`
- **Description**: Inflates the item layout and creates a new `ViewHolder` instance.

### `onBindViewHolder(...)`
- **Description**: Populates the item views (operation type, coordinates, result, length) with data from the specific `VectorRecord`.

### `getItemCount()`
- **Description**: Returns the total number of records in the list.

### `ViewHolder` (Static Inner Class)
- **Description**: Holds references to the views within each item card to improve performance through view recycling.
