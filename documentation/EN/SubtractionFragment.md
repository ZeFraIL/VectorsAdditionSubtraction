# SubtractionFragment

## Description
`SubtractionFragment` visualizes the mathematical subtraction of the two vectors. It treats subtraction ($\vec{V_1} - \vec{V_2}$) as addition of the first vector and the opposite of the second vector ($\vec{V_1} + (-\vec{V_2})$). Similar to the addition fragment, it uses animation and helper lines to explain the geometric construction.

## Methods
### `onCreateView(LayoutInflater, ViewGroup, Bundle)`
- **Description**: Inflates the `fragment_subtraction.xml` layout.

### `onViewCreated(View, Bundle)`
- **Description**: Calculates the difference vector, sets the `isSubtraction` flag on the `VectorDrawingView` for correct construction line rendering, and runs the result animation.
