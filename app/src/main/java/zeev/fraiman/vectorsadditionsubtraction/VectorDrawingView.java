package zeev.fraiman.vectorsadditionsubtraction;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;

import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

import java.util.Locale;

public class VectorDrawingView extends View {

    public interface OnVectorsChangedListener {
        void onVectorsChanged(float x1, float y1, float x2, float y2);
    }

    private static final float MIN_VECTOR_LEN = 0.001f;
    private static final int DRAG_NONE = 0;
    private static final int DRAG_V1 = 1;
    private static final int DRAG_V2 = 2;

    private Paint vector1Paint;
    private Paint vector2Paint;
    private Paint resultPaint;
    private Paint result2Paint;
    private Paint tempPaint;
    private Paint minorGridPaint;
    private Paint majorGridPaint;
    private Paint axisPaint;
    private Paint axisLabelPaint;
    private Paint originOuterPaint;
    private Paint originInnerPaint;
    private Paint helperPaint;
    private Paint projectionDotPaint;
    private Paint labelBgPaint;
    private Paint labelBorderPaint;
    private Paint labelTextPaint;
    private Paint arrowFillPaint;
    private Paint handleHaloPaint;
    private Paint handleRingPaint;
    private Paint gridChipTextPaint;
    private Paint angleFillPaint;
    private Paint angleStrokePaint;
    private Paint angleLabelTextPaint;
    private Paint userAnswerPaint;

    private final Path arrowPath = new Path();
    private final Path rightAnglePath = new Path();
    private final RectF labelRect = new RectF();
    private final RectF angleOval = new RectF();

    @ColorInt private int canvasBgColor;
    @ColorInt private int v1Color;
    @ColorInt private int v2Color;
    @ColorInt private int sumColor;
    @ColorInt private int diffColor;
    @ColorInt private int axisColor;
    @ColorInt private int angleAccentColor;
    @ColorInt private int primaryColor;

    private float x1, y1, x2, y2; // Vector endpoints (mathematical coordinates)
    private float rx, ry; // Result 1 vector endpoint
    private float rx2, ry2; // Result 2 vector endpoint
    private float userAnswerX, userAnswerY;
    private boolean showUserAnswer = false;
    @Nullable private Boolean userAnswerCorrect = null;
    @Nullable private PracticeEngine.Operation practiceHintOp = null;
    private boolean showResult = false;
    private boolean showResult2 = false;
    private boolean showProjections = false;
    private boolean showConstruction = false;
    private boolean showAngle = true;
    private boolean isSubtraction = false;
    private boolean snapToGrid = false;
    private boolean endpointDraggingEnabled = false;
    private float animationProgress = 1.0f;
    private float canvasScale = 1.0f;
    private float tempX, tempY;
    private boolean isDrawing = false;

    private int activeDragTarget = DRAG_NONE;
    @Nullable private OnVectorsChangedListener vectorsChangedListener;

    private float density;
    private DashPathEffect dashedEffect;

