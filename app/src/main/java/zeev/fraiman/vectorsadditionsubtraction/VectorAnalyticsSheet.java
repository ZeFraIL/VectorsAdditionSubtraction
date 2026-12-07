package zeev.fraiman.vectorsadditionsubtraction;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;

import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.button.MaterialButton;

import java.util.Locale;

/**
 * Reusable Material 3 Bottom Sheet displaying full vector analytics:
 * angle between vectors (degrees & radians), relation classification badge,
 * dot product, parallelogram area (2D cross product), scalar projection,
 * polar form, and unit vectors.
 */
public final class VectorAnalyticsSheet {

    private VectorAnalyticsSheet() {
    }

    public static void show(@NonNull Context context, float x1, float y1, float x2, float y2) {
        BottomSheetDialog dialog = new BottomSheetDialog(context);
        View sheetView = LayoutInflater.from(context).inflate(R.layout.sheet_vector_analytics, null);
        dialog.setContentView(sheetView);

        TextView tvRelationBadge = sheetView.findViewById(R.id.tvRelationBadge);
        TextView tvAngleValue = sheetView.findViewById(R.id.tvAngleValue);
        TextView tvCosFormula = sheetView.findViewById(R.id.tvCosFormula);
        TextView tvDotProduct = sheetView.findViewById(R.id.tvDotProduct);
        TextView tvAreaValue = sheetView.findViewById(R.id.tvAreaValue);
        TextView tvProjectionValue = sheetView.findViewById(R.id.tvProjectionValue);
        TextView tvPolarV1 = sheetView.findViewById(R.id.tvPolarV1);
        TextView tvPolarV2 = sheetView.findViewById(R.id.tvPolarV2);
        TextView tvPolarSum = sheetView.findViewById(R.id.tvPolarSum);
        TextView tvPolarDiff = sheetView.findViewById(R.id.tvPolarDiff);
        MaterialButton btnClose = sheetView.findViewById(R.id.btnCloseAnalytics);

        VectorMath.Relation relation = VectorMath.classifyRelation(x1, y1, x2, y2);
        applyRelationBadge(context, tvRelationBadge, relation);

        double angleDeg = VectorMath.angleBetweenDegrees(x1, y1, x2, y2);
        double angleRad = VectorMath.angleBetweenRadians(x1, y1, x2, y2);
        double dot = VectorMath.dotProduct(x1, y1, x2, y2);
        double area = VectorMath.parallelogramArea(x1, y1, x2, y2);
        double proj = VectorMath.scalarProjectionV1OnV2(x1, y1, x2, y2);

        double len1 = VectorMath.magnitude(x1, y1);
        double len2 = VectorMath.magnitude(x2, y2);
        double cosTheta = (len1 > VectorMath.EPSILON && len2 > VectorMath.EPSILON)
                ? Math.max(-1.0, Math.min(1.0, dot / (len1 * len2)))
                : 0.0;

        tvAngleValue.setText(context.getString(R.string.angle_deg_rad_format, angleDeg, angleRad));
        tvCosFormula.setText(String.format(Locale.US, "cos θ = (v₁·v₂) / (|v₁|·|v₂|) = %.3f", cosTheta));
        tvDotProduct.setText(String.format(Locale.US, "%.2f", dot));
        tvAreaValue.setText(String.format(Locale.US, "%.2f", area));
        tvProjectionValue.setText(String.format(Locale.US, "%.2f", proj));

        tvPolarV1.setText(formatVectorPolarWithUnit("v₁", "û₁", x1, y1));
        tvPolarV2.setText(formatVectorPolarWithUnit("v₂", "û₂", x2, y2));
        tvPolarSum.setText(formatVectorPolar("R", x1 + x2, y1 + y2));
        tvPolarDiff.setText(formatVectorPolar("D", x1 - x2, y1 - y2));

        btnClose.setOnClickListener(v -> dialog.dismiss());
        dialog.show();
    }

    public static void applyRelationBadge(
            @NonNull Context context,
            @NonNull TextView badgeView,
            @NonNull VectorMath.Relation relation
    ) {
        int textRes;
        int bgColorRes;
        int textColorRes;

        switch (relation) {
            case ORTHOGONAL:
                textRes = R.string.relation_orthogonal;
                bgColorRes = R.color.vector_sum_tint;
                textColorRes = R.color.vector_sum_color;
                break;
            case COLLINEAR_SAME:
                textRes = R.string.relation_collinear_same;
                bgColorRes = R.color.edtech_secondary_container;
                textColorRes = R.color.edtech_on_secondary_container;
                break;
            case COLLINEAR_OPPOSITE:
                textRes = R.string.relation_collinear_opposite;
                bgColorRes = R.color.vector_diff_tint;
                textColorRes = R.color.vector_diff_color;
                break;
            case OBTUSE:
                textRes = R.string.relation_obtuse;
                bgColorRes = R.color.edtech_tertiary_container;
                textColorRes = R.color.edtech_on_tertiary_container;
                break;
            case ACUTE:
            default:
                textRes = R.string.relation_acute;
                bgColorRes = R.color.edtech_primary_container;
                textColorRes = R.color.edtech_on_primary_container;
                break;
        }

        badgeView.setText(textRes);
        badgeView.setBackgroundTintList(ColorStateList.valueOf(
                ContextCompat.getColor(context, bgColorRes)));
        badgeView.setTextColor(ContextCompat.getColor(context, textColorRes));
    }

    private static String formatVectorPolarWithUnit(String label, String unitLabel, float x, float y) {
        double len = VectorMath.magnitude(x, y);
        double deg = VectorMath.polarAngleDegrees(x, y);
        double rad = VectorMath.polarAngleRadians(x, y);
        double[] u = VectorMath.unitVector(x, y);
        return String.format(Locale.US,
                "%s = (%.1f, %.1f)  |v| = %.2f ∠ %.1f° (%.2f rad)\n%s = (%.2f, %.2f)",
                label, x, y, len, deg, rad, unitLabel, u[0], u[1]);
    }

    private static String formatVectorPolar(String label, float x, float y) {
        double len = VectorMath.magnitude(x, y);
        double deg = VectorMath.polarAngleDegrees(x, y);
        double rad = VectorMath.polarAngleRadians(x, y);
        return String.format(Locale.US,
                "%s = (%.1f, %.1f)  |v| = %.2f ∠ %.1f° (%.2f rad)",
                label, x, y, len, deg, rad);
    }
}
