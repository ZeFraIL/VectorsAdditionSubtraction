# Vector Master — Technical Documentation

## Overview
**Vector Master** is an educational Android application designed to help students visualize, analyze, and practice 2D vector addition and subtraction. Built in pure Java 11 with a modern **EdTech Material 3** (Light & Dark) interface, the app combines an animated onboarding flow, 6-language localization, interactive drawing and live dragging, vector analytics, History 2.0 with PNG/CSV sharing, and an interactive Practice & Quiz mode.

## Key Features
1. **Animated Splash Screen**: Displays `R.drawable.logo` on an EdTech gradient with entrance (fade, overshoot scale, subtle rotation) and pulse animations, auto-advancing after 5 seconds.
2. **Multi-Language Interface Selection**: Supports 6 UI languages — **English** (default), **Russian**, **Ukrainian**, **Polish**, **Czech**, and **Hebrew** (full RTL). Selection persists via `SharedPreferences` and `AppCompatDelegate.setApplicationLocales` with a 6-second countdown.
3. **Interactive Drawing, Manual Input & Snap to Grid**:
   * Draw `v₁` (blue) and `v₂` (red) directly on an adaptive **1–2–5 mathematical grid** with a live grid-step badge (`Grid: ...`).
   * Toggle **Snap to Grid**, clear the canvas with **Reset**, or type exact textbook coordinates via the **Coordinates** dialog (supporting both `.` and `,` decimal separators).
   * Smart two-way **Auto-Scale** zooms both out and in so small inputs like `(3, 4)` render large and legible.
4. **Live Endpoint Dragging**: Drag the highlighted tips of `v₁` or `v₂` directly on the Drawing, Addition, Subtraction, and Summary screens to watch sum `R`, difference `D`, formulas, lengths, angles, and dot products recalculate in real time.
5. **Vector Addition & Subtraction Animations**:
   * Visualizes $\vec{R} = \vec{v_1} + \vec{v_2}$ (emerald green, parallelogram rule) and $\vec{D} = \vec{v_1} - \vec{v_2} = \vec{v_1} + (-\vec{v_2})$ (magenta, dashed $-\vec{v_2}$ ghost vector) with 6-second animations and helper switches (**Projections**, **Construction**, **Snap to Grid**).
6. **Angle Visualization & Vector Analytics**:
   * Renders the angle arc $\theta$ between `v₁` and `v₂` directly on the canvas — automatically switching to a crisp **right-angle square marker (`∟`, `90°`)** when vectors are orthogonal.
   * **Vector Analytics Bottom Sheet** (`VectorAnalyticsSheet`) displays angle $\theta$ (degrees & radians), $\cos\theta$, geometric relation badge (Orthogonal, Collinear same/opposite, Acute, Obtuse), dot product $v_1 \cdot v_2$, parallelogram area $|v_1 \times v_2|$, scalar projection, polar form, and unit vectors $\hat{u}_1, \hat{u}_2$.
7. **History 2.0 & Export / Share**:
   * SQLite history with operation filter chips (**All / Addition / Subtraction**), saved count badge, per-card angle & dot product metrics, tap-to-open directly on the Summary canvas, **swipe-to-delete with Undo**, **Clear all** confirmation, **Share record**, and **UTF-8 CSV export** via `FileProvider`.
   * **Share Chart (PNG + Report)** from `SummaryFragment` renders the canvas to PNG on a background thread and shares it alongside a formatted math summary without requiring storage permissions.
8. **Interactive Practice / Quiz Mode**:
   * Accessible from `StartFragment` with 3 difficulty levels (**Easy**, **Medium**, **Hard**, including reverse subtraction `v₂ − v₁`).
   * Two-way synchronized answering: draw your answer vector directly on the grid or type `(x, y)` coordinates.
   * Includes visual **dashed construction hints**, immediate visual comparison of expected vs. user vector, live score, and persistent **Best Streak** saved in `SharedPreferences`.
9. **Top Navigation Toolbar & Global Menu**:
   * Compact `MaterialToolbar` in `MainActivity` synced with `NavController` (localized titles + Back button) and a grouped overflow menu (`menu_main.xml`) offering quick navigation to **Draw Vectors**, **Practice Mode**, and **History**, a single-choice **Interface Language** submenu (switching locale live while preserving navigation state via `FragmentContainerView`), and **Exit** with confirmation dialog (`finishAffinity()`).

## Technical Architecture
* **Language**: Java 11 (pure Java, XML Views, Material 3).
* **Activity Flow**: `SplashActivity` (5 s) → `LanguageActivity` (6 s) → `MainActivity` (hosts `NavHostFragment`).
* **Navigation Destinations**: `StartFragment`, `DrawingFragment`, `AdditionFragment`, `SubtractionFragment`, `SummaryFragment`, `HistoryFragment`, `PracticeFragment`.
* **Core Utilities**: `VectorMath`, `VectorAnalyticsSheet`, `VectorShareHelper` (async `FileProvider` PNG/CSV sharing), `PracticeEngine`, `LanguageManager`, `DatabaseHelper`.
* **Graphics**: Custom `VectorDrawingView` (`android.graphics.Canvas`) with adaptive 1–2–5 grid, live tip dragging, angle arc / right-angle marker, and practice hint/answer rendering.
* **Unit Tests**: JUnit 4 suites in `app/src/test/` — `VectorMathTest`, `VectorShareHelperTest`, `PracticeEngineTest`, `ExampleUnitTest` (10 tests total).

## Coordinate System
Uses a **Mathematical Coordinate System**:
* Origin $(0, 0)$ is centered in the canvas.
* **X-axis**: Positive right, negative left.
* **Y-axis**: Positive **UP**, negative **DOWN**.

## User Guide
1. **Splash & Language**: Wait through the 5 s intro, then confirm or change the UI language within 6 s.
2. **Start Screen**: Choose **Start Now** (interactive lesson) or **Practice Mode** (quiz trainer).
3. **Draw or Enter Vectors**: Draw `v₁` and `v₂` by touch or tap **Coordinates**; use **Snap to Grid**, **Reset**, or drag tips to fine-tune.
4. **Explore Addition, Subtraction & Summary**: Watch animations or drag tips live; toggle **Projections**, **Construction**, and **Snap to Grid**; tap **Analytics** for full polar/product breakdown or **Share** to send a PNG chart + report.
5. **History 2.0**: Filter saved calculations, tap any card to reopen it on the canvas, swipe to delete (with Undo), share individual entries, or export all to CSV.
6. **Practice Mode**: Pick **Easy / Medium / Hard**, draw or type the target vector, tap **Hint** for dashed construction guides, check your answer, and build your streak.
