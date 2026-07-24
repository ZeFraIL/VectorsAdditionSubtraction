package zeev.fraiman.vectorsadditionsubtraction;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.Nullable;

public class VectorDrawingView extends View {

    private Paint vector1Paint, vector2Paint, resultPaint, gridPaint, pointPaint, helperPaint, result2Paint, tempPaint;
    private float x1, y1, x2, y2; // Vector endpoints (relative to center)
    private float rx, ry; // Result 1 vector endpoint
    private float rx2, ry2; // Result 2 vector endpoint
    private boolean showResult = false;
    private boolean showResult2 = false;
    private boolean showProjections = false;
    private boolean showConstruction = false;
    private boolean isSubtraction = false;
    private float animationProgress = 1.0f; // 0.0 to 1.0
    private float canvasScale = 1.0f;
    private float tempX, tempY;
    private boolean isDrawing = false;

    public VectorDrawingView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        vector1Paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        vector1Paint.setColor(Color.BLUE);
        vector1Paint.setStrokeWidth(8);
        vector1Paint.setStyle(Paint.Style.STROKE);

        vector2Paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        vector2Paint.setColor(Color.RED);
        vector2Paint.setStrokeWidth(8);
        vector2Paint.setStyle(Paint.Style.STROKE);

        resultPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        resultPaint.setColor(Color.GREEN);
        resultPaint.setStrokeWidth(10);
        resultPaint.setStyle(Paint.Style.STROKE);

        result2Paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        result2Paint.setColor(Color.MAGENTA);
        result2Paint.setStrokeWidth(10);
        result2Paint.setStyle(Paint.Style.STROKE);

        gridPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        gridPaint.setColor(Color.LTGRAY);
        gridPaint.setStrokeWidth(2);

        pointPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        pointPaint.setColor(Color.BLACK);
        pointPaint.setStyle(Paint.Style.FILL);

        helperPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        helperPaint.setColor(Color.GRAY);
        helperPaint.setStrokeWidth(4);
        helperPaint.setStyle(Paint.Style.STROKE);
        helperPaint.setPathEffect(new DashPathEffect(new float[]{10, 10}, 0));

