# PracticeEngine

## الوصف
`PracticeEngine` هو محرك الاختبار والتدريب المكتوب بلغة Java الخالصة لتشغيل وضع التدريب. يولّد مسائل متجهات صحيحة غير منحلّة عبر 3 مستويات صعوبة، ويتحقق من إجابات المستخدم ضمن هامش سماح قابل للضبط، ويتتبع النقاط والدقة والسلسلة الحالية وأفضل سلسلة. مُختبر عبر `PracticeEngineTest`.

## التعدادات والنماذج
- `Difficulty`: `EASY` (`[-4, 4]`), `MEDIUM` (`[-8, 8]`), `HARD` (`[-12, 12]`).
- `Operation`: `ADDITION` (`v₁ + v₂`), `SUBTRACTION` (`v₁ − v₂`), `REVERSE_SUBTRACTION` (`v₂ − v₁`، متاحة في مستوى `HARD`).
- `PracticeTask`: مهمة غير قابلة للتغيير تحتوي على `x1, y1, x2, y2`, `operation`, `difficulty`، والدوال المحسوبة `getExpectedX()` و`getExpectedY()` و`getOperationExpression()`.

## الدوال
- `generateTask(Difficulty)` — تولّد متجهين عشوائيين غير صفريين `v₁` و`v₂` بنتيجة متوقعة غير صفرية مع `v₁ ≠ ±v₂`.
- `isAnswerCorrect(PracticeTask, float userX, float userY, float tolerance)` — تتحقق من المسافة الإقليدية إلى النقطة النهائية المتوقعة.
- `recordAttempt(boolean correct)` / `setInitialBestStreak(int)` — تحدّث عدد الحلول الصحيحة، المحاولات، السلسلة الحالية، أفضل سلسلة، ونسبة الدقة.
