# HistoryFragment

## Description
`HistoryFragment` displays a list of all previously saved vector calculations. It retrieves data from the SQLite database in a background thread and presents it using a `RecyclerView`.

## Methods
### `onCreateView(LayoutInflater, ViewGroup, Bundle)`
- **Description**: Inflates the `fragment_history.xml` layout.

### `onViewCreated(View, Bundle)`
- **Description**: Initializes the background fetch of database records. Once loaded, it hides the loading spinner and either shows a "No records" message or updates the `RecyclerView` with the `HistoryAdapter`.

### `onDestroy()`
- **Description**: Shuts down the background executor.
