# DrawingFragment

## Opis
`DrawingFragment` to krok 1 z 4-etapowej interaktywnej lekcji. Użytkownicy rysują `v₁` (niebieski) i `v₂` (czerwony) bezpośrednio na `VectorDrawingView` lub wprowadzają dokładne współrzędne w oknie dialogowym Material 3. Ekran zawiera przełącznik **Przyciąganie do siatki**, przycisk **Resetuj**, filtrowanie przypadkowych kliknięć w początku układu, precyzyjną korektę przez przeciąganie końców po narysowaniu obu wektorów oraz przywracanie stanu przy powrocie.

## Metody
### `onCreateView(LayoutInflater, ViewGroup, Bundle)`
- **Opis**: ładuje układ `fragment_drawing.xml`.

### `onViewCreated(View, Bundle)`
- **Opis**: podłącza przełącznik `swSnapToGrid`, rysowanie dotykiem (przeliczane przez `screenToMathX/Y` i `snapCoordinate`), delegowanie przeciągania końców po narysowaniu obu wektorów oraz przyciski **Resetuj**, **Współrzędne** i **Dalej: Dodawanie** (przekazujący `x1`, `y1`, `x2`, `y2` oraz `snapToGrid`).

### `resetDrawing()`
- **Opis**: czyści oba wektory, resetuje powiększenie płótna i licznik rysowania, wyłącza przeciąganie końców i przywraca początkową instrukcję.

### `updateUiForDrawingState()`
- **Opis**: synchronizuje tekst instrukcji, widoczność podpowiedzi przeciągania, stan przycisku **Resetuj**, widoczność **Dalej** oraz tryb przeciągania końców z liczbą narysowanych wektorów (`0`, `1` lub `2`).

### `showManualCoordinatesDialog()`
- **Opis**: otwiera `MaterialAlertDialogBuilder` z `dialog_manual_coordinates.xml`, wstępnie wypełnia obecne współrzędne, waliduje liczby (`.` lub `,`) i niezerowe wektory, stosuje zmiany oraz wywołuje `autoScale()`.
