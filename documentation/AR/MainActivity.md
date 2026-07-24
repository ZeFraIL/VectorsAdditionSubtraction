# MainActivity

## الوصف
`MainActivity` هي نقطة الدخول للتطبيق. ترث هذه الفئة من `AppCompatActivity` وتعمل كمضيف رئيسي لإطار عمل التنقل (Navigation Component). تقوم بتهيئة `NavHostFragment` الذي يدير عرض الفتحات (Fragments) المختلفة التي تمثل خطوات تمارين المتجهات.

## الأساليب (Methods)
### `onCreate(Bundle savedInstanceState)`
- **الوصف**: تهيئ النشاط، وتعد إعدادات العرض "من الحافة إلى الحافة" (edge-to-edge)، وتضبط عرض المحتوى حسب ملف `activity_main.xml`. كما تعالج هوامش النافذة لضمان ظهور واجهة المستخدم بشكل صحيح مع أشرطة النظام.
