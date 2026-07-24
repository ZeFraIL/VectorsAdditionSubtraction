# DrawingFragment

## Description
`DrawingFragment` is where the user interactively creates two vectors. It captures touch events on the `VectorDrawingView` to determine the vectors' coordinates. The vectors are drawn from the center of the screen, following the user's finger in real-time until the touch is released.

## Methods
### `onCreateView(LayoutInflater, ViewGroup, Bundle)`
- **Description**: Inflates the `fragment_drawing.xml` layout.

### `onViewCreated(View, Bundle)`
- **Description**: Implements the touch listener for the canvas. It handles `ACTION_MOVE` for real-time drawing feedback and `ACTION_UP` to finalize the coordinates of the first and then the second vector. Once both vectors are drawn, it enables navigation to the addition screen.
