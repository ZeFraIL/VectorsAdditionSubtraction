# StartFragment

## الوصف
`StartFragment` هي الشاشة الأولى في التطبيق. تعمل كشاشة ترحيب (splash screen) تعرض عنوان التطبيق ومؤقتاً للعد التنازلي. بعد 7 ثوانٍ، تنقل المستخدم تلقائياً إلى شاشة الرسم. كما توفر زر "Start Now" للانتقال الفوري.

## الأساليب (Methods)
### `onCreateView(LayoutInflater, ViewGroup, Bundle)`
- **الوصف**: ينفخ (Inflates) تخطيط `fragment_start.xml` ويرجع العرض الجذري.

### `onViewCreated(View, Bundle)`
- **الوصف**: يعد مكونات واجهة المستخدم، بما في ذلك مستمع نقرة زر "Start Now" ومؤقت العد التنازلي `CountDownTimer` للتنقل التلقائي.

### `navigateToDrawing()`
- **الوصف**: يلغي المؤقت ويستخدم `NavController` للانتقال إلى `DrawingFragment`.

### `onDestroyView()`
- **الوصف**: يضمن إلغاء المؤقت عند تدمير العرض لمنع تسرب الذاكرة أو محاولات التنقل من قطعة مفصولة.
