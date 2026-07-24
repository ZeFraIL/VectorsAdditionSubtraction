# HistoryAdapter

## תיאור
`HistoryAdapter` הוא מתאם `RecyclerView` סטנדרטי המחבר רשימה של אובייקטי `VectorRecord` לממשק המשתמש. כל רשומה מוצגת בתוך `MaterialCardView` כפי שהוגדר ב-`item_vector_record.xml`.

## מתודות
### `HistoryAdapter(List<VectorRecord>)` (בנאי)
- **תיאור**: מאתחל את המתאם עם רשימת הנתונים.

### `onCreateViewHolder(...)`
- **תיאור**: מנפח את פריסת הפריט ויוצר מופע חדש של `ViewHolder`.

### `onBindViewHolder(...)`
- **תיאור**: ממלא את תצוגות הפריט (סוג פעולה, קואורדינטות, תוצאה, אורך) בנתונים מה-`VectorRecord` הספציפי.

### `getItemCount()`
- **תיאור**: מחזיר את המספר הכולל של רשומות ברשימה.

### `ViewHolder` (מחלקה פנימית סטטית)
- **תיאור**: מחזיקה הפניות לתצוגות בתוך כל כרטיס פריט כדי לשפר ביצועים באמצעות מיחזור תצוגות.
