# Vector Master — Technická dokumentace

## Přehled
**Vector Master** je vzdělávací Android aplikace, která studentům pomáhá vizualizovat, analyzovat a procvičovat sčítání a odčítání 2D vektorů. Aplikace je napsána v čisté Javě 11 s moderním rozhraním **EdTech Material 3** (světlý i tmavý motiv) a spojuje animovanou úvodní obrazovku, lokalizaci do 6 jazyků rozhraní, interaktivní kreslení a živé přetahování konců vektorů, vektorovou analytiku, Historii 2.0 se sdílením PNG/CSV a interaktivní režim procvičování a kvízu.

## Hlavní funkce
1. **Animovaná úvodní obrazovka**: zobrazuje `R.drawable.logo` na EdTech přechodu se vstupními animacemi (prolínání, zvětšení s overshoot, jemné otočení) a pulzováním; po 5 sekundách automaticky přejde dál.
2. **Výběr jazyka rozhraní**: podporuje 6 jazyků — **angličtinu** (výchozí), **ruštinu**, **ukrajinštinu**, **polštinu**, **češtinu** a **hebrejštinu** (plné RTL). Volba se ukládá přes `SharedPreferences` a `AppCompatDelegate.setApplicationLocales` s 6sekundovým odpočtem.
3. **Interaktivní kreslení, ruční zadávání a přichycení k mřížce**:
   * Kreslete `v₁` (modrý) a `v₂` (červený) přímo na adaptivní **matematickou mřížku 1–2–5** s živým štítkem kroku mřížky (`Grid: ...`).
   * Přepínejte **Přichycení k mřížce (Snap to Grid)**, vymažte plátno tlačítkem **Resetovat (Reset)** nebo zadejte přesné učebnicové souřadnice v dialogu **Souřadnice** (podporuje desetinnou tečku `.` i čárku `,`).
   * Chytré obousměrné **automatické měřítko (`autoScale`)** oddaluje i přibližuje rovinu tak, aby i malé vstupy jako `(3, 4)` byly velké a čitelné.
4. **Živé přetahování koncových bodů**: přetahujte zvýrazněné šipky `v₁` nebo `v₂` přímo na obrazovkách kreslení, sčítání, odčítání a souhrnu a sledujte, jak se součet `R`, rozdíl `D`, vzorce, délky, úhly a skalární součin přepočítávají v reálném čase.
5. **Animace sčítání a odčítání vektorů**:
   * Vizualizuje $\vec{R} = \vec{v_1} + \vec{v_2}$ (smaragdově zelený, pravidlo rovnoběžníku) a $\vec{D} = \vec{v_1} - \vec{v_2} = \vec{v_1} + (-\vec{v_2})$ (purpurový, čárkovaný pomocný vektor $-\vec{v_2}$) s 6sekundovými animacemi a pomocnými přepínači (**Průměty**, **Konstrukce**, **Přichycení k mřížce**).
6. **Vizualizace úhlu a vektorová analytika**:
   * Vykresluje oblouk úhlu $\theta$ mezi `v₁` a `v₂` přímo na plátně — a při kolmých vektorech automaticky přepne na ostrý **symbol pravého úhlu (`∟`, `90°`)**.
   * **Spodní panel analytiky (`VectorAnalyticsSheet`)** zobrazuje úhel $\theta$ (ve stupních i radiánech), $\cos\theta$, barevný štítek geometrického vztahu (Kolmé, Kolineární souhlasné / opačné, Ostrý, Tupý), skalární součin $v_1 \cdot v_2$, obsah rovnoběžníku $|v_1 \times v_2|$, skalární průmět, polární tvar a jednotkové vektory $\hat{u}_1, \hat{u}_2$.
7. **Historie 2.0 a export / sdílení**:
   * SQLite historie s filtrovacími čipy podle operace (**Vše / Sčítání / Odčítání**), počítadlem uložených záznamů, úhlem a skalárním součinem na každé kartě, otevřením na obrazovce souhrnu jediným klepnutím, **přejetím prstem pro smazání se Zpět (Undo)**, potvrzením **Vymazat vše**, **sdílením záznamu** a **exportem CSV v UTF-8** přes `FileProvider`.
   * **Sdílet graf (PNG + přehled)** ze `SummaryFragment` vyrenderuje plátno do PNG na vlákně na pozadí a nasdílí jej spolu s formátovaným matematickým přehledem bez oprávnění k úložišti.
