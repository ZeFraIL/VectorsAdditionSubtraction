# SummaryFragment

## Popis
`SummaryFragment` je krok 4 lekce a zobrazuje společně `v₁` (modrý), `v₂` (červený), `R = v₁ + v₂` (zelený) a `D = v₁ − v₂` (purpurový). Uživatel může živě přetahovat `v₁` a `v₂` (po úpravě se znovu aktivuje tlačítko **Uložit**), sledovat živý analytický proužek (`θ`, `v₁·v₂` a štítek vztahu), otevřít plný `VectorAnalyticsSheet`, **sdílet** graf jako PNG + formátovaný přehled přes `VectorShareHelper`, uložit oba výsledky do SQLite, cvičení zopakovat nebo otevřít Historii.

## Metody
### `onCreateView(LayoutInflater, ViewGroup, Bundle)`
- **Popis**: načte `fragment_summary.xml`.

### `onViewCreated(View, Bundle)`
- **Popis**: nakonfiguruje `VectorDrawingView` s oběma výslednými vektory, živým přetahováním a pomocnými přepínači; propojí **Sdílet**, klikatelný analytický proužek, **Uložit do databáze** (`ExecutorService` na pozadí), **Zopakovat cvičení** a **Zobrazit historii**.

### `updateLiveAnalyticsStrip()`
- **Popis**: přepočítá $\theta$, skalární součin $v_1 \cdot v_2$ a barevný štítek vztahu (`VectorAnalyticsSheet.applyRelationBadge`) při každé změně vektorů.

### `onDestroy()`
- **Popis**: ukončí `ExecutorService` běžící na pozadí.
