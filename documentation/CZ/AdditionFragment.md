# AdditionFragment

## Popis
`AdditionFragment` je krok 2 lekce a vizualizuje sčítání vektorů $\vec{R} = \vec{v_1} + \vec{v_2}$. Přehrává 6sekundovou animaci, podporuje **živé přetahování konců** `v₁` a `v₂` (při přetažení předčasně ukončí úvodní animaci), zobrazuje v reálném čase souřadnice, velikost, polární úhel a úhel $\theta$ a nabízí přepínače **Průměty**, **Konstrukce**, **Přichycení k mřížce** i tlačítko **Analytika** otevírající `VectorAnalyticsSheet`.

## Metody
### `onCreateView(LayoutInflater, ViewGroup, Bundle)`
- **Popis**: načte `fragment_addition.xml`.

### `onViewCreated(View, Bundle)`
- **Popis**: načte `x1`, `y1`, `x2`, `y2` a `snapToGrid`, nastaví `VectorDrawingView` se živým přetahováním a `OnVectorsChangedListener`, spustí 6sekundový `ValueAnimator` a předá aktualizované souřadnice i `snapToGrid` do `SubtractionFragment`.

### `updateAdditionResult()`
- **Popis**: spočítá `R = (x1 + x2, y1 + y2)`, velikost, polární úhel (stupně/radiány) a úhel $\theta$ pomocí `VectorMath` a v reálném čase aktualizuje plátno a kartu výsledku.

### `revealResult(boolean)`
- **Popis**: zobrazí kartu vzorce a tlačítko **Další** (animovaně při běžném dokončení, nebo okamžitě při předčasném přetažení).

### `onDestroyView()`
- **Popis**: zruší aktivní `ValueAnimator`, aby předešel únikům životního cyklu.
