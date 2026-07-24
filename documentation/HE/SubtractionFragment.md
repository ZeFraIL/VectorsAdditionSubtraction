# SubtractionFragment

## תיאור
`SubtractionFragment` מציג ויזואלית את החיסור המתמטי של שני הוקטורים. הוא מתייחס לחיסור ($\vec{V_1} - \vec{V_2}$) כחיבור של הוקטור הראשון והוקטור הנגדי לשני ($\vec{V_1} + (-\vec{V_2})$). בדומה לפרגמנט החיבור, הוא משתמש באנימציה ובקווי עזר.

## מתודות
### `onCreateView(LayoutInflater, ViewGroup, Bundle)`
- **תיאור**: מנפח את פריסת ה-`fragment_subtraction.xml`.

### `onViewCreated(View, Bundle)`
- **תיאור**: מחשב את וקטור ההפרש, מגדיר את דגל ה-`isSubtraction` ב-`VectorDrawingView` לרינדור נכון של קווי הבנייה, ומריץ את אנימציית התוצאה.
