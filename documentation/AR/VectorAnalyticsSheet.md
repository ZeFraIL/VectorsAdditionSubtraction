# VectorAnalyticsSheet

## الوصف
تعرض `VectorAnalyticsSheet` ورقة سفلية `BottomSheetDialog` بتصميم Material 3 (`sheet_vector_analytics.xml`) تضم تحليلاً رياضياً شاملاً لكل من `v₁` و`v₂` و`R = v₁ + v₂` و`D = v₁ − v₂`: الزاوية $\theta$ بالدرجات والراديان، $\cos\theta$، شارة علاقة هندسية ملونة، الضرب القياسي، مساحة متوازي الأضلاع، الإسقاط القياسي، الإحداثيات القطبية، ومتجهات الوحدة.

## الدوال
### `show(Context, float x1, float y1, float x2, float y2)`
- **الوصف**: تضخيم `sheet_vector_analytics.xml`، حساب جميع المؤشرات عبر `VectorMath`، تنسيق صفوف الصيغة القطبية ومتجهات الوحدة، وعرض الورقة السفلية.

### `applyRelationBadge(Context, TextView, VectorMath.Relation)`
- **الوصف**: دالة مساعدة قابلة لإعادة الاستخدام تضبط النص المترجم وألوان Material 3 المتناسقة لشارة العلاقة الهندسية (مستخدمة في الورقة السفلية وفي `SummaryFragment`).
