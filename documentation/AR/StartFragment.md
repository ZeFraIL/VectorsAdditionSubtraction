# StartFragment

## الوصف
`StartFragment` هي الشاشة الرئيسية الترحيبية داخل `MainActivity`. تعرض بطاقة تدرج EdTech، شارات ملونة لمفاهيم المتجهات (`v₁`, `v₂`, `R (+)`, `D (−)`)، زراً رئيسياً **ابدأ الآن** لبدء الدرس ذي الأربع خطوات، زراً ثانوياً **وضع التدريب** لفتح `PracticeFragment`، وشارة عدّ تنازلي لمدة 7 ثوانٍ للبدء التلقائي.

## الدوال
### `onCreateView(LayoutInflater, ViewGroup, Bundle)`
- **الوصف**: تضخيم ملف التخطيط `fragment_start.xml`.

### `onViewCreated(View, Bundle)`
- **الوصف**: ربط زري **ابدأ الآن** (`action_start_to_drawing`) و**وضع التدريب** (`action_start_to_practice`) وبدء `CountDownTimer` لمدة 7 ثوانٍ ينتقل تلقائياً إلى `DrawingFragment`.

### `navigateTo(int)`
- **الوصف**: إلغاء مؤقت العد التنازلي والانتقال بأمان إلى الوجهة المحددة طالما كان الـ Fragment متصلاً.

### `onDestroyView()`
- **الوصف**: إلغاء مؤقت العد التنازلي لمنع تسرب الذاكرة أو التنقل بعد تدمير الواجهة.
