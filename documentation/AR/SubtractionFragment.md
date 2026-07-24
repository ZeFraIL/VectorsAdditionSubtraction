# SubtractionFragment

## الوصف
`SubtractionFragment` يعرض الطرح الرياضي للمتجهين. يعامل الطرح ($\vec{V_1} - \vec{V_2}$) كجمع للمتجه الأول مع عكس المتجه الثاني ($\vec{V_1} + (-\vec{V_2})$). وبشكل مشابه لقطعة الجمع، يستخدم الرسوم المتحركة وخطوط المساعدة لشرح البناء الهندسي.

## الأساليب (Methods)
### `onCreateView(LayoutInflater, ViewGroup, Bundle)`
- **الوصف**: ينفخ تخطيط `fragment_subtraction.xml`.

### `onViewCreated(View, Bundle)`
- **الوصف**: يحسب متجه الفرق، ويضبط علم `isSubtraction` في `VectorDrawingView` لتقديم خطوط البناء بشكل صحيح، ويشغل الرسوم المتحركة للنتيجة.
