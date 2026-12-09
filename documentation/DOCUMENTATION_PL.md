# Vector Master — Dokumentacja techniczna

## Przegląd
**Vector Master** to edukacyjna aplikacja na system Android, która pomaga uczniom i studentom wizualizować, analizować oraz ćwiczyć dodawanie i odejmowanie wektorów 2D. Napisana w czystej Javie 11 z nowoczesnym interfejsem **EdTech Material 3** (motyw jasny i ciemny), łączy animowany ekran startowy, lokalizację w 6 językach interfejsu, interaktywne rysowanie i przeciąganie końców wektorów na żywo, analitykę wektorową, Historię 2.0 z udostępnianiem PNG/CSV oraz interaktywny tryb treningu i quizu.

## Główne funkcje
1. **Animowany ekran powitalny**: wyświetla `R.drawable.logo` na gradiencie EdTech z animacjami wejścia (przenikanie, skalowanie z overshoot, delikatny obrót) i pulsowania, przechodząc automatycznie dalej po 5 sekundach.
2. **Wybór języka interfejsu**: obsługuje 6 języków — **angielski** (domyślny), **rosyjski**, **ukraiński**, **polski**, **czeski** i **hebrajski** (pełny RTL). Wybór jest zapisywany przez `SharedPreferences` oraz `AppCompatDelegate.setApplicationLocales` z 6-sekundowym odliczaniem.
3. **Interaktywne rysowanie, ręczne wprowadzanie i przyciąganie do siatki**:
   * Rysuj `v₁` (niebieski) i `v₂` (czerwony) bezpośrednio na adaptacyjnej **siatce matematycznej 1–2–5** z bieżącą etykietą kroku siatki (`Grid: ...`).
   * Włączaj **Przyciąganie do siatki (Snap to Grid)**, czyść płótno przyciskiem **Resetuj (Reset)** lub wpisuj dokładne współrzędne przez okno **Współrzędne** (z obsługą separatorów dziesiętnych `.` i `,`).
   * Inteligentne dwukierunkowe **autoskalowanie (`autoScale`)** zarówno oddala, jak i przybliża układ, dzięki czemu nawet małe wektory jak `(3, 4)` są duże i czytelne.
4. **Przeciąganie końców wektorów na żywo**: przeciągaj podświetlone groty `v₁` lub `v₂` bezpośrednio na ekranach rysowania, dodawania, odejmowania i podsumowania, obserwując w czasie rzeczywistym aktualizację sumy `R`, różnicy `D`, wzorów, długości, kątów i iloczynu skalarnego.
5. **Animacje dodawania i odejmowania wektorów**:
   * Wizualizuje $\vec{R} = \vec{v_1} + \vec{v_2}$ (szmaragdowa zieleń, reguła równoległoboku) oraz $\vec{D} = \vec{v_1} - \vec{v_2} = \vec{v_1} + (-\vec{v_2})$ (magenta, przerywany wektor pomocniczy $-\vec{v_2}$) z 6-sekundowymi animacjami oraz przełącznikami (**Rzuty**, **Konstrukcja**, **Przyciąganie do siatki**).
6. **Wizualizacja kąta i analityka wektorowa**:
   * Rysuje łuk kąta $\theta$ między `v₁` i `v₂` bezpośrednio na płótnie — automatycznie przełączając się na wyraźny **znak kąta prostego (`∟`, `90°`)**, gdy wektory są prostopadłe.
   * **Dolny panel analityki (`VectorAnalyticsSheet`)** pokazuje kąt $\theta$ (w stopniach i radianach), $\cos\theta$, etykietę relacji geometrycznej (Prostopadłe, Współliniowe zgodne / przeciwne, Ostry, Rozwarty), iloczyn skalarny $v_1 \cdot v_2$, pole równoległoboku $|v_1 \times v_2|$, rzut skalarny, postać biegunową oraz wersory $\hat{u}_1, \hat{u}_2$.
7. **Historia 2.0 oraz eksport / udostępnianie**:
   * Historia SQLite z chipami filtrowania operacji (**Wszystkie / Dodawanie / Odejmowanie**), licznikiem zapisanych wpisów, kątem i iloczynem skalarnym na każdej karcie, otwieraniem bezpośrednio na ekranie podsumowania po kliknięciu, **przesuwaniem w celu usunięcia z Cofnij (Undo)**, potwierdzeniem **Wyczyść wszystko**, **udostępnianiem wpisu** oraz **eksportem CSV w UTF-8** przez `FileProvider`.
   * **Udostępnij wykres (PNG + raport)** w `SummaryFragment` renderuje płótno do PNG w wątku roboczym i udostępnia je wraz ze sformatowanym raportem matematycznym bez wymagania uprawnień do pamięci.
