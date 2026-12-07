# PracticeEngine

## תיאור
`PracticeEngine` הוא מנוע החידון והתרגול הטהור ב-Java המניע את מצב התרגול. הוא מחולל משימות וקטוריות שלמות ולא-מנוונות ב-3 רמות קושי, מאמת תשובות משתמש בתוך טולרנס מוגדר ועוקב אחר ניקוד, אחוזי דיוק, רצף נוכחי ורצף שיא. מאומת באמצעות `PracticeEngineTest`.

## Enums ומודלים
- `Difficulty`: `EASY` (`[-4, 4]`), `MEDIUM` (`[-8, 8]`), `HARD` (`[-12, 12]`).
- `Operation`: `ADDITION` (`v₁ + v₂`), `SUBTRACTION` (`v₁ − v₂`), `REVERSE_SUBTRACTION` (`v₂ − v₁`, נפתחת ברמת `HARD`).
- `PracticeTask`: משימה בלתי ניתנת לשינוי המכילה `x1, y1, x2, y2`, `operation`, `difficulty`, והמתודות המחושבות `getExpectedX()`, `getExpectedY()` ו-`getOperationExpression()`.

## מתודות
- `generateTask(Difficulty)` — מחוללת וקטורים אקראיים שאינם אפס `v₁`, `v₂` עם תוצאה צפויה שאינה אפס ו-`v₁ ≠ ±v₂`.
- `isAnswerCorrect(PracticeTask, float userX, float userY, float tolerance)` — בודקת את המרחק האוקלידי אל קצה הווקטור הצפוי.
- `recordAttempt(boolean correct)` / `setInitialBestStreak(int)` — מעדכנות מספר פתרונות נכונים, ניסיונות, רצף נוכחי, רצף שיא ואחוז דיוק.
