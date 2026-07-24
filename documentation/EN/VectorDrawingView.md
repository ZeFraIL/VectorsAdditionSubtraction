# VectorDrawingView

## Description
`VectorDrawingView` is a custom Android View designed for rendering vector graphics on a canvas. It handles the visualization of the coordinate system, input vectors, result vectors, and educational helper lines (projections and construction parallelogram/triangle). It supports real-time drawing feedback, smooth animations, and automatic scaling to ensure all graphics fit within the view's bounds.

## Methods
### `VectorDrawingView(Context, AttributeSet)` (Constructor)
- **Description**: Initializes the view and calls the `init()` method to set up drawing paints.

### `init()`
- **Description**: Configures various `Paint` objects used for drawing grid lines, vectors of different colors, and dashed helper lines.

### `setVectors(float x1, float y1, float x2, float y2)`
- **Description**: Sets the endpoints of the two main input vectors and triggers a redraw.

### `setTempVector(float tx, float ty)`
- **Description**: Sets the coordinates for a temporary "live" vector being drawn by the user and triggers a redraw.

### `autoScale()`
- **Description**: Calculates the optimal scale factor to ensure all active vectors and their results are visible on the screen with a safe margin.

### `setResult(float rx, float ry)`
- **Description**: Sets the coordinates for the primary result vector (e.g., the sum) and enables its display.

### `setResult2(float rx2, float ry2)`
- **Description**: Sets the coordinates for a secondary result vector (e.g., the difference) used in the summary view.

### `setIsSubtraction(boolean isSubtraction)`
- **Description**: Toggles the visualization mode between addition and subtraction, affecting how construction lines are drawn.

### `setShowProjections(boolean show)`
- **Description**: Enables or disables the drawing of dashed projection lines to the X and Y axes.

### `setShowConstruction(boolean show)`
- **Description**: Enables or disables the drawing of geometric construction lines (parallelogram or triangle rules).

### `setAnimationProgress(float progress)`
- **Description**: Sets the current progress (0.0 to 1.0) of the vector construction animation.

### `onDraw(Canvas canvas)`
- **Description**: The core rendering method. It applies translations and scales, draws the coordinate grid, the origin point, and all enabled vectors and helper lines.

### `drawProjections(Canvas, float, float, int)`
- **Description**: Utility method to draw dashed lines from a vector's tip to the axes using a specific color.

### `drawArrow(Canvas, float, float, float, float, Paint)`
- **Description**: Utility method to draw a vector as a line with an arrowhead at the destination point.
