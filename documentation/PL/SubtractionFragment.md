# SubtractionFragment

## Opis
`SubtractionFragment` reprezentuje krok 3 lekcji i wizualizuje odejmowanie wektorów $\vec{D} = \vec{v_1} - \vec{v_2}$ jako $\vec{v_1} + (-\vec{v_2})$. Podobnie jak `AdditionFragment`, obsługuje przeciąganie końców na żywo, natychmiastowe przeliczanie współrzędnych różnicy, długości, kąta biegunowego i $\theta$, przełączniki pomocnicze (**Rzuty**, **Konstrukcja**, **Przyciąganie do siatki**) oraz bezpośredni dostęp do `VectorAnalyticsSheet`.

## Metody
### `onCreateView(LayoutInflater, ViewGroup, Bundle)`
- **Opis**: ładuje `fragment_subtraction.xml`.

### `onViewCreated(View, Bundle)`
- **Opis**: odczytuje `x1`, `y1`, `x2`, `y2` i `snapToGrid`, konfiguruje `VectorDrawingView` w trybie odejmowania z przeciąganiem na żywo, uruchamia 6-sekundową animację i przekazuje zaktualizowane wartości do `SummaryFragment`.

### `updateSubtractionResult()`
- **Opis**: oblicza `D = (x1 - x2, y1 - y2)`, długość, kąt biegunowy oraz $\theta$ poprzez `VectorMath`, aktualizując płótno i UI w czasie rzeczywistym.

### `revealResult(boolean)`
- **Opis**: wyświetla kartę wzoru oraz przycisk **Dalej: Podsumowanie**.

### `onDestroyView()`
- **Opis**: anuluje każdy działający `ValueAnimator`.
