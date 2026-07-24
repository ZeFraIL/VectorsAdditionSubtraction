# StartFragment

## Description
`StartFragment` is the first screen of the application. It serves as a splash screen that displays the application title and a countdown timer. After 7 seconds, it automatically navigates the user to the drawing screen. It also provides a "Start Now" button for immediate navigation.

## Methods
### `onCreateView(LayoutInflater, ViewGroup, Bundle)`
- **Description**: Inflates the `fragment_start.xml` layout and returns the root view.

### `onViewCreated(View, Bundle)`
- **Description**: Sets up the UI components, including the "Start Now" button click listener and the `CountDownTimer` for automatic navigation.

### `navigateToDrawing()`
- **Description**: Cancels the timer and uses the `NavController` to transition to the `DrawingFragment`.

### `onDestroyView()`
- **Description**: Ensures the timer is cancelled when the view is destroyed to prevent memory leaks or navigation attempts from a detached fragment.
