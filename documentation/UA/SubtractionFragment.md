# SubtractionFragment

## Опис
`SubtractionFragment` — це крок 3 уроку, що візуалізує віднімання векторів $\vec{D} = \vec{v_1} - \vec{v_2}$ як $\vec{v_1} + (-\vec{v_2})$. Як і `AdditionFragment`, підтримує живе перетягування кінців, миттєвий перерахунок координат різниці, довжини, полярного кута й кута $\theta$, допоміжні перемикачі (**Проєкції**, **Побудова**, **Прив'язка до сітки**) і прямий доступ до `VectorAnalyticsSheet`.

## Методи
### `onCreateView(LayoutInflater, ViewGroup, Bundle)`
- **Опис**: інфлейтить `fragment_subtraction.xml`.

### `onViewCreated(View, Bundle)`
- **Опис**: зчитує `x1`, `y1`, `x2`, `y2` і `snapToGrid`, налаштовує `VectorDrawingView` у режимі віднімання з живим перетягуванням, запускає 6-секундну анімацію та передає оновлені значення до `SummaryFragment`.

### `updateSubtractionResult()`
- **Опис**: обчислює `D = (x1 - x2, y1 - y2)`, довжину, полярний кут і кут $\theta$ через `VectorMath`, оновлюючи полотно й інтерфейс у реальному часі.

### `revealResult(boolean)`
- **Опис**: відображає картку формули й кнопку **Далі: Підсумок**.

### `onDestroyView()`
- **Опис**: скасовує будь-який активний `ValueAnimator`.