    public VectorDrawingView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    private void init(@NonNull Context context) {
        density = context.getResources().getDisplayMetrics().density;

        canvasBgColor = ContextCompat.getColor(context, R.color.canvas_background);
        v1Color = ContextCompat.getColor(context, R.color.vector_1_color);
        v2Color = ContextCompat.getColor(context, R.color.vector_2_color);
        sumColor = ContextCompat.getColor(context, R.color.vector_sum_color);
        diffColor = ContextCompat.getColor(context, R.color.vector_diff_color);
        axisColor = ContextCompat.getColor(context, R.color.canvas_axis);
        angleAccentColor = ContextCompat.getColor(context, R.color.edtech_tertiary);
        primaryColor = ContextCompat.getColor(context, R.color.edtech_primary);

        int minorGridColor = ContextCompat.getColor(context, R.color.canvas_grid_minor);
        int majorGridColor = ContextCompat.getColor(context, R.color.canvas_grid_major);
        int originColor = ContextCompat.getColor(context, R.color.canvas_origin);
        int labelBgColor = ContextCompat.getColor(context, R.color.canvas_label_bg);

        dashedEffect = new DashPathEffect(new float[]{dp(6), dp(5)}, 0);

        vector1Paint = createVectorPaint(v1Color, dp(3.5f));
        vector2Paint = createVectorPaint(v2Color, dp(3.5f));
        resultPaint = createVectorPaint(sumColor, dp(4.5f));
        result2Paint = createVectorPaint(diffColor, dp(4.5f));

        tempPaint = createVectorPaint(v1Color, dp(3.5f));
        tempPaint.setAlpha(150);
        tempPaint.setPathEffect(new DashPathEffect(new float[]{dp(8), dp(5)}, 0));

        minorGridPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        minorGridPaint.setColor(minorGridColor);
        minorGridPaint.setStrokeWidth(dp(1f));

        majorGridPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        majorGridPaint.setColor(majorGridColor);
        majorGridPaint.setStrokeWidth(dp(1.2f));

        axisPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        axisPaint.setColor(axisColor);
        axisPaint.setStrokeWidth(dp(1.8f));
        axisPaint.setStyle(Paint.Style.STROKE);
        axisPaint.setStrokeCap(Paint.Cap.ROUND);

        axisLabelPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        axisLabelPaint.setColor(axisColor);
        axisLabelPaint.setTextSize(sp(12f));
        axisLabelPaint.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));

        originOuterPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        originOuterPaint.setColor(ContextCompat.getColor(context, R.color.edtech_primary_container));
        originOuterPaint.setStyle(Paint.Style.FILL);

        originInnerPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        originInnerPaint.setColor(originColor);
        originInnerPaint.setStyle(Paint.Style.FILL);

        helperPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        helperPaint.setStrokeWidth(dp(2f));
        helperPaint.setStyle(Paint.Style.STROKE);
        helperPaint.setStrokeCap(Paint.Cap.ROUND);
        helperPaint.setPathEffect(dashedEffect);

        projectionDotPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        projectionDotPaint.setStyle(Paint.Style.FILL);

        labelBgPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        labelBgPaint.setColor(labelBgColor);
        labelBgPaint.setStyle(Paint.Style.FILL);

        labelBorderPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        labelBorderPaint.setStrokeWidth(dp(1.2f));
        labelBorderPaint.setStyle(Paint.Style.STROKE);

        labelTextPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        labelTextPaint.setTextSize(sp(12f));
        labelTextPaint.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
        labelTextPaint.setTextAlign(Paint.Align.CENTER);

        gridChipTextPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        gridChipTextPaint.setColor(axisColor);
        gridChipTextPaint.setTextSize(sp(11f));
        gridChipTextPaint.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
        gridChipTextPaint.setTextAlign(Paint.Align.LEFT);

        arrowFillPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        arrowFillPaint.setStyle(Paint.Style.FILL);

        handleHaloPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        handleHaloPaint.setStyle(Paint.Style.FILL);

        handleRingPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        handleRingPaint.setStyle(Paint.Style.STROKE);
        handleRingPaint.setStrokeWidth(dp(2f));

        angleFillPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        angleFillPaint.setColor(withAlpha(angleAccentColor, 44));
        angleFillPaint.setStyle(Paint.Style.FILL);

        angleStrokePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        angleStrokePaint.setColor(withAlpha(angleAccentColor, 225));
        angleStrokePaint.setStyle(Paint.Style.STROKE);
        angleStrokePaint.setStrokeWidth(dp(2f));
        angleStrokePaint.setStrokeCap(Paint.Cap.ROUND);
        angleStrokePaint.setStrokeJoin(Paint.Join.ROUND);

        angleLabelTextPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        angleLabelTextPaint.setColor(angleAccentColor);
        angleLabelTextPaint.setTextSize(sp(11f));
        angleLabelTextPaint.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
        angleLabelTextPaint.setTextAlign(Paint.Align.CENTER);

        userAnswerPaint = createVectorPaint(primaryColor, dp(4f));
    }

    private Paint createVectorPaint(@ColorInt int color, float strokeWidth) {
        Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        paint.setColor(color);
        paint.setStrokeWidth(strokeWidth);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        return paint;
    }

    private float dp(float value) {
        return value * density;
    }

    private float sp(float value) {
        return TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_SP,
                value,
                getResources().getDisplayMetrics()
        );
    }

    public void setVectors(float x1, float y1, float x2, float y2) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
        this.isDrawing = false;
        invalidate();
    }

    public void setTempVector(float tx, float ty) {
        this.tempX = snapCoordinate(tx);
        this.tempY = snapCoordinate(ty);
        this.isDrawing = true;
        boolean drawingSecond = hasVector(x1, y1) && !hasVector(x2, y2);
        tempPaint.setColor(drawingSecond ? v2Color : v1Color);
        tempPaint.setAlpha(165);
        invalidate();
    }

    public void resetCanvas() {
        this.x1 = 0f;
        this.y1 = 0f;
        this.x2 = 0f;
        this.y2 = 0f;
        this.rx = 0f;
        this.ry = 0f;
        this.rx2 = 0f;
        this.ry2 = 0f;
        this.showResult = false;
        this.showResult2 = false;
        this.showUserAnswer = false;
        this.userAnswerCorrect = null;
        this.practiceHintOp = null;
        this.isDrawing = false;
        this.activeDragTarget = DRAG_NONE;
        this.canvasScale = 1.0f;
        invalidate();
    }

    public void clearResult() {
        this.rx = 0f;
        this.ry = 0f;
        this.rx2 = 0f;
        this.ry2 = 0f;
        this.showResult = false;
        this.showResult2 = false;
        invalidate();
    }

    public void setUserAnswer(float ux, float uy, @Nullable Boolean isCorrect) {
        this.userAnswerX = ux;
        this.userAnswerY = uy;
        this.showUserAnswer = true;
        this.userAnswerCorrect = isCorrect;
        invalidate();
    }

    public void clearUserAnswer() {
        this.userAnswerX = 0f;
        this.userAnswerY = 0f;
        this.showUserAnswer = false;
        this.userAnswerCorrect = null;
        invalidate();
    }

    public void setPracticeHint(@Nullable PracticeEngine.Operation op) {
        this.practiceHintOp = op;
        invalidate();
    }

    public void setSnapToGrid(boolean snap) {
        this.snapToGrid = snap;
        invalidate();
    }

    public boolean isSnapToGrid() {
        return snapToGrid;
    }

    public void setEndpointDraggingEnabled(boolean enabled) {
        this.endpointDraggingEnabled = enabled;
        if (!enabled) {
            this.activeDragTarget = DRAG_NONE;
        }
        invalidate();
    }

    public void setOnVectorsChangedListener(@Nullable OnVectorsChangedListener listener) {
        this.vectorsChangedListener = listener;
    }

    public float screenToMathX(float screenX) {
        return (screenX - getWidth() / 2f) / canvasScale;
    }

    public float screenToMathY(float screenY) {
        return (getHeight() / 2f - screenY) / canvasScale;
    }

    /**
     * Computes a human-friendly 1-2-5 mathematical grid cell size matching the current zoom level.
     */
    public float getGridStepMath() {
        float targetPx = dp(26f);
        float rawStep = targetPx / Math.max(0.001f, canvasScale);
        double exponent = Math.floor(Math.log10(rawStep));
        double base = Math.pow(10.0, exponent);
        double normalized = rawStep / base;
        double nice;
        if (normalized < 1.5) {
            nice = 1.0;
        } else if (normalized < 3.5) {
            nice = 2.0;
        } else if (normalized < 7.5) {
            nice = 5.0;
        } else {
            nice = 10.0;
        }
        return (float) (nice * base);
    }

    public float snapCoordinate(float mathValue) {
        if (!snapToGrid) {
            return mathValue;
        }
        float step = getGridStepMath();
        if (step <= 0f) {
            return mathValue;
        }
        float snapped = Math.round(mathValue / step) * step;
        // Avoid -0.0f display
        return Math.abs(snapped) < 1e-4f ? 0f : snapped;
    }

    public void autoScale() {
        float maxVal = 0f;
        maxVal = Math.max(maxVal, Math.abs(x1));
        maxVal = Math.max(maxVal, Math.abs(y1));
        maxVal = Math.max(maxVal, Math.abs(x2));
        maxVal = Math.max(maxVal, Math.abs(y2));

        if (showResult || showResult2 || (hasVector(x1, y1) && hasVector(x2, y2))) {
            maxVal = Math.max(maxVal, Math.abs(x1 + x2));
            maxVal = Math.max(maxVal, Math.abs(y1 + y2));
            maxVal = Math.max(maxVal, Math.abs(x1 - x2));
            maxVal = Math.max(maxVal, Math.abs(y1 - y2));
        }
        if (showUserAnswer) {
            maxVal = Math.max(maxVal, Math.abs(userAnswerX));
            maxVal = Math.max(maxVal, Math.abs(userAnswerY));
        }

        if (maxVal < MIN_VECTOR_LEN) {
            canvasScale = 1.0f;
            invalidate();
            return;
        }

        float viewSize = Math.min(getWidth(), getHeight()) / 2f;
        if (viewSize > 0) {
            float computed = (viewSize * 0.74f) / maxVal;
            canvasScale = Math.max(0.01f, Math.min(200f, computed));
        }
        invalidate();
    }

    private void autoScaleIfOutOfBounds() {
        float viewHalfW = getWidth() / 2f;
        float viewHalfH = getHeight() / 2f;
        if (viewHalfW <= 0 || viewHalfH <= 0) return;

        float margin = dp(24f);
        float maxAllowX = (viewHalfW - margin) / canvasScale;
        float maxAllowY = (viewHalfH - margin) / canvasScale;

        float maxX = Math.max(Math.abs(x1), Math.abs(x2));
        float maxY = Math.max(Math.abs(y1), Math.abs(y2));
        if (showResult) {
            maxX = Math.max(maxX, Math.abs(rx));
            maxY = Math.max(maxY, Math.abs(ry));
        }
        if (showResult2) {
            maxX = Math.max(maxX, Math.abs(rx2));
            maxY = Math.max(maxY, Math.abs(ry2));
        }
        if (maxX > maxAllowX || maxY > maxAllowY) {
            autoScale();
        }
    }

    public void setResult(float rx, float ry) {
        this.rx = rx;
        this.ry = ry;
        this.showResult = true;
        invalidate();
    }

    public void setResult2(float rx2, float ry2) {
        this.rx2 = rx2;
        this.ry2 = ry2;
        this.showResult2 = true;
        invalidate();
    }

    public void setIsSubtraction(boolean isSubtraction) {
        this.isSubtraction = isSubtraction;
        resultPaint.setColor(isSubtraction ? diffColor : sumColor);
        invalidate();
    }

    public void setShowProjections(boolean show) {
        this.showProjections = show;
        invalidate();
    }

    public void setShowConstruction(boolean show) {
        this.showConstruction = show;
        invalidate();
    }

    public void setShowAngle(boolean show) {
        this.showAngle = show;
        invalidate();
    }

    public void setAnimationProgress(float progress) {
        this.animationProgress = progress;
        invalidate();
    }

    private boolean hasVector(float vx, float vy) {
        return Math.hypot(vx, vy) >= MIN_VECTOR_LEN;
    }

    private float toScreenX(float mathX, float centerX) {
        return centerX + mathX * canvasScale;
    }

    private float toScreenY(float mathY, float centerY) {
        return centerY - mathY * canvasScale;
    }

    @SuppressLint("ClickableViewAccessibility")
    @Override
    public boolean onTouchEvent(MotionEvent event) {
        if (!endpointDraggingEnabled) {
            return super.onTouchEvent(event);
        }

        float centerX = getWidth() / 2f;
        float centerY = getHeight() / 2f;
        float touchX = event.getX();
        float touchY = event.getY();

        switch (event.getActionMasked()) {
            case MotionEvent.ACTION_DOWN: {
                float hitRadius = dp(38f);
                float dist1 = hasVector(x1, y1)
                        ? (float) Math.hypot(touchX - toScreenX(x1, centerX), touchY - toScreenY(y1, centerY))
                        : Float.MAX_VALUE;
                float dist2 = hasVector(x2, y2)
                        ? (float) Math.hypot(touchX - toScreenX(x2, centerX), touchY - toScreenY(y2, centerY))
                        : Float.MAX_VALUE;

                if (dist1 <= hitRadius || dist2 <= hitRadius) {
                    activeDragTarget = (dist1 <= dist2) ? DRAG_V1 : DRAG_V2;
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    invalidate();
                    return true;
                }
                return false;
            }
            case MotionEvent.ACTION_MOVE: {
                if (activeDragTarget == DRAG_NONE) {
                    return false;
                }
                float mathX = snapCoordinate(screenToMathX(touchX));
                float mathY = snapCoordinate(screenToMathY(touchY));
                if (activeDragTarget == DRAG_V1) {
                    x1 = mathX;
                    y1 = mathY;
                } else if (activeDragTarget == DRAG_V2) {
                    x2 = mathX;
                    y2 = mathY;
                }
                if (vectorsChangedListener != null) {
                    vectorsChangedListener.onVectorsChanged(x1, y1, x2, y2);
                }
                invalidate();
                return true;
            }
            case MotionEvent.ACTION_UP:
            case MotionEvent.ACTION_CANCEL: {
                if (activeDragTarget != DRAG_NONE) {
                    activeDragTarget = DRAG_NONE;
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(false);
                    }
                    autoScaleIfOutOfBounds();
                    invalidate();
                    return true;
                }
                return false;
            }
            default:
                return super.onTouchEvent(event);
        }
    }

    @Override
    protected void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);

        int width = getWidth();
        int height = getHeight();
        float centerX = width / 2f;
        float centerY = height / 2f;

        // 1. Canvas background
        canvas.drawColor(canvasBgColor);

        // 2. Adaptive 1-2-5 mathematical grid
        float gridStepMath = getGridStepMath();
        drawGrid(canvas, width, height, centerX, centerY, gridStepMath);

        // 3. Axes with arrows & labels
        drawAxes(canvas, width, height, centerX, centerY);

        // 4. Projections
        if (showProjections) {
            if (hasVector(x1, y1)) {
                drawProjections(canvas, x1, y1, v1Color, centerX, centerY);
            }
            if (hasVector(x2, y2)) {
                drawProjections(canvas, x2, y2, v2Color, centerX, centerY);
            }
        }

        // 5. Construction helper lines
        if (showResult && showConstruction) {
            float curRX = rx * animationProgress;
            float curRY = ry * animationProgress;
            if (isSubtraction) {
                Paint ghostPaint = createVectorPaint(withAlpha(v2Color, 110), dp(2.5f));
                ghostPaint.setPathEffect(dashedEffect);
                drawScreenArrow(canvas, centerX, centerY,
                        toScreenX(-x2, centerX), toScreenY(-y2, centerY), ghostPaint, dp(10));
                if (hasVector(-x2, -y2)) {
                    drawVectorBadge(canvas, "-v₂",
                            toScreenX(-x2, centerX), toScreenY(-y2, centerY),
                            centerX, centerY, withAlpha(v2Color, 190));
                }

                drawDashedSegment(canvas, -x2, -y2, curRX, curRY, withAlpha(v1Color, 180), centerX, centerY);
                drawDashedSegment(canvas, x1, y1, curRX, curRY, withAlpha(v2Color, 180), centerX, centerY);
            } else {
                drawDashedSegment(canvas, x1, y1, curRX, curRY, withAlpha(v2Color, 180), centerX, centerY);
                drawDashedSegment(canvas, x2, y2, curRX, curRY, withAlpha(v1Color, 180), centerX, centerY);
            }
        }

        if (showResult2 && showConstruction) {
            float curRX2 = rx2 * animationProgress;
            float curRY2 = ry2 * animationProgress;
            Paint ghostPaint = createVectorPaint(withAlpha(v2Color, 95), dp(2.2f));
            ghostPaint.setPathEffect(dashedEffect);
            drawScreenArrow(canvas, centerX, centerY,
                    toScreenX(-x2, centerX), toScreenY(-y2, centerY), ghostPaint, dp(9));
            drawDashedSegment(canvas, x1, y1, curRX2, curRY2, withAlpha(v2Color, 175), centerX, centerY);
            drawDashedSegment(canvas, -x2, -y2, curRX2, curRY2, withAlpha(v1Color, 175), centerX, centerY);
        }

        // 5b. Angle arc (or right-angle square marker) between v1 and v2
        if (showAngle && hasVector(x1, y1) && hasVector(x2, y2)) {
            drawAngleBetweenVectors(canvas, centerX, centerY);
        }

        // 5c. Practice-mode dashed construction hint (without spoiling the final arrow)
        if (practiceHintOp != null && hasVector(x1, y1) && hasVector(x2, y2)) {
            drawPracticeConstructionHint(canvas, centerX, centerY, practiceHintOp);
        }

        // 6. Vector 1 and Vector 2 (+ draggable tip handles when enabled)
        if (hasVector(x1, y1)) {
            float sx1 = toScreenX(x1, centerX);
            float sy1 = toScreenY(y1, centerY);
            if (endpointDraggingEnabled) {
                drawDragHandle(canvas, sx1, sy1, v1Color, activeDragTarget == DRAG_V1);
            }
            drawScreenArrow(canvas, centerX, centerY, sx1, sy1, vector1Paint, dp(13));
            drawVectorBadge(canvas, "v₁", sx1, sy1, centerX, centerY, v1Color);
        }

        if (hasVector(x2, y2)) {
            float sx2 = toScreenX(x2, centerX);
            float sy2 = toScreenY(y2, centerY);
            if (endpointDraggingEnabled) {
                drawDragHandle(canvas, sx2, sy2, v2Color, activeDragTarget == DRAG_V2);
            }
            drawScreenArrow(canvas, centerX, centerY, sx2, sy2, vector2Paint, dp(13));
            drawVectorBadge(canvas, "v₂", sx2, sy2, centerX, centerY, v2Color);
        }

        // 7. Live drawing preview vector
        if (isDrawing && hasVector(tempX, tempY)) {
            drawScreenArrow(canvas, centerX, centerY,
                    toScreenX(tempX, centerX), toScreenY(tempY, centerY), tempPaint, dp(12));
        }

        // 8. Result 1 (Addition or Subtraction)
        if (showResult) {
            float curRX = rx * animationProgress;
            float curRY = ry * animationProgress;
            if (hasVector(curRX, curRY)) {
                int resColor = resultPaint.getColor();
                if (showProjections) {
                    drawProjections(canvas, curRX, curRY, resColor, centerX, centerY);
                }
                float srx = toScreenX(curRX, centerX);
                float sry = toScreenY(curRY, centerY);
                drawScreenArrow(canvas, centerX, centerY, srx, sry, resultPaint, dp(15));
                if (animationProgress > 0.25f) {
                    drawVectorBadge(canvas, isSubtraction ? "D" : "R",
                            srx, sry, centerX, centerY, resColor);
                }
            }
        }

        // 9. Result 2 (Subtraction on Summary screen)
        if (showResult2) {
            float curRX2 = rx2 * animationProgress;
            float curRY2 = ry2 * animationProgress;
            if (hasVector(curRX2, curRY2)) {
                if (showProjections) {
                    drawProjections(canvas, curRX2, curRY2, diffColor, centerX, centerY);
                }
                float srx2 = toScreenX(curRX2, centerX);
                float sry2 = toScreenY(curRY2, centerY);
                drawScreenArrow(canvas, centerX, centerY, srx2, sry2, result2Paint, dp(15));
                if (animationProgress > 0.25f) {
                    drawVectorBadge(canvas, "D", srx2, sry2, centerX, centerY, diffColor);
                }
            }
        }

        // 9b. Practice-mode user answer vector
        if (showUserAnswer && hasVector(userAnswerX, userAnswerY)) {
            int ansColor;
            String badge;
            if (userAnswerCorrect == null) {
                ansColor = primaryColor;
                badge = "?";
            } else if (userAnswerCorrect) {
                ansColor = sumColor;
                badge = "✓";
            } else {
                ansColor = withAlpha(v2Color, 200);
                badge = "✗";
            }
            userAnswerPaint.setColor(ansColor);
            float sux = toScreenX(userAnswerX, centerX);
            float suy = toScreenY(userAnswerY, centerY);
            if (userAnswerCorrect == null) {
                drawDragHandle(canvas, sux, suy, ansColor, false);
            }
            drawScreenArrow(canvas, centerX, centerY, sux, suy, userAnswerPaint, dp(14));
            drawVectorBadge(canvas, badge, sux, suy, centerX, centerY, ansColor);
        }

        // 10. Crisp origin dot on top
        canvas.drawCircle(centerX, centerY, dp(7f), originOuterPaint);
        canvas.drawCircle(centerX, centerY, dp(4f), originInnerPaint);

        // 11. Subtle grid-scale indicator pill in bottom-left
        drawGridScaleChip(canvas, height, gridStepMath);
    }

    private void drawDragHandle(Canvas canvas, float sx, float sy, @ColorInt int color, boolean active) {
        float haloRadius = active ? dp(22f) : dp(15f);
        float ringRadius = active ? dp(15f) : dp(11f);
        handleHaloPaint.setColor(withAlpha(color, active ? 68 : 34));
        canvas.drawCircle(sx, sy, haloRadius, handleHaloPaint);

        handleRingPaint.setColor(withAlpha(color, active ? 230 : 120));
        canvas.drawCircle(sx, sy, ringRadius, handleRingPaint);
    }

    private void drawPracticeConstructionHint(
            Canvas canvas,
            float centerX,
            float centerY,
            @NonNull PracticeEngine.Operation op
    ) {
        if (op == PracticeEngine.Operation.ADDITION) {
            float tx = x1 + x2;
            float ty = y1 + y2;
            drawDashedSegment(canvas, x1, y1, tx, ty, withAlpha(v2Color, 180), centerX, centerY);
            drawDashedSegment(canvas, x2, y2, tx, ty, withAlpha(v1Color, 180), centerX, centerY);
        } else if (op == PracticeEngine.Operation.SUBTRACTION) {
            float tx = x1 - x2;
            float ty = y1 - y2;
            Paint ghostPaint = createVectorPaint(withAlpha(v2Color, 115), dp(2.4f));
            ghostPaint.setPathEffect(dashedEffect);
            drawScreenArrow(canvas, centerX, centerY,
                    toScreenX(-x2, centerX), toScreenY(-y2, centerY), ghostPaint, dp(10));
            drawVectorBadge(canvas, "-v₂",
                    toScreenX(-x2, centerX), toScreenY(-y2, centerY),
                    centerX, centerY, withAlpha(v2Color, 190));
            drawDashedSegment(canvas, x1, y1, tx, ty, withAlpha(v2Color, 175), centerX, centerY);
            drawDashedSegment(canvas, -x2, -y2, tx, ty, withAlpha(v1Color, 175), centerX, centerY);
        } else {
            // REVERSE_SUBTRACTION: v2 - v1 = v2 + (-v1)
            float tx = x2 - x1;
            float ty = y2 - y1;
            Paint ghostPaint = createVectorPaint(withAlpha(v1Color, 115), dp(2.4f));
            ghostPaint.setPathEffect(dashedEffect);
            drawScreenArrow(canvas, centerX, centerY,
                    toScreenX(-x1, centerX), toScreenY(-y1, centerY), ghostPaint, dp(10));
            drawVectorBadge(canvas, "-v₁",
                    toScreenX(-x1, centerX), toScreenY(-y1, centerY),
                    centerX, centerY, withAlpha(v1Color, 190));
            drawDashedSegment(canvas, x2, y2, tx, ty, withAlpha(v1Color, 175), centerX, centerY);
            drawDashedSegment(canvas, -x1, -y1, tx, ty, withAlpha(v2Color, 175), centerX, centerY);
        }
    }

    private void drawAngleBetweenVectors(Canvas canvas, float centerX, float centerY) {
        double len1Math = VectorMath.magnitude(x1, y1);
        double len2Math = VectorMath.magnitude(x2, y2);
        if (len1Math < MIN_VECTOR_LEN || len2Math < MIN_VECTOR_LEN) {
            return;
        }

        double minVecPx = Math.min(len1Math, len2Math) * canvasScale;
        if (minVecPx < dp(16f)) {
            return;
        }

        double angleDeg = VectorMath.angleBetweenDegrees(x1, y1, x2, y2);
        boolean isRightAngle = VectorMath.isOrthogonal(x1, y1, x2, y2);

        // Screen-space angles (positive is clockwise in Android Canvas)
        double a1 = Math.toDegrees(Math.atan2(-y1, x1));
        double a2 = Math.toDegrees(Math.atan2(-y2, x2));
        double sweep = a2 - a1;
        while (sweep > 180.0) sweep -= 360.0;
        while (sweep < -180.0) sweep += 360.0;

        float labelX;
        float labelY;

        if (isRightAngle) {
            float u1x = (float) (x1 / len1Math);
            float u1y = (float) (-y1 / len1Math);
            float u2x = (float) (x2 / len2Math);
            float u2y = (float) (-y2 / len2Math);

            float sq = (float) Math.max(dp(12f), Math.min(dp(18f), minVecPx * 0.25));
            float p1x = centerX + u1x * sq;
            float p1y = centerY + u1y * sq;
            float p2x = centerX + (u1x + u2x) * sq;
            float p2y = centerY + (u1y + u2y) * sq;
            float p3x = centerX + u2x * sq;
            float p3y = centerY + u2y * sq;

            rightAnglePath.reset();
            rightAnglePath.moveTo(centerX, centerY);
            rightAnglePath.lineTo(p1x, p1y);
            rightAnglePath.lineTo(p2x, p2y);
            rightAnglePath.lineTo(p3x, p3y);
            rightAnglePath.close();
            canvas.drawPath(rightAnglePath, angleFillPaint);

            rightAnglePath.reset();
            rightAnglePath.moveTo(p1x, p1y);
            rightAnglePath.lineTo(p2x, p2y);
            rightAnglePath.lineTo(p3x, p3y);
            canvas.drawPath(rightAnglePath, angleStrokePaint);

            double diagLen = Math.hypot(u1x + u2x, u1y + u2y);
            if (diagLen > 0.001) {
                float dist = sq * 1.414f + dp(15f);
                labelX = (float) (centerX + ((u1x + u2x) / diagLen) * dist);
                labelY = (float) (centerY + ((u1y + u2y) / diagLen) * dist);
            } else {
                labelX = centerX + dp(22f);
                labelY = centerY - dp(22f);
            }
        } else {
            if (Math.abs(sweep) < 1.5) {
                return;
            }
            float arcRadius = (float) Math.max(dp(18f), Math.min(dp(34f), minVecPx * 0.36));
            angleOval.set(centerX - arcRadius, centerY - arcRadius,
                    centerX + arcRadius, centerY + arcRadius);
            canvas.drawArc(angleOval, (float) a1, (float) sweep, true, angleFillPaint);
            canvas.drawArc(angleOval, (float) a1, (float) sweep, false, angleStrokePaint);

            double midRad = Math.toRadians(a1 + sweep / 2.0);
            float labelRadius = arcRadius + dp(16f);
            labelX = (float) (centerX + Math.cos(midRad) * labelRadius);
            labelY = (float) (centerY + Math.sin(midRad) * labelRadius);
        }

        String angleText = isRightAngle
                ? "90°"
                : (Math.abs(angleDeg - Math.round(angleDeg)) < 0.05
                ? Math.round(angleDeg) + "°"
                : String.format(Locale.US, "%.1f°", angleDeg));

        float textW = angleLabelTextPaint.measureText(angleText);
        Paint.FontMetrics fm = angleLabelTextPaint.getFontMetrics();
        float textH = fm.descent - fm.ascent;
        float padH = dp(5f);
        float padV = dp(2.5f);

        labelRect.set(
                labelX - textW / 2f - padH,
                labelY - textH / 2f - padV,
                labelX + textW / 2f + padH,
                labelY + textH / 2f + padV
        );
        float corner = dp(6f);
        canvas.drawRoundRect(labelRect, corner, corner, labelBgPaint);
        labelBorderPaint.setColor(withAlpha(angleAccentColor, 175));
        canvas.drawRoundRect(labelRect, corner, corner, labelBorderPaint);

        float textBaseline = labelRect.centerY() - (fm.ascent + fm.descent) / 2f;
        canvas.drawText(angleText, labelRect.centerX(), textBaseline, angleLabelTextPaint);
    }

    private void drawGrid(Canvas canvas, int width, int height,
                          float centerX, float centerY, float gridStepMath) {
        float stepPx = gridStepMath * canvasScale;
        if (stepPx < dp(6f)) {
            return;
        }

        int maxStepsX = (int) Math.ceil(Math.max(centerX, width - centerX) / stepPx) + 1;
        int maxStepsY = (int) Math.ceil(Math.max(centerY, height - centerY) / stepPx) + 1;

        for (int i = -maxStepsX; i <= maxStepsX; i++) {
            if (i == 0) continue;
            float x = centerX + i * stepPx;
            Paint p = (i % 2 == 0) ? majorGridPaint : minorGridPaint;
            canvas.drawLine(x, 0, x, height, p);
        }

        for (int j = -maxStepsY; j <= maxStepsY; j++) {
            if (j == 0) continue;
            float y = centerY + j * stepPx;
            Paint p = (j % 2 == 0) ? majorGridPaint : minorGridPaint;
            canvas.drawLine(0, y, width, y, p);
        }
    }

    private void drawGridScaleChip(Canvas canvas, int height, float gridStepMath) {
        String stepText = formatGridStep(gridStepMath);
        String label = getContext().getString(R.string.label_grid_step, stepText);
        float textW = gridChipTextPaint.measureText(label);
        float padH = dp(8f);
        float boxH = dp(22f);
        float margin = dp(10f);

        labelRect.set(margin, height - margin - boxH, margin + textW + padH * 2f, height - margin);
        canvas.drawRoundRect(labelRect, dp(11f), dp(11f), labelBgPaint);
        labelBorderPaint.setColor(withAlpha(axisColor, 90));
        canvas.drawRoundRect(labelRect, dp(11f), dp(11f), labelBorderPaint);

        Paint.FontMetrics fm = gridChipTextPaint.getFontMetrics();
        float baseline = labelRect.centerY() - (fm.ascent + fm.descent) / 2f;
        canvas.drawText(label, labelRect.left + padH, baseline, gridChipTextPaint);
    }

    private String formatGridStep(float step) {
        if (Math.abs(step - Math.round(step)) < 1e-3f) {
            return String.valueOf(Math.round(step));
        }
        return String.format(Locale.US, "%.1f", step);
    }

    private void drawAxes(Canvas canvas, int width, int height, float centerX, float centerY) {
        float margin = dp(8f);
        drawScreenArrow(canvas, margin, centerY, width - margin, centerY, axisPaint, dp(9f));
        drawScreenArrow(canvas, centerX, height - margin, centerX, margin, axisPaint, dp(9f));

        canvas.drawText("X", width - dp(20f), centerY - dp(8f), axisLabelPaint);
        canvas.drawText("Y", centerX + dp(10f), dp(20f), axisLabelPaint);
        canvas.drawText("0", centerX + dp(8f), centerY + dp(16f), axisLabelPaint);
    }

    private void drawProjections(Canvas canvas, float mathX, float mathY,
                                 @ColorInt int color, float centerX, float centerY) {
        float sx = toScreenX(mathX, centerX);
        float sy = toScreenY(mathY, centerY);

        helperPaint.setColor(withAlpha(color, 155));
        helperPaint.setPathEffect(dashedEffect);
        canvas.drawLine(sx, sy, sx, centerY, helperPaint);
        canvas.drawLine(sx, sy, centerX, sy, helperPaint);

        projectionDotPaint.setColor(color);
        canvas.drawCircle(sx, centerY, dp(3.5f), projectionDotPaint);
        canvas.drawCircle(centerX, sy, dp(3.5f), projectionDotPaint);
    }

    private void drawDashedSegment(Canvas canvas, float xA, float yA, float xB, float yB,
                                   @ColorInt int color, float centerX, float centerY) {
        helperPaint.setColor(color);
        helperPaint.setPathEffect(dashedEffect);
        canvas.drawLine(
                toScreenX(xA, centerX), toScreenY(yA, centerY),
                toScreenX(xB, centerX), toScreenY(yB, centerY),
                helperPaint
        );
    }

    private void drawScreenArrow(Canvas canvas, float fromX, float fromY,
                                 float toX, float toY, Paint paint, float arrowSize) {
        float dx = toX - fromX;
        float dy = toY - fromY;
        float length = (float) Math.hypot(dx, dy);
        if (length < 1f) {
            return;
        }

        float angle = (float) Math.atan2(dy, dx);
        float headLen = Math.min(arrowSize, length * 0.45f);
        float shaftEndX = toX - (float) (headLen * 0.65f * Math.cos(angle));
        float shaftEndY = toY - (float) (headLen * 0.65f * Math.sin(angle));
        canvas.drawLine(fromX, fromY, shaftEndX, shaftEndY, paint);

        arrowPath.reset();
        arrowPath.moveTo(toX, toY);
        arrowPath.lineTo(
                (float) (toX - headLen * Math.cos(angle - Math.PI / 6.5)),
                (float) (toY - headLen * Math.sin(angle - Math.PI / 6.5))
        );
        arrowPath.lineTo(
                (float) (toX - headLen * Math.cos(angle + Math.PI / 6.5)),
                (float) (toY - headLen * Math.sin(angle + Math.PI / 6.5))
        );
        arrowPath.close();

        arrowFillPaint.setColor(paint.getColor());
        arrowFillPaint.setAlpha(paint.getAlpha());
        canvas.drawPath(arrowPath, arrowFillPaint);
    }

    private void drawVectorBadge(Canvas canvas, String text, float tipX, float tipY,
                                 float originX, float originY, @ColorInt int color) {
        float dx = tipX - originX;
        float dy = tipY - originY;
        float len = (float) Math.hypot(dx, dy);
        if (len < dp(12f)) {
            return;
        }

        float offset = dp(20f);
        float cx = tipX + (dx / len) * offset;
        float cy = tipY + (dy / len) * offset;

        float textWidth = labelTextPaint.measureText(text);
        float padH = dp(6f);
        float boxW = Math.max(dp(24f), textWidth + padH * 2f);
        float boxH = dp(20f);

        float halfW = boxW / 2f;
        float halfH = boxH / 2f;
        float margin = dp(6f);
        cx = Math.max(halfW + margin, Math.min(getWidth() - halfW - margin, cx));
        cy = Math.max(halfH + margin, Math.min(getHeight() - halfH - margin, cy));

        labelRect.set(cx - halfW, cy - halfH, cx + halfW, cy + halfH);
        float radius = dp(10f);
        canvas.drawRoundRect(labelRect, radius, radius, labelBgPaint);

        labelBorderPaint.setColor(withAlpha(color, 180));
        canvas.drawRoundRect(labelRect, radius, radius, labelBorderPaint);

        labelTextPaint.setColor(color);
        Paint.FontMetrics fm = labelTextPaint.getFontMetrics();
        float baseline = cy - (fm.ascent + fm.descent) / 2f;
        canvas.drawText(text, cx, baseline, labelTextPaint);
    }

    @ColorInt
    private int withAlpha(@ColorInt int color, int alpha) {
        return Color.argb(alpha, Color.red(color), Color.green(color), Color.blue(color));
    }
}
