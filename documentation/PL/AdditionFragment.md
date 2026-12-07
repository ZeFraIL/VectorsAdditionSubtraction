# AdditionFragment

## Opis
`AdditionFragment` reprezentuje krok 2 lekcji i wizualizuje dodawanie wektorów $\vec{R} = \vec{v_1} + \vec{v_2}$. Odtwarza 6-sekundową animację, obsługuje **przeciąganie końców na żywo** dla `v₁` i `v₂` (przerywając wcześniej animację wstępną przy przeciągnięciu), wyświetla na bieżąco współrzędne, długość, kąt biegunowy i kąt $\theta$, a także udostępnia przełączniki **Rzuty**, **Konstrukcja**, **Przyciąganie do siatki** oraz przycisk **Analityka** otwierający `VectorAnalyticsSheet`.

## Metody
### `onCreateView(LayoutInflater, ViewGroup, Bundle)`
- **Opis**: ładuje `fragment_addition.xml`.

### `onViewCreated(View, Bundle)`
- **Opis**: odczytuje `x1`, `y1`, `x2`, `y2` i `snapToGrid`, konfiguruje `VectorDrawingView` z przeciąganiem na żywo i `OnVectorsChangedListener`, uruchamia 6-sekundowy `ValueAnimator` oraz przekazuje zaktualizowane współrzędne i `snapToGrid` do `SubtractionFragment`.

### `updateAdditionResult()`
- **Opis**: oblicza `R = (x1 + x2, y1 + y2)`, długość, kąt biegunowy (stopnie/radiany) i kąt $\theta$ przez `VectorMath`, aktualizując płótno i kartę wyniku w czasie rzeczywistym.

### `revealResult(boolean)`
- **Opis**: pokazuje kartę wzoru i przycisk **Dalej** (z animacją przy zwykłym zakończeniu lub natychmiast przy wcześniejszym przeciągnięciu).

### `onDestroyView()`
- **Opis**: anuluje aktywny `ValueAnimator`, zapobiegając wyciekom cyklu życia.