8. **Interaktywny tryb treningu / quizu**:
   * Dostępny ze `StartFragment` z 3 poziomami trudności (**Łatwy**, **Średni**, **Trudny**, w tym odwrócone odejmowanie `v₂ − v₁`).
   * Dwukierunkowa synchronizacja odpowiedzi: rysuj wektor odpowiedzi na siatce lub wpisz współrzędne `(x, y)`.
   * Oferuje wizualne **przerywane wskazówki konstrukcyjne**, natychmiastowe porównanie wektora oczekiwanego z odpowiedzią użytkownika, wynik na żywo i zapisywaną **najlepszą serię (Best Streak)** w `SharedPreferences`.
9. **Górny pasek nawigacji i menu główne**:
   * Kompaktowy `MaterialToolbar` w `MainActivity` zsynchronizowany z `NavController` (zlokalizowane tytuły i przycisk wstecz) oraz pogrupowane menu (`menu_main.xml`) z szybkim przejściem do **Rysowania wektorów**, **Trybu treningu** i **Historii**, podmenu pojedynczego wyboru do zmiany **Języka interfejsu** w locie (z zachowaniem stosu nawigacji przez `FragmentContainerView`) oraz opcją **Zakończ** z oknem potwierdzenia (`finishAffinity()`).

## Architektura techniczna
* **Język**: Java 11 (czysta Java, XML Views, Material 3).
* **Przepływ Activity**: `SplashActivity` (5 s) → `LanguageActivity` (6 s) → `MainActivity` (hostuje `NavHostFragment`).
* **Ekrany nawigacji**: `StartFragment`, `DrawingFragment`, `AdditionFragment`, `SubtractionFragment`, `SummaryFragment`, `HistoryFragment`, `PracticeFragment`.
* **Główne narzędzia**: `VectorMath`, `VectorAnalyticsSheet`, `VectorShareHelper` (asynchroniczne udostępnianie PNG/CSV przez `FileProvider`), `PracticeEngine`, `LanguageManager`, `DatabaseHelper`.
* **Grafika**: niestandardowy widok `VectorDrawingView` (`android.graphics.Canvas`) z adaptacyjną siatką 1–2–5, przeciąganiem końców na żywo, łukiem kąta / symbolem kąta prostego oraz renderowaniem wskazówek i odpowiedzi w trybie treningu.
* **Testy jednostkowe**: zestawy JUnit 4 w `app/src/test/` — `VectorMathTest`, `VectorShareHelperTest`, `PracticeEngineTest`, `ExampleUnitTest` (łącznie 10 testów).

## Układ współrzędnych
Aplikacja używa **matematycznego układu współrzędnych**:
* Początek układu $(0, 0)$ znajduje się na środku płótna.
* **Oś X**: dodatnia w prawo, ujemna w lewo.
* **Oś Y**: dodatnia **W GÓRĘ**, ujemna **W DÓŁ**.

## Podręcznik użytkownika
1. **Ekran powitalny i język**: odczekaj 5 s na ekranie powitalnym, a następnie zatwierdź lub zmień język interfejsu w ciągu 6 s.
2. **Ekran startowy**: wybierz **Rozpocznij** (interaktywna lekcja) lub **Tryb treningu** (quiz).
3. **Rysowanie lub wpisywanie wektorów**: narysuj `v₁` i `v₂` dotykiem lub kliknij **Współrzędne**; korzystaj z **Przyciągania do siatki**, **Resetuj** lub przeciągaj końce dla precyzyjnego dopasowania.
4. **Analiza dodawania, odejmowania i podsumowania**: oglądaj animacje lub przeciągaj końce na żywo; przełączaj **Rzuty**, **Konstrukcję** i **Przyciąganie do siatki**; otwórz **Analitykę** lub kliknij **Udostępnij**, aby wysłać wykres PNG z raportem.
5. **Historia 2.0**: filtruj zapisane obliczenia, klikaj karty, aby otworzyć je ponownie na płótnie, przesuwaj, aby usunąć (z Cofnij), udostępniaj pojedyncze wpisy lub eksportuj wszystko do CSV.
6. **Tryb treningu**: wybierz **Łatwy / Średni / Trudny**, narysuj lub wpisz docelowy wektor, użyj **Wskazówki** dla przerywanych linii konstrukcyjnych, sprawdź odpowiedź i buduj serię.
