# DatabaseHelper

## Description
`DatabaseHelper` is a utility class that manages the application's local SQLite database. It handles table creation, database versioning, and provides methods for inserting new vector records and retrieving all saved records for the history view.

## Methods
### `DatabaseHelper(Context context)` (Constructor)
- **Description**: Initializes the helper with the database name and version.

### `onCreate(SQLiteDatabase db)`
- **Description**: Called when the database is created for the first time. It executes the SQL command to create the `records` table with columns for vector coordinates, operation type, result, and length.

### `onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion)`
- **Description**: Handles database schema updates. Currently drops the existing table and recreates it.

### `insertRecord(...)`
- **Description**: Inserts a new vector calculation into the database. This method is typically executed on a background thread.

### `getAllRecords()`
- **Description**: Queries the database and returns a list of all `VectorRecord` objects, ordered by ID in descending order.
