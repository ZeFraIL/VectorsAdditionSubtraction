# SummaryFragment

## Opis
`SummaryFragment` reprezentuje krok 4 lekcji i wyświetla jednocześnie `v₁` (niebieski), `v₂` (czerwony), `R = v₁ + v₂` (zielony) oraz `D = v₁ − v₂` (magenta). Użytkownik może przeciągać `v₁` i `v₂` na żywo (co ponownie aktywuje przycisk **Zapisz** po modyfikacji), obserwować pasek analityki na żywo (`θ`, `v₁·v₂` i etykietę relacji), otworzyć pełny `VectorAnalyticsSheet`, **udostępnić** wykres jako PNG + sformatowany raport przez `VectorShareHelper`, zapisać oba wyniki w SQLite, rozpocząć od nowa lub otworzyć Historię.

## Metody
### `onCreateView(LayoutInflater, ViewGroup, Bundle)`
- **Opis**: ładuje `fragment_summary.xml`.

### `onViewCreated(View, Bundle)`
- **Opis**: konfiguruje `VectorDrawingView` z oboma wektorami wynikowymi, przeciąganiem na żywo i przełącznikami pomocniczymi; podpina **Udostępnij**, klikalny pasek analityki, **Zapisz do bazy** (wątek roboczy `ExecutorService`), **Powtórz ćwiczenie** i **Zobacz historię**.

### `updateLiveAnalyticsStrip()`
- **Opis**: przelicza $\theta$, iloczyn skalarny $v_1 \cdot v_2$ oraz kolorową etykietę relacji (`VectorAnalyticsSheet.applyRelationBadge`) po każdej zmianie wektorów.

### `onDestroy()`
- **Opis**: zamyka działający w tle `ExecutorService`.
