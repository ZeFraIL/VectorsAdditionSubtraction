# DrawingFragment

## Description
`DrawingFragment` is Step 1 of the 4-step interactive lesson. Users draw `v₁` (blue) and `v₂` (red) directly on `VectorDrawingView` or enter exact coordinates through a Material 3 dialog. It includes a **Snap to Grid** switch, a **Reset** button, accidental origin-tap filtering, live endpoint fine-tuning once both vectors exist, and state restoration when navigating back.

## Methods
### `onCreateView(LayoutInflater, ViewGroup, Bundle)`
- **Description**: Inflates `fragment_drawing.xml`.

### `onViewCreated(View, Bundle)`
- **Description**: Wires the `swSnapToGrid` switch, touch drawing (converted via `screenToMathX/Y` and `snapCoordinate`), endpoint dragging delegation once both vectors are drawn, **Reset**, **Coordinates**, and **Next: Addition** (passing `x1`, `y1`, `x2`, `y2`, and `snapToGrid`).

### `resetDrawing()`
- **Description**: Clears both vectors, resets the canvas zoom and drawing counter, disables endpoint dragging, and restores the initial instruction state.

### `updateUiForDrawingState()`
- **Description**: Synchronizes instruction text, drag hint visibility, **Reset** enabled state, **Next** visibility, and canvas endpoint dragging with the number of drawn vectors (`0`, `1`, or `2`).

### `showManualCoordinatesDialog()`
- **Description**: Opens a `MaterialAlertDialogBuilder` with `dialog_manual_coordinates.xml`, pre-fills existing coordinates, validates numeric input (`.` or `,`) and non-zero vectors, applies the vectors, and calls `autoScale()`.
