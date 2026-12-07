# SubtractionFragment

## Description
`SubtractionFragment` represents Step 3 of the 4-step lesson and visualizes vector subtraction $\vec{D} = \vec{v_1} - \vec{v_2}$ as $\vec{v_1} + (-\vec{v_2})$. Like `AdditionFragment`, it supports live endpoint dragging, real-time recalculation of difference coordinates, length, polar angle, and $\theta$, helper switches (**Projections**, **Construction**, **Snap to Grid**), and direct access to `VectorAnalyticsSheet`.

## Methods
### `onCreateView(LayoutInflater, ViewGroup, Bundle)`
- **Description**: Inflates `fragment_subtraction.xml`.

### `onViewCreated(View, Bundle)`
- **Description**: Reads `x1`, `y1`, `x2`, `y2`, and `snapToGrid`, configures `VectorDrawingView` in subtraction mode with live dragging, starts the 6-second animation, and forwards updated values to `SummaryFragment`.

### `updateSubtractionResult()`
- **Description**: Computes `D = (x1 - x2, y1 - y2)`, magnitude, polar angle, and $\theta$ via `VectorMath`, updating the canvas and UI live.

### `revealResult(boolean)`
- **Description**: Displays the formula card and **Next: Summary** button.

### `onDestroyView()`
- **Description**: Cancels any running `ValueAnimator`.
