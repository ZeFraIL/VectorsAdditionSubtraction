# StartFragment

## Opis
`StartFragment` to główny ekran powitalny wewnątrz `MainActivity`. Prezentuje gradientową kartę EdTech, kolorowe etykiety pojęć wektorowych (`v₁`, `v₂`, `R (+)`, `D (−)`), główny przycisk **Rozpocznij** uruchamiający 4-etapową lekcję, tonalny przycisk **Tryb treningu** otwierający `PracticeFragment` oraz etykietę 7-sekundowego odliczania do automatycznego startu.

## Metody
### `onCreateView(LayoutInflater, ViewGroup, Bundle)`
- **Opis**: ładuje układ `fragment_start.xml`.

### `onViewCreated(View, Bundle)`
- **Opis**: podpina przyciski **Rozpocznij** (`action_start_to_drawing`) i **Tryb treningu** (`action_start_to_practice`) oraz uruchamia 7-sekundowy `CountDownTimer` automatycznie przechodzący do `DrawingFragment`.

### `cancelAutoStart()`
- **Opis**: anuluje licznik automatycznego startu i ukrywa etykietę odliczania (wywoływana przez `MainActivity` po otwarciu menu lub okna wyjścia).

### `navigateTo(int)`
- **Opis**: anuluje licznik odliczania i bezpiecznie nawiguje do wybranego celu, jeśli fragment jest podłączony.

### `onDestroyView()`
- **Opis**: anuluje licznik odliczania, zapobiegając wyciekom pamięci lub nawigacji po zniszczeniu widoku.
