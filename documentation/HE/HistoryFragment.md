# HistoryFragment

## תיאור
`HistoryFragment` מציג רשימה של כל חישובי הוקטורים שנשמרו בעבר. הוא שולף נתונים ממסד הנתונים SQLite בתהליך רקע ומציג אותם באמצעות `RecyclerView`.

## מתודות
### `onCreateView(LayoutInflater, ViewGroup, Bundle)`
- **תיאור**: מנפח את פריסת ה-`fragment_history.xml`.

### `onViewCreated(View, Bundle)`
- **תיאור**: מאתחל את שליפת הרשומות מהרקע. לאחר הטעינה, הוא מסתיר את מחוון הטעינה ומציג הודעת "אין רשומות" או מעדכן את ה-`RecyclerView` באמצעות ה-`HistoryAdapter`.

### `onDestroy()`
- **תיאור**: סוגר את מנהל תהליכי הרקע (Executor).
