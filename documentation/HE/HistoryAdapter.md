# HistoryAdapter

## תיאור
`HistoryAdapter` מקשרת פריטי `VectorRecord` לכרטיסי Material 3 מסוג `item_vector_record.xml`. כל כרטיס מציג תגית צבעונית `+` / `−`, כותרת פעולה מתורגמת, תגית אורך, קואורדינטות קלט ותוצאה, זווית מחושבת $\theta$ ומכפלה סקלרית $v_1 \cdot v_2$, וכן כפתורי אייקון מהירים ל**שיתוף** ו**מחיקה**, כאשר לחיצה על הכרטיס פותחת את הווקטורים על קנבס הסיכום.

## ממשקים
### `OnRecordActionListener`
- `onOpenRecord(VectorRecord)` — פותח את הרשומה ב-`SummaryFragment`.
- `onShareRecord(VectorRecord)` — משתף דוח מתמטי מפורמט עבור הרשומה.
- `onDeleteRecord(VectorRecord, int)` — מוחק את הרשומה עם תמיכה בביטול (Undo).

## מתודות
### `setRecords(List<VectorRecord>)` / `getRecords()`
- **תיאור**: מחליפה או מחזירה עותק של הרשימה המוצגת כעת (משמשת לסינון ולייצוא CSV).

### `getRecordAt(int)` / `removeAt(int)` / `insertAt(int, VectorRecord)`
- **תיאור**: תומכות בהחלקה למחיקה ובשחזור Undo למיקום המדויק.

### `onBindViewHolder(ViewHolder, int)`
- **תיאור**: מעצבת את תגיות הפעולה, מפרמטת קואורדינטות ומדדים באמצעות `VectorMath` ומחברת מאזינים לפתיחה, שיתוף ומחיקה.
