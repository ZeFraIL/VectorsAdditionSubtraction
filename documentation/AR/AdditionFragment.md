# AdditionFragment

## الوصف
`AdditionFragment` هي الخطوة 2 في الدرس وتصور جمع المتجهات $\vec{R} = \vec{v_1} + \vec{v_2}$. تشغّل حركة مدتها 6 ثوانٍ، وتدعم **السحب المباشر لنهايات** `v₁` و`v₂` (مع إلغاء الحركة التمهيدية مبكراً عند السحب)، وتعرض لحظياً الإحداثيات والطول والزاوية القطبية والزاوية $\theta$، كما تتضمن مفاتيح **الإسقاطات** و**خطوط الإنشاء** و**المحاذاة إلى الشبكة** إضافة إلى زر **التحليلات** لفتح `VectorAnalyticsSheet`.

## الدوال
### `onCreateView(LayoutInflater, ViewGroup, Bundle)`
- **الوصف**: تضخيم `fragment_addition.xml`.

### `onViewCreated(View, Bundle)`
- **الوصف**: قراءة `x1`, `y1`, `x2`, `y2`, و`snapToGrid`، تهيئة `VectorDrawingView` مع السحب المباشر و`OnVectorsChangedListener`، بدء `ValueAnimator` (6 ثوانٍ)، وتمرير القيم المحدثة و`snapToGrid` إلى `SubtractionFragment`.

### `updateAdditionResult()`
- **الوصف**: حساب `R = (x1 + x2, y1 + y2)`، الطول، الزاوية القطبية (درجات/راديان)، والزاوية $\theta$ عبر `VectorMath`، وتحديث اللوحة وبطاقة النتيجة لحظياً.

### `revealResult(boolean)`
- **الوصف**: إظهار بطاقة المعادلة وزر **التالي** (بحركة عند الإكمال العادي، أو فوراً عند السحب المبكر).

### `onDestroyView()`
- **الوصف**: إلغاء أي `ValueAnimator` نشط لمنع تسرب دورة الحياة.
