# MainActivity

## תיאור
`MainActivity` היא נקודת הכניסה של האפליקציה. המחלקה יורשת מ-`AppCompatActivity` ומשמשת כמארח הראשי עבור מערכת הניווט (Navigation). היא מאתחלת את ה-`NavHostFragment` שמנהל את הצגת הפרגמנטים השונים המייצגים את שלבי התרגיל.

## מתודות
### `onCreate(Bundle savedInstanceState)`
- **תיאור**: מאתחלת את האקטיביטי, מגדירה תצוגה מקצה לקצה (edge-to-edge), וקובעת את תוכן התצוגה לפי `activity_main.xml`. כמו כן, היא מטפלת במרווחי החלון (Window Insets) כדי להבטיח שהממשק יוצג נכון ביחס לסרגלי המערכת.