8. **Interaktivní režim procvičování / kvízu**:
   * Přístupný ze `StartFragment` se 3 úrovněmi obtížnosti (**Snadná**, **Střední**, **Těžká**, včetně obráceného odčítání `v₂ − v₁`).
   * Obousměrná synchronizace odpovědi: nakreslete vektor odpovědi přímo na mřížce nebo napište souřadnice `(x, y)`.
   * Obsahuje vizuální **čárkované konstrukční nápovědy**, okamžité vizuální porovnání očekávaného a uživatelského vektoru, živé skóre a trvale uloženou **nejlepší sérii (Best Streak)** v `SharedPreferences`.
9. **Horní navigační lišta a hlavní menu**:
   * Kompaktní `MaterialToolbar` v `MainActivity` synchronizovaný s `NavController` (lokalizované názvy a tlačítko zpět) a rozdělené menu (`menu_main.xml`) pro rychlý přechod na **Kreslení vektorů**, **Procvičování** a **Historii**, podmenu s jednou volbou pro přepínání **Jazyka rozhraní** za běhu (se zachováním navigačního zásobníku přes `FragmentContainerView`) a **Ukončit aplikaci** s potvrzovacím dialogem (`finishAffinity()`).

## Technická architektura
* **Jazyk**: Java 11 (čistá Java, XML Views, Material 3).
* **Tok aktivit**: `SplashActivity` (5 s) → `LanguageActivity` (6 s) → `MainActivity` (hostí `NavHostFragment`).
* **Navigační obrazovky**: `StartFragment`, `DrawingFragment`, `AdditionFragment`, `SubtractionFragment`, `SummaryFragment`, `HistoryFragment`, `PracticeFragment`.
* **Klíčové utility**: `VectorMath`, `VectorAnalyticsSheet`, `VectorShareHelper` (asynchronní sdílení PNG/CSV přes `FileProvider`), `PracticeEngine`, `LanguageManager`, `DatabaseHelper`.
* **Grafika**: vlastní `VectorDrawingView` (`android.graphics.Canvas`) s adaptivní mřížkou 1–2–5, živým přetahováním konců, obloukem úhlu / značkou pravého úhlu a vykreslováním nápověd a odpovědí pro procvičování.
* **Jednotkové testy**: sady JUnit 4 v `app/src/test/` — `VectorMathTest`, `VectorShareHelperTest`, `PracticeEngineTest`, `ExampleUnitTest` (celkem 10 testů).

## Souřadnicový systém
Aplikace používá **matematický souřadnicový systém**:
* Počátek $(0, 0)$ je uprostřed plátna.
* **Osa X**: kladná vpravo, záporná vlevo.
* **Osa Y**: kladná **NAHORU**, záporná **DOLŮ**.

## Uživatelská příručka
1. **Úvod a jazyk**: počkejte 5 s na úvodní obrazovce, poté během 6 s potvrďte nebo změňte jazyk rozhraní.
2. **Úvodní obrazovka**: zvolte **Začít nyní** (interaktivní lekce) nebo **Procvičování** (kvízový trenažér).
3. **Kreslení nebo zadání vektorů**: nakreslete `v₁` a `v₂` dotykem nebo klepněte na **Souřadnice**; použijte **Přichycení k mřížce**, **Resetovat** nebo jemně doladěte přetažením konců.
4. **Sčítání, odčítání a souhrn**: sledujte animace nebo přetahujte konce živě; přepínejte **Průměty**, **Konstrukci** a **Přichycení k mřížce**; otevřete **Analytiku** nebo klepněte na **Sdílet** pro odeslání PNG grafu s přehledem.
5. **Historie 2.0**: filtrujte uložené výpočty, klepnutím na kartu ji znovu otevřete na plátně, přejetím smažte (se Zpět), sdílejte jednotlivé záznamy nebo exportujte vše do CSV.
6. **Procvičování**: vyberte **Snadná / Střední / Těžká**, nakreslete nebo zadejte cílový vektor, klepněte na **Nápověda** pro čárkované konstrukční čáry, zkontrolujte odpověď a budujte sérii.
