# DrawingFragment

## Popis
`DrawingFragment` představuje krok 1 ze 4krokové interaktivní lekce. Uživatelé kreslí `v₁` (modrý) a `v₂` (červený) přímo na `VectorDrawingView` nebo zadávají přesné souřadnice v Material 3 dialogu. Obsahuje přepínač **Přichycení k mřížce**, tlačítko **Resetovat**, filtrování náhodných klepnutí v počátku, jemné doladění přetahováním konců po nakreslení obou vektorů a obnovu stavu při návratu zpět.

## Metody
### `onCreateView(LayoutInflater, ViewGroup, Bundle)`
- **Popis**: načte `fragment_drawing.xml`.

### `onViewCreated(View, Bundle)`
- **Popis**: propojí přepínač `swSnapToGrid`, kreslení dotykem (přepočet přes `screenToMathX/Y` a `snapCoordinate`), delegování přetahování konců po nakreslení obou vektorů a tlačítka **Resetovat**, **Souřadnice** a **Další: Sčítání** (předává `x1`, `y1`, `x2`, `y2` a `snapToGrid`).

### `resetDrawing()`
- **Popis**: smaže oba vektory, resetuje přiblížení plátna a počítadlo kreslení, vypne přetahování konců a obnoví úvodní instrukce.

### `updateUiForDrawingState()`
- **Popis**: synchronizuje text instrukce, viditelnost nápovědy přetahování, stav tlačítka **Resetovat**, viditelnost **Další** a režim přetahování konců podle počtu nakreslených vektorů (`0`, `1` nebo `2`).

### `showManualCoordinatesDialog()`
- **Popis**: otevře `MaterialAlertDialogBuilder` s `dialog_manual_coordinates.xml`, předvyplní aktuální souřadnice, ověří číselný vstup (`.` nebo `,`) a nenulové vektory, použije vektory a zavolá `autoScale()`.
