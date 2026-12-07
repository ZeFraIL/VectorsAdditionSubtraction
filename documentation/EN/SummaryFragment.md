# SummaryFragment

## Description
`SummaryFragment` represents Step 4 of the lesson and displays `v₁` (blue), `v₂` (red), `R = v₁ + v₂` (green), and `D = v₁ − v₂` (magenta) together. Users can drag `v₁` and `v₂` live (re-enabling **Save** when modified), view a live analytics strip (`θ`, `v₁·v₂`, and relation badge), open the full `VectorAnalyticsSheet`, **Share** the chart as a PNG + formatted report via `VectorShareHelper`, save both results to SQLite, restart, or open History.

## Methods
### `onCreateView(LayoutInflater, ViewGroup, Bundle)`
- **Description**: Inflates `fragment_summary.xml`.

### `onViewCreated(View, Bundle)`
- **Description**: Configures `VectorDrawingView` with both result vectors, live dragging, and helper switches; wires **Share**, the tappable live analytics strip, **Save to Database** (background `ExecutorService`), **Restart Exercise**, and **View History**.

### `updateLiveAnalyticsStrip()`
- **Description**: Recalculates $\theta$, dot product $v_1 \cdot v_2$, and the colored relation badge (`VectorAnalyticsSheet.applyRelationBadge`) whenever vectors change.

### `onDestroy()`
- **Description**: Shuts down the background `ExecutorService`.
