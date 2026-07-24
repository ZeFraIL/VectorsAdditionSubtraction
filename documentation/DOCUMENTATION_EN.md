# Vector Master - Technical Documentation

## Overview
**Vector Master** is an educational Android application designed to help students visualize and understand vector addition and subtraction. The app uses interactive drawing, real-time animations, and geometric construction rules to make abstract mathematical concepts tangible.

## Key Features
1.  **Interactive Vector Drawing**: Users can draw two vectors from a central origin using touch gestures. The vector "stretches" in real-time as the user drags their finger.
2.  **Vector Addition (Parallelogram Rule)**: Visualizes the sum of two vectors $\vec{R} = \vec{V_1} + \vec{V_2}$ through a 6-second animation.
3.  **Vector Subtraction (Triangle & Inverse Rule)**: Visualizes the difference $\vec{D} = \vec{V_1} - \vec{V_2}$ by treating it as $\vec{V_1} + (-\vec{V_2})$.
4.  **Helper Lines**:
    *   **Projections**: Dashed lines showing the $X$ and $Y$ components of each vector.
    *   **Construction**: Geometric lines showing the parallelogram or triangle used for the calculation.
5.  **Auto-Scaling Canvas**: The app automatically adjusts the zoom level to ensure all vectors fit perfectly within the screen.
6.  **Persistent History**: Calculations can be saved to a local SQLite database and viewed later as cards.

## Technical Architecture
*   **Language**: Java 11 (Pure Java implementation for educational purposes).
*   **UI Framework**: Android Fragments with **Navigation Component**.
*   **Design System**: **Material 3** for a modern look and feel.
*   **Graphics**: Custom `VectorDrawingView` class using `android.graphics.Canvas` for high-performance geometric rendering.
*   **Database**: Traditional **SQLite** (using `SQLiteOpenHelper`) to demonstrate low-level database operations.
*   **Concurrency**: Background tasks handled via `ExecutorService` to keep the UI responsive during database operations.

## Coordinate System
The application uses a **Mathematical Coordinate System**:
*   The origin $(0, 0)$ is at the center of the screen.
*   **X-axis**: Positive to the right, negative to the left.
*   **Y-axis**: Positive is **UP**, negative is **DOWN** (Inverted from standard Android coordinates for mathematical accuracy).

## User Guide
1.  **Start Screen**: Wait 7 seconds or click "Start Now".
2.  **Drawing**: Tap and drag to draw the first vector (Blue), then repeat for the second (Red).
3.  **Analysis**:
    *   Proceed through Addition and Subtraction screens.
    *   Use the **Projections** toggle to see $X/Y$ components.
    *   Use the **Construction** toggle to see geometric building rules.
4.  **Summary**: View all vectors together. Save to the database or restart the exercise.
5.  **History**: Browse previous calculations.

## Developer Notes
The app is designed to be extensible. Future updates could include:
*   Scalar product calculation.
*   Support for 3D vectors.
*   Exporting results as PDF or Image.
