# SummaryFragment

## Description
`SummaryFragment` provides a comprehensive overview of all vectors involved: the two input vectors, their sum, and their difference. It allows the user to save the results to the local database via a background task and provides options to restart the exercise or view the calculation history.

## Methods
### `onCreateView(LayoutInflater, ViewGroup, Bundle)`
- **Description**: Inflates the `fragment_summary.xml` layout.

### `onViewCreated(View, Bundle)`
- **Description**: Sets up the final visualization and handles button clicks for saving to DB (with a "Please wait" overlay), restarting the exercise, and navigating to history.

### `onDestroy()`
- **Description**: Shuts down the background `ExecutorService` used for database operations.
