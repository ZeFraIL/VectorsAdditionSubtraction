# SubtractionFragment

## Описание
`SubtractionFragment` — шаг 3 урока, визуализирующий вычитание $\vec{D} = \vec{v_1} - \vec{v_2}$ как $\vec{v_1} + (-\vec{v_2})$. Поддерживает живое перетаскивание концов `v₁` и `v₂`, мгновенный пересчёт разности, длины, полярного угла и угла $\theta$, переключатели **Проекции**, **Построение**, **По сетке** и кнопку **Анализ** (`VectorAnalyticsSheet`).

## Методы
### `onCreateView(LayoutInflater, ViewGroup, Bundle)`
- **Описание**: Загружает `fragment_subtraction.xml`.

### `onViewCreated(View, Bundle)`
- **Описание**: Получает `x1`, `y1`, `x2`, `y2`, `snapToGrid`, настраивает `VectorDrawingView` в режиме вычитания с живым перетаскиванием, запускает 6-секундную анимацию и передаёт обновлённые координаты в `SummaryFragment`.

### `updateSubtractionResult()`
- **Описание**: Рассчитывает `D = (x1 - x2, y1 - y2)`, длину, полярный угол и $\theta$ через `VectorMath` с живым обновлением интерфейса.

### `revealResult(boolean)`
- **Описание**: Отображает карточку формулы и кнопку **Далее: Итог**.

### `onDestroyView()`
- **Описание**: Отменяет активный `ValueAnimator`.
