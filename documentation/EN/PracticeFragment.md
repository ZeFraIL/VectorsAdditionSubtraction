# PracticeFragment

## Description
`PracticeFragment` (`fragment_practice.xml`) provides an interactive vector quiz trainer powered by `PracticeEngine`. Users choose **Easy / Medium / Hard**, answer by **drawing on the grid** (snapped to nearest integer) or **typing `(x, y)`** with real-time two-way synchronization, request dashed construction **Hints**, check answers with visual side-by-side comparison, and persist their **Best Streak** in `SharedPreferences`.

## Methods
### `onCreateView(LayoutInflater, ViewGroup, Bundle)`
- **Description**: Inflates `fragment_practice.xml`.

### `onViewCreated(View, Bundle)`
- **Description**: Restores `best_streak` from `SharedPreferences`, binds canvas touch drawing and `TextWatcher` input synchronization, wires difficulty `ChipGroup`, **Hint**, and **Check Answer / Next Task** buttons, and starts the first challenge.

### `startNewTask()`
- **Description**: Generates a new `PracticeTask`, resets inputs/feedback/canvas overlays, renders `v₁` and `v₂`, and auto-scales the plane.

### `checkUserAnswer()`
- **Description**: Validates the drawn or typed answer, updates stats and persistent best streak, displays the expected vector alongside dashed construction lines (and the user's vector marked `✗` if incorrect), and switches the primary button to **Next Task**.
