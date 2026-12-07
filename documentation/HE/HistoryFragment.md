# HistoryFragment

## תיאור
`HistoryFragment` מממש את **היסטוריה 2.0**: הוא טוען חישובים שמורים מ-SQLite ב-thread רקע ומספק שבבי סינון לפי פעולה (**הכל**, **חיבור**, **חיסור**), מונה רשומות חי, לחיצה לפתיחה ב-`SummaryFragment`, **החלקה למחיקה (וכפתור מחיקה) עם Snackbar Undo**, **ניקוי הכל** עם דיאלוג אישור, שיתוף טקסט לרשומה בודדת ו**ייצוא CSV** באמצעות `VectorShareHelper`.

## מתודות
### `onCreateView(LayoutInflater, ViewGroup, Bundle)`
- **תיאור**: מנפחת את `fragment_history.xml`.

### `onViewCreated(View, Bundle)`
- **תיאור**: מאתחלת את `HistoryAdapter`, מחוות החלקה ב-`ItemTouchHelper`, קבוצת שבבי סינון `ChipGroup`, פעולות **ייצוא CSV** ו**ניקוי הכל**, וטוענת את הרשומות.

### `loadRecords()`
- **תיאור**: מריצה שאילתת `DatabaseHelper.getRecordsByOperation` ב-thread רקע ומעדכנת את הרשימה, מצב הרשימה הריקה ומונה הרשומות.

### `deleteRecordWithUndo(View, VectorRecord, int)`
- **תיאור**: מסירה את הרשומה מהאדפטר ומ-SQLite ומציגה `Snackbar` שפעולת **ביטול (Undo)** שלו משחזרת את הרשומה המדויקת באמצעות `DatabaseHelper.restoreRecord`.

### `confirmClearAll()`
- **תיאור**: מציגה דיאלוג אישור Material לפני מחיקת כל החישובים השמורים.

### `onDestroy()`
- **תיאור**: סוגרת את ה-`ExecutorService` ברקע.
