# HistoryFragment

## الوصف
`HistoryFragment` يعرض قائمة بجميع حسابات المتجهات المحفوظة سابقاً. يسترجع البيانات من قاعدة بيانات SQLite في خيط خلفي ويعرضها باستخدام `RecyclerView`.

## الأساليب (Methods)
### `onCreateView(LayoutInflater, ViewGroup, Bundle)`
- **الوصف**: ينفخ تخطيط `fragment_history.xml`.

### `onViewCreated(View, Bundle)`
- **الوصف**: يبدأ الجلب الخلفي لسجلات قاعدة البيانات. بمجرد التحميل، يخفي مؤشر التحميل ويعرض إما رسالة "لا توجد سجلات" أو يحدث `RecyclerView` باستخدام `HistoryAdapter`.

### `onDestroy()`
- **الوصف**: يغلق المنفذ الخلفي (executor).
