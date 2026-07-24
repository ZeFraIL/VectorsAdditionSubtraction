# MainActivity

## Description
`MainActivity` is the entry point of the application. It extends `AppCompatActivity` and serves as the primary host for the navigation framework. It initializes the `NavHostFragment` which manages the display of various fragments representing the different steps of the vector exercises.

## Methods
### `onCreate(Bundle savedInstanceState)`
- **Description**: Initializes the activity, sets up edge-to-edge display, and sets the content view to `activity_main.xml`. It also handles window insets to ensure the UI is properly padded against system bars.
