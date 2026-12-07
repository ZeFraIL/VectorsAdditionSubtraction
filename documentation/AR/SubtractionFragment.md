# SubtractionFragment

## الوصف
`SubtractionFragment` هي الخطوة 3 في الدرس وتصور طرح المتجهات $\vec{D} = \vec{v_1} - \vec{v_2}$ بوصفه $\vec{v_1} + (-\vec{v_2})$. مثل `AdditionFragment`، تدعم السحب المباشر للنهايات، إعادة الحساب اللحظي لإحداثيات الفرق والطول والزاوية القطبية والزاوية $\theta$، مفاتيح المساعدة (**الإسقاطات**، **خطوط الإنشاء**، **المحاذاة إلى الشبكة**)، والوصول المباشر إلى `VectorAnalyticsSheet`.

## الدوال
### `onCreateView(LayoutInflater, ViewGroup, Bundle)`
- **الوصف**: تضخيم `fragment_subtraction.xml`.

### `onViewCreated(View, Bundle)`
- **الوصف**: قراءة `x1`, `y1`, `x2`, `y2`, و`snapToGrid`، تهيئة `VectorDrawingView` في وضع الطرح مع السحب المباشر، بدء الحركة ذات الـ 6 ثوانٍ، وتمرير القيم المحدثة إلى `SummaryFragment`.

### `updateSubtractionResult()`
- **الوصف**: حساب `D = (x1 - x2, y1 - y2)`، الطول، الزاوية القطبية، والزاوية $\theta$ عبر `VectorMath` وتحديث اللوحة والواجهة لحظياً.

### `revealResult(boolean)`
- **الوصف**: إظهار بطاقة المعادلة وزر **التالي: الملخص**.

### `onDestroyView()`
- **الوصف**: إلغاء أي `ValueAnimator` قيد التشغيل.
