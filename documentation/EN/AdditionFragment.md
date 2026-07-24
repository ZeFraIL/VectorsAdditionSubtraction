# AdditionFragment

## Description
`AdditionFragment` visualizes the mathematical addition of the two vectors drawn by the user. It uses the parallelogram rule to construct the result vector. The process is shown through a smooth animation, followed by the display of the calculation formula and results.

## Methods
### `onCreateView(LayoutInflater, ViewGroup, Bundle)`
- **Description**: Inflates the `fragment_addition.xml` layout.

### `onViewCreated(View, Bundle)`
- **Description**: Retrieves the vector coordinates from the arguments, calculates the sum, and initiates the `ValueAnimator`. It also manages the visibility of helper lines (projections and construction) based on the user's toggle switches.
