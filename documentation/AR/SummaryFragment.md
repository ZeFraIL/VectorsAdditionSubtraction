# SummaryFragment

## الوصف
`SummaryFragment` هي الخطوة 4 في الدرس وتعرض معاً `v₁` (أزرق)، `v₂` (أحمر)، `R = v₁ + v₂` (أخضر)، و`D = v₁ − v₂` (أرجواني). يمكن للمستخدم سحب `v₁` و`v₂` لحظياً (مع إعادة تفعيل زر **حفظ** عند التعديل)، مشاهدة شريط تحليلات مباشر (`θ`، `v₁·v₂`، وشارة العلاقة)، فتح `VectorAnalyticsSheet` الكامل، **مشاركة** المخطط كصورة PNG + تقرير منسّق عبر `VectorShareHelper`، حفظ النتيجتين في SQLite، إعادة التمرين، أو فتح السجل.

## الدوال
### `onCreateView(LayoutInflater, ViewGroup, Bundle)`
- **الوصف**: تضخيم `fragment_summary.xml`.

### `onViewCreated(View, Bundle)`
- **الوصف**: تهيئة `VectorDrawingView` بمتجهي النتيجة مع السحب المباشر ومفاتيح المساعدة؛ ربط **المشاركة**، شريط التحليلات القابل للنقر، **الحفظ في قاعدة البيانات** (`ExecutorService` في الخلفية)، **إعادة التمرين**، و**عرض السجل**.

### `updateLiveAnalyticsStrip()`
- **الوصف**: إعادة حساب $\theta$، الضرب القياسي $v_1 \cdot v_2$، وشارة العلاقة الملونة (`VectorAnalyticsSheet.applyRelationBadge`) عند أي تغيير في المتجهات.

### `onDestroy()`
- **الوصف**: إيقاف `ExecutorService` العامل في الخلفية.
