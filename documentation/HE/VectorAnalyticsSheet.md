# VectorAnalyticsSheet

## תיאור
`VectorAnalyticsSheet` מציגה `BottomSheetDialog` בעיצוב Material 3 (`sheet_vector_analytics.xml`) הכולל פירוט מתמטי מלא של `v₁`, `v₂`, `R = v₁ + v₂` ו-`D = v₁ − v₂`: זווית $\theta$ במעלות וברדיאנים, $\cos\theta$, תגית קשר גאומטרי צבעונית, מכפלה סקלרית, שטח מקבילית, היטל סקלרי, קואורדינטות קוטביות ווקטורי יחידה.

## מתודות
### `show(Context, float x1, float y1, float x2, float y2)`
- **תיאור**: מנפחת את `sheet_vector_analytics.xml`, מחשבת את כל המדדים דרך `VectorMath`, מפרמטת את שורות ההצגה הקוטבית ווקטורי היחידה ומציגה את החלונית התחתונה.

### `applyRelationBadge(Context, TextView, VectorMath.Relation)`
- **תיאור**: מתודת עזר לשימוש חוזר המגדירה את התווית המתורגמת וצבעי הרקע/טקסט התואמים ב-Material 3 עבור תגית הקשר הגאומטרי (בשימוש בחלונית האנליטיקה וב-`SummaryFragment`).
