# AdditionFragment

## Description
`AdditionFragment` represents Step 2 of the 4-step lesson and visualizes vector addition $\vec{R} = \vec{v_1} + \vec{v_2}$. It plays a 6-second animation, supports **live endpoint dragging** of `v₁` and `v₂` (cancelling the intro animation early if dragged), displays live coordinates, magnitude, polar angle, and angle $\theta$, and includes **Projections**, **Construction**, **Snap to Grid** switches plus an **Analytics** button opening `VectorAnalyticsSheet`.

## Methods
### `onCreateView(LayoutInflater, ViewGroup, Bundle)`
- **Description**: Inflates `fragment_addition.xml`.

### `onViewCreated(View, Bundle)`
- **Description**: Reads `x1`, `y1`, `x2`, `y2`, and `snapToGrid`, configures `VectorDrawingView` with live endpoint dragging and `OnVectorsChangedListener`, starts the 6-second `ValueAnimator`, and forwards updated coordinates and `snapToGrid` to `SubtractionFragment`.

### `updateAdditionResult()`
- **Description**: Computes `R = (x1 + x2, y1 + y2)`, magnitude, polar angle (deg/rad), and angle $\theta$ via `VectorMath`, updating the canvas and result card in real time.

### `revealResult(boolean)`
- **Description**: Reveals the formula card and **Next** button (animated on normal completion, immediate on early drag).

### `onDestroyView()`
- **Description**: Cancels any active `ValueAnimator` to prevent lifecycle leaks.