        tempPaint = new Paint(vector1Paint);
        tempPaint.setAlpha(128);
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
        this.tempX = tx;
        this.tempY = ty;
        this.isDrawing = true;
        invalidate();
    }

    public void autoScale() {
        // Calculate max coordinate to determine scale
        float maxVal = 100f; // Minimum baseline
        maxVal = Math.max(maxVal, Math.abs(x1));
        maxVal = Math.max(maxVal, Math.abs(y1));
        maxVal = Math.max(maxVal, Math.abs(x2));
        maxVal = Math.max(maxVal, Math.abs(y2));
        
        // Potential result vectors
        float sumX = x1 + x2;
        float sumY = y1 + y2;
        float diffX = x1 - x2;
        float diffY = y1 - y2;
        
        maxVal = Math.max(maxVal, Math.abs(sumX));
        maxVal = Math.max(maxVal, Math.abs(sumY));
        maxVal = Math.max(maxVal, Math.abs(diffX));
        maxVal = Math.max(maxVal, Math.abs(diffY));

        // Leave some margin (20%)
        float viewSize = Math.min(getWidth(), getHeight()) / 2f;
        if (viewSize > 0) {
            canvasScale = (viewSize * 0.8f) / maxVal;
            // Clamp scale so we don't zoom in too much, but always zoom out if needed
            if (canvasScale > 1.0f) canvasScale = 1.0f;
        }
        invalidate();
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

    public void setAnimationProgress(float progress) {
        this.animationProgress = progress;
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int centerX = getWidth() / 2;
        int centerY = getHeight() / 2;

        canvas.save();
        canvas.translate(centerX, centerY);
        // Flip Y axis to match mathematical coordinates (positive Y is up)
        canvas.scale(canvasScale, -canvasScale);

        // Draw Grid
        float gridExt = 5000;
        canvas.drawLine(-gridExt, 0, gridExt, 0, gridPaint);
        canvas.drawLine(0, -gridExt, 0, gridExt, gridPaint);

        // Draw Origin Point
        canvas.drawCircle(0, 0, 10 / canvasScale, pointPaint);

        // Draw Projections
        if (showProjections) {
            drawProjections(canvas, x1, y1, vector1Paint.getColor());
            drawProjections(canvas, x2, y2, vector2Paint.getColor());
        }

        // Draw Vector 1
        drawArrow(canvas, 0, 0, x1, y1, vector1Paint);

        // Draw Vector 2
        drawArrow(canvas, 0, 0, x2, y2, vector2Paint);

        // Draw Temp Vector (live drawing)
        if (isDrawing) {
            drawArrow(canvas, 0, 0, tempX, tempY, tempPaint);
        }

        // Draw Result with animation
        if (showResult) {
            final float curRX = rx * animationProgress;
            final float curRY = ry * animationProgress;
            
            if (showConstruction) {
                if (isSubtraction) {
                    // Construction for subtraction V1 - V2 = V1 + (-V2)
                    // 1. Ghost of -V2
                    helperPaint.setPathEffect(null);
                    helperPaint.setColor(Color.argb(60, 255, 0, 0));
                    drawArrow(canvas, 0, 0, -x2, -y2, helperPaint);

                    // 2. Parallelogram sides
                    helperPaint.setPathEffect(new DashPathEffect(new float[]{10, 10}, 0));
                    helperPaint.setColor(Color.argb(200, 0, 0, 255)); // Faded blue
                    canvas.drawLine(-x2, -y2, curRX, curRY, helperPaint);
                    helperPaint.setColor(Color.argb(200, 255, 0, 0)); // Faded red
                    canvas.drawLine(x1, y1, curRX, curRY, helperPaint);
                } else {
                    // Addition
                    helperPaint.setPathEffect(new DashPathEffect(new float[]{10, 10}, 0));
                    helperPaint.setColor(vector2Paint.getColor());
                    canvas.drawLine(x1, y1, curRX, curRY, helperPaint);
                    helperPaint.setColor(vector1Paint.getColor());
                    canvas.drawLine(x2, y2, curRX, curRY, helperPaint);
                }
            }
            
            drawArrow(canvas, 0, 0, curRX, curRY, resultPaint);
            
            if (showProjections) {
                drawProjections(canvas, curRX, curRY, resultPaint.getColor());
            }
        }

        if (showResult2) {
            float curRX2 = rx2 * animationProgress;
            float curRY2 = ry2 * animationProgress;

            if (showConstruction) {
                // Summary always shows both, so we use the specific subtraction logic for Result 2
                helperPaint.setColor(Color.argb(255, 200, 0, 0)); 
                canvas.drawLine(x1, y1, curRX2, curRY2, helperPaint);
                helperPaint.setColor(vector1Paint.getColor());
                canvas.drawLine(-x2, -y2, curRX2, curRY2, helperPaint);
            }

            drawArrow(canvas, 0, 0, curRX2, curRY2, result2Paint);

            if (showProjections) {
                drawProjections(canvas, curRX2, curRY2, result2Paint.getColor());
            }
        }
        canvas.restore();
    }

    private void drawProjections(Canvas canvas, float x, float y, int color) {
        helperPaint.setColor(color);
        canvas.drawLine(x, y, x, 0, helperPaint);
        canvas.drawLine(x, y, 0, y, helperPaint);
    }

    private void drawArrow(Canvas canvas, float fromX, float fromY, float toX, float toY, Paint paint) {
        canvas.drawLine(fromX, fromY, toX, toY, paint);

        // Arrow head
        float angle = (float) Math.atan2(toY - fromY, toX - fromX);
        float arrowSize = 30 / canvasScale;
        if (arrowSize < 10) arrowSize = 10;
        
        Path path = new Path();
        path.moveTo(toX, toY);
        path.lineTo((float) (toX - arrowSize * Math.cos(angle - Math.PI / 6)),
                (float) (toY - arrowSize * Math.sin(angle - Math.PI / 6)));
        path.lineTo((float) (toX - arrowSize * Math.cos(angle + Math.PI / 6)),
                (float) (toY - arrowSize * Math.sin(angle + Math.PI / 6)));
        path.close();
        
        Paint fillPaint = new Paint(paint);
        fillPaint.setStyle(Paint.Style.FILL);
        canvas.drawPath(path, fillPaint);
    }
}
