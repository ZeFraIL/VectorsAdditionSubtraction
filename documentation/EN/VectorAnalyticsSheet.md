# VectorAnalyticsSheet

## Description
`VectorAnalyticsSheet` displays a Material 3 `BottomSheetDialog` (`sheet_vector_analytics.xml`) containing a complete mathematical breakdown of `v₁`, `v₂`, `R = v₁ + v₂`, and `D = v₁ − v₂`: angle $\theta$ in degrees and radians, $\cos\theta$, a color-coded geometric relation badge, dot product, parallelogram area, scalar projection, polar coordinates, and unit vectors.

## Methods
### `show(Context, float x1, float y1, float x2, float y2)`
- **Description**: Inflates `sheet_vector_analytics.xml`, computes all metrics via `VectorMath`, formats polar and unit vector rows, and presents the bottom sheet.

### `applyRelationBadge(Context, TextView, VectorMath.Relation)`
- **Description**: Reusable helper that sets the localized label and harmonized Material 3 tint/text colors for a relation pill badge (used in both the bottom sheet and `SummaryFragment`).
