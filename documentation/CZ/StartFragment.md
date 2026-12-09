# StartFragment

## Popis
`StartFragment` je úvodní rozcestník uvnitř `MainActivity`. Zobrazuje gradientovou EdTech kartu, barevně odlišené štítky vektorových pojmů (`v₁`, `v₂`, `R (+)`, `D (−)`), hlavní tlačítko **Začít nyní** pro spuštění 4krokové lekce, tonální tlačítko **Procvičování** pro otevření `PracticeFragment` a 7sekundový odpočet pro automatický start.

## Metody
### `onCreateView(LayoutInflater, ViewGroup, Bundle)`
- **Popis**: načte rozvržení `fragment_start.xml`.

### `onViewCreated(View, Bundle)`
- **Popis**: připojí tlačítka **Začít nyní** (`action_start_to_drawing`) a **Procvičování** (`action_start_to_practice`) a spustí 7sekundový `CountDownTimer`, který automaticky přejde na `DrawingFragment`.

### `cancelAutoStart()`
- **Popis**: zruší časovač automatického startu a skryje štítek odpočtu (voláno z `MainActivity` při otevření menu nebo potvrzení ukončení).

### `navigateTo(int)`
- **Popis**: zruší časovač odpočtu a bezpečně přejde na zvolený cíl, pokud je fragment připojen.

### `onDestroyView()`
- **Popis**: zruší časovač odpočtu, aby nedocházelo k únikům paměti ani navigaci po zničení pohledu.
