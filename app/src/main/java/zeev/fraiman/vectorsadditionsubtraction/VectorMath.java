package zeev.fraiman.vectorsadditionsubtraction;

import androidx.annotation.NonNull;

/**
 * Pure mathematical utilities for 2D vector analysis: magnitudes, polar angles,
 * dot product, 2D determinant (parallelogram area), scalar projection, unit vectors,
 * angle between vectors, and geometric relation classification.
 */
public final class VectorMath {

    public static final double EPSILON = 1e-4;
    public static final double ANGLE_TOLERANCE_DEG = 0.75;

    public enum Relation {
        UNDEFINED,
        ORTHOGONAL,
        COLLINEAR_SAME,
        COLLINEAR_OPPOSITE,
        ACUTE,
        OBTUSE
    }

    private VectorMath() {
    }

    public static double magnitude(float x, float y) {
        return Math.hypot(x, y);
    }

    /**
     * Counter-clockwise polar angle from the positive X-axis in degrees within [0, 360).
     */
    public static double polarAngleDegrees(float x, float y) {
        if (magnitude(x, y) < EPSILON) {
            return 0.0;
        }
        double deg = Math.toDegrees(Math.atan2(y, x));
        if (deg < 0.0) {
            deg += 360.0;
        }
        if (Math.abs(deg - 360.0) < 1e-6) {
            deg = 0.0;
        }
        return deg;
    }

    /**
     * Counter-clockwise polar angle from the positive X-axis in radians within [0, 2*PI).
     */
    public static double polarAngleRadians(float x, float y) {
        return Math.toRadians(polarAngleDegrees(x, y));
    }

    public static double dotProduct(float x1, float y1, float x2, float y2) {
        return (double) x1 * x2 + (double) y1 * y2;
    }

    /**
     * Signed 2D cross product (determinant): x1 * y2 - y1 * x2.
     */
    public static double crossProduct2D(float x1, float y1, float x2, float y2) {
        return (double) x1 * y2 - (double) y1 * x2;
    }

    /**
     * Area of the parallelogram spanned by v1 and v2: |x1 * y2 - y1 * x2|.
     */
    public static double parallelogramArea(float x1, float y1, float x2, float y2) {
        return Math.abs(crossProduct2D(x1, y1, x2, y2));
    }

    /**
     * Angle between v1 and v2 in radians within [0, PI].
     * Uses atan2(|cross|, dot) for numerical stability near 0 and PI.
     */
    public static double angleBetweenRadians(float x1, float y1, float x2, float y2) {
        if (magnitude(x1, y1) < EPSILON || magnitude(x2, y2) < EPSILON) {
            return 0.0;
        }
        double dot = dotProduct(x1, y1, x2, y2);
        double crossAbs = Math.abs(crossProduct2D(x1, y1, x2, y2));
        return Math.atan2(crossAbs, dot);
    }

    /**
     * Angle between v1 and v2 in degrees within [0, 180].
     */
    public static double angleBetweenDegrees(float x1, float y1, float x2, float y2) {
        return Math.toDegrees(angleBetweenRadians(x1, y1, x2, y2));
    }

    /**
     * Signed scalar projection of v1 onto v2: (v1 · v2) / |v2|.
     */
    public static double scalarProjectionV1OnV2(float x1, float y1, float x2, float y2) {
        double len2 = magnitude(x2, y2);
        if (len2 < EPSILON) {
            return 0.0;
        }
        return dotProduct(x1, y1, x2, y2) / len2;
    }

    /**
     * Unit vector in the direction of (x, y), or {0, 0} if zero vector.
     */
    @NonNull
    public static double[] unitVector(float x, float y) {
        double len = magnitude(x, y);
        if (len < EPSILON) {
            return new double[]{0.0, 0.0};
        }
        return new double[]{x / len, y / len};
    }

    @NonNull
    public static Relation classifyRelation(float x1, float y1, float x2, float y2) {
        if (magnitude(x1, y1) < EPSILON || magnitude(x2, y2) < EPSILON) {
            return Relation.UNDEFINED;
        }
        double deg = angleBetweenDegrees(x1, y1, x2, y2);
        if (deg <= ANGLE_TOLERANCE_DEG) {
            return Relation.COLLINEAR_SAME;
        }
        if (Math.abs(180.0 - deg) <= ANGLE_TOLERANCE_DEG) {
            return Relation.COLLINEAR_OPPOSITE;
        }
        if (Math.abs(90.0 - deg) <= ANGLE_TOLERANCE_DEG) {
            return Relation.ORTHOGONAL;
        }
        return deg < 90.0 ? Relation.ACUTE : Relation.OBTUSE;
    }

    public static boolean isOrthogonal(float x1, float y1, float x2, float y2) {
        return classifyRelation(x1, y1, x2, y2) == Relation.ORTHOGONAL;
    }

    public static boolean isCollinear(float x1, float y1, float x2, float y2) {
        Relation rel = classifyRelation(x1, y1, x2, y2);
        return rel == Relation.COLLINEAR_SAME || rel == Relation.COLLINEAR_OPPOSITE;
    }
}
