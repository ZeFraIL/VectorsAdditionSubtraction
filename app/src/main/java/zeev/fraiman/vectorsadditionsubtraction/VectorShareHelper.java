package zeev.fraiman.vectorsadditionsubtraction;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.content.FileProvider;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Exports and shares vector charts (PNG via FileProvider), formatted math reports,
 * and full calculation history (UTF-8 CSV via FileProvider) without requiring storage permissions.
 * All file I/O and PNG compression run on a background worker thread.
 */
public final class VectorShareHelper {

    private static final String SHARED_DIR_NAME = "shared_vectors";
    private static final ExecutorService IO_EXECUTOR = Executors.newSingleThreadExecutor();

    private VectorShareHelper() {
    }

    public static void shareCanvasSnapshot(
            @NonNull Context context,
            @NonNull View canvasView,
            float x1, float y1,
            float x2, float y2
    ) {
        int width = canvasView.getWidth();
        int height = canvasView.getHeight();
        if (width <= 0 || height <= 0) {
            Toast.makeText(context, R.string.err_share_failed, Toast.LENGTH_SHORT).show();
            return;
        }

        // Render the view on the UI thread
        final Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        canvasView.draw(canvas);

        final Context appContext = context.getApplicationContext();
        final String report = buildSummaryReport(context, x1, y1, x2, y2);
        final String chooserTitle = context.getString(R.string.share_chooser_title);

        final Handler mainHandler = new Handler(Looper.getMainLooper());
        IO_EXECUTOR.execute(() -> {
            Uri uri = writeBitmapToCache(appContext, bitmap);
            mainHandler.post(() -> {
                if (uri == null) {
                    Toast.makeText(appContext, R.string.err_share_failed, Toast.LENGTH_SHORT).show();
                    return;
                }
                Intent shareIntent = new Intent(Intent.ACTION_SEND);
                shareIntent.setType("image/png");
                shareIntent.putExtra(Intent.EXTRA_STREAM, uri);
                shareIntent.putExtra(Intent.EXTRA_TEXT, report);
                shareIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);

                Intent chooser = Intent.createChooser(shareIntent, chooserTitle);
                chooser.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                appContext.startActivity(chooser);
            });
        });
    }

    private static Uri writeBitmapToCache(@NonNull Context appContext, @NonNull Bitmap bitmap) {
        try {
            File sharedDir = new File(appContext.getCacheDir(), SHARED_DIR_NAME);
            if (!sharedDir.exists() && !sharedDir.mkdirs()) {
                return null;
            }
            File imageFile = new File(sharedDir, "vector_master_chart.png");
            try (FileOutputStream fos = new FileOutputStream(imageFile)) {
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, fos);
                fos.flush();
            }
            return FileProvider.getUriForFile(
                    appContext,
                    appContext.getPackageName() + ".fileprovider",
                    imageFile
            );
        } catch (IOException e) {
            return null;
        } finally {
            bitmap.recycle();
        }
    }

    public static void shareRecordText(@NonNull Context context, @NonNull VectorRecord record) {
        boolean isSubtraction = "Subtraction".equalsIgnoreCase(record.getOperation());
        String opTitle = context.getString(
                isSubtraction ? R.string.title_vector_subtraction : R.string.title_vector_addition);
        double angleDeg = VectorMath.angleBetweenDegrees(
                record.getX1(), record.getY1(), record.getX2(), record.getY2());
        double dot = VectorMath.dotProduct(
                record.getX1(), record.getY1(), record.getX2(), record.getY2());

        String text = String.format(Locale.US,
                "%s — %s\n"
                        + "v₁ = (%.1f, %.1f)\n"
                        + "v₂ = (%.1f, %.1f)\n"
                        + "%s = (%.1f, %.1f)  |  Length: %.2f\n"
                        + "θ = %.1f°  |  v₁·v₂ = %.2f",
                context.getString(R.string.app_name),
                opTitle,
                record.getX1(), record.getY1(),
                record.getX2(), record.getY2(),
                isSubtraction ? "D = v₁ − v₂" : "R = v₁ + v₂",
                record.getResultX(), record.getResultY(),
                record.getLength(),
                angleDeg,
                dot
        );

        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, text);

        context.startActivity(Intent.createChooser(
                shareIntent,
                context.getString(R.string.share_chooser_title)
        ));
    }

    public static void exportHistoryCsv(@NonNull Context context, @NonNull List<VectorRecord> records) {
        if (records.isEmpty()) {
            Toast.makeText(context, R.string.msg_no_records, Toast.LENGTH_SHORT).show();
            return;
        }

        final Context appContext = context.getApplicationContext();
        final List<VectorRecord> snapshot = new ArrayList<>(records);
        final String chooserTitle = context.getString(R.string.export_chooser_title);

        final Handler mainHandler = new Handler(Looper.getMainLooper());
        IO_EXECUTOR.execute(() -> {
            Uri uri = writeCsvToCache(appContext, snapshot);
            mainHandler.post(() -> {
                if (uri == null) {
                    Toast.makeText(appContext, R.string.err_share_failed, Toast.LENGTH_SHORT).show();
                    return;
                }
                Intent exportIntent = new Intent(Intent.ACTION_SEND);
                exportIntent.setType("text/csv");
                exportIntent.putExtra(Intent.EXTRA_STREAM, uri);
                exportIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);

                Intent chooser = Intent.createChooser(exportIntent, chooserTitle);
                chooser.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                appContext.startActivity(chooser);
            });
        });
    }

    private static Uri writeCsvToCache(@NonNull Context appContext, @NonNull List<VectorRecord> records) {
        try {
            File sharedDir = new File(appContext.getCacheDir(), SHARED_DIR_NAME);
            if (!sharedDir.exists() && !sharedDir.mkdirs()) {
                return null;
            }
            File csvFile = new File(sharedDir, "vector_history.csv");
            String csvContent = "\uFEFF" + buildCsvContent(records);
            try (FileOutputStream fos = new FileOutputStream(csvFile)) {
                fos.write(csvContent.getBytes(StandardCharsets.UTF_8));
                fos.flush();
            }
            return FileProvider.getUriForFile(
                    appContext,
                    appContext.getPackageName() + ".fileprovider",
                    csvFile
            );
        } catch (IOException e) {
            return null;
        }
    }

    @NonNull
    public static String buildCsvContent(@NonNull List<VectorRecord> records) {
        StringBuilder sb = new StringBuilder();
        sb.append("id,operation,x1,y1,x2,y2,result_x,result_y,length,angle_deg,dot_product\n");
        for (VectorRecord r : records) {
            double angle = VectorMath.angleBetweenDegrees(r.getX1(), r.getY1(), r.getX2(), r.getY2());
            double dot = VectorMath.dotProduct(r.getX1(), r.getY1(), r.getX2(), r.getY2());
            String safeOp = r.getOperation() == null ? "" : r.getOperation().replace(",", "");
            sb.append(String.format(Locale.US,
                    "%d,%s,%.2f,%.2f,%.2f,%.2f,%.2f,%.2f,%.3f,%.2f,%.2f\n",
                    r.getId(), safeOp,
                    r.getX1(), r.getY1(),
                    r.getX2(), r.getY2(),
                    r.getResultX(), r.getResultY(),
                    r.getLength(), angle, dot
            ));
        }
        return sb.toString();
    }

    @NonNull
    private static String buildSummaryReport(
            @NonNull Context context,
            float x1, float y1,
            float x2, float y2
    ) {
        float sumX = x1 + x2;
        float sumY = y1 + y2;
        float diffX = x1 - x2;
        float diffY = y1 - y2;
        double sumLen = VectorMath.magnitude(sumX, sumY);
        double diffLen = VectorMath.magnitude(diffX, diffY);
        double angleDeg = VectorMath.angleBetweenDegrees(x1, y1, x2, y2);
        double dot = VectorMath.dotProduct(x1, y1, x2, y2);
        double area = VectorMath.parallelogramArea(x1, y1, x2, y2);

        return String.format(Locale.US,
                "%s\n"
                        + "v₁ = (%.1f, %.1f)\n"
                        + "v₂ = (%.1f, %.1f)\n"
                        + "R = v₁ + v₂ = (%.1f, %.1f)  |R| = %.2f\n"
                        + "D = v₁ − v₂ = (%.1f, %.1f)  |D| = %.2f\n"
                        + "θ = %.1f°  |  v₁·v₂ = %.2f  |  |v₁×v₂| = %.2f",
                context.getString(R.string.app_name),
                x1, y1, x2, y2,
                sumX, sumY, sumLen,
                diffX, diffY, diffLen,
                angleDeg, dot, area
        );
    }
}
