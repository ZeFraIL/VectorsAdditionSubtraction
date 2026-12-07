# StartFragment

## Description
`StartFragment` is the landing hub inside `MainActivity`. It presents an EdTech gradient hero card, color-coded vector concept badges (`v₁`, `v₂`, `R (+)`, `D (−)`), a primary **Start Now** button to begin the 4-step lesson, a tonal **Practice Mode** button to launch `PracticeFragment`, and a 7-second auto-start countdown pill.

## Methods
### `onCreateView(LayoutInflater, ViewGroup, Bundle)`
- **Description**: Inflates `fragment_start.xml`.

### `onViewCreated(View, Bundle)`
- **Description**: Binds **Start Now** (`action_start_to_drawing`) and **Practice Mode** (`action_start_to_practice`) buttons and starts the 7-second `CountDownTimer` that auto-navigates to `DrawingFragment`.

### `navigateTo(int)`
- **Description**: Cancels the countdown timer and safely navigates to the selected destination if the fragment is attached.

### `onDestroyView()`
- **Description**: Cancels the countdown timer to prevent leaks or navigation after view destruction.
