# SubtractionFragment

## Popis
`SubtractionFragment` je krok 3 lekce a vizualizuje odčítání vektorů $\vec{D} = \vec{v_1} - \vec{v_2}$ jako $\vec{v_1} + (-\vec{v_2})$. Stejně jako `AdditionFragment` podporuje živé přetahování konců, okamžitý přepočet souřadnic rozdílu, délky, polárního úhlu a $\theta$, pomocné přepínače (**Průměty**, **Konstrukce**, **Přichycení k mřížce**) a přímý přístup k `VectorAnalyticsSheet`.

## Metody
### `onCreateView(LayoutInflater, ViewGroup, Bundle)`
- **Popis**: načte `fragment_subtraction.xml`.

### `onViewCreated(View, Bundle)`
- **Popis**: načte `x1`, `y1`, `x2`, `y2` a `snapToGrid`, nastaví `VectorDrawingView` do režimu odčítání se živým přetahováním, spustí 6sekundovou animaci a předá aktualizované hodnoty do `SummaryFragment`.

### `updateSubtractionResult()`
- **Popis**: vypočítá `D = (x1 - x2, y1 - y2)`, délku, polární úhel a $\theta$ přes `VectorMath` a živě aktualizuje plátno i UI.

### `revealResult(boolean)`
- **Popis**: zobrazí kartu vzorce a tlačítko **Další: Souhrn**.

### `onDestroyView()`
- **Popis**: zruší případně běžící `ValueAnimator`.
