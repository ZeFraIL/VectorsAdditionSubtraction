# PracticeFragment

## Popis
`PracticeFragment` (`fragment_practice.xml`) poskytuje interaktivní vektorový kvízový trenažér postavený na `PracticeEngine`. Uživatelé vybírají obtížnost **Snadná / Střední / Těžká**, odpovídají **kreslením na mřížce** (s přichycením k nejbližšímu celému číslu) nebo **zadáním `(x, y)`** s obousměrnou synchronizací v reálném čase, mohou využít čárkované konstrukční **Nápovědy**, zkontrolovat odpověď s vizuálním porovnáním a ukládat svou **Nejlepší sérii (Best Streak)** do `SharedPreferences`.

## Metody
### `onCreateView(LayoutInflater, ViewGroup, Bundle)`
- **Popis**: načte `fragment_practice.xml`.

### `onViewCreated(View, Bundle)`
- **Popis**: obnoví `best_streak` ze `SharedPreferences`, propojí dotykové kreslení na plátně a synchronizaci polí přes `TextWatcher`, připojí skupinu čipů obtížnosti `ChipGroup`, tlačítka **Nápověda** a **Zkontrolovat / Další úloha** a spustí první úlohu.

### `startNewTask()`
- **Popis**: vygeneruje novou úlohu `PracticeTask`, vyčistí vstupní pole/zpětnou vazbu/vrstvy plátna, vykreslí `v₁` a `v₂` a provede `autoScale()`.

### `checkUserAnswer()`
- **Popis**: vyhodnotí nakreslenou nebo napsanou odpověď, aktualizuje statistiky a uloženou nejlepší sérii, zobrazí očekávaný vektor společně s čárkovanými konstrukčními čarami (a uživatelský vektor označený `✗` při chybě) a přepne hlavní tlačítko na **Další úloha**.
