package zeev.fraiman.vectorsadditionsubtraction;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class VectorMathTest {

    private static final double DELTA = 1e-4;

    @Test
    public void magnitudeAndUnitVector() {
        assertEquals(5.0, VectorMath.magnitude(3f, 4f), DELTA);
        double[] u = VectorMath.unitVector(3f, 4f);
        assertEquals(0.6, u[0], DELTA);
        assertEquals(0.8, u[1], DELTA);

        double[] zeroU = VectorMath.unitVector(0f, 0f);
        assertEquals(0.0, zeroU[0], DELTA);
        assertEquals(0.0, zeroU[1], DELTA);
    }

    @Test
    public void polarAnglesAcrossQuadrants() {
        assertEquals(0.0, VectorMath.polarAngleDegrees(5f, 0f), DELTA);
        assertEquals(45.0, VectorMath.polarAngleDegrees(4f, 4f), DELTA);
        assertEquals(90.0, VectorMath.polarAngleDegrees(0f, 3f), DELTA);
        assertEquals(135.0, VectorMath.polarAngleDegrees(-2f, 2f), DELTA);
        assertEquals(180.0, VectorMath.polarAngleDegrees(-5f, 0f), DELTA);
        assertEquals(225.0, VectorMath.polarAngleDegrees(-3f, -3f), DELTA);
        assertEquals(270.0, VectorMath.polarAngleDegrees(0f, -7f), DELTA);
        assertEquals(315.0, VectorMath.polarAngleDegrees(6f, -6f), DELTA);
    }

    @Test
    public void orthogonalVectorsDetected() {
        assertEquals(0.0, VectorMath.dotProduct(3f, 4f, -4f, 3f), DELTA);
        assertEquals(90.0, VectorMath.angleBetweenDegrees(3f, 4f, -4f, 3f), DELTA);
        assertEquals(25.0, VectorMath.parallelogramArea(3f, 4f, -4f, 3f), DELTA);
        assertTrue(VectorMath.isOrthogonal(3f, 4f, -4f, 3f));
        assertFalse(VectorMath.isCollinear(3f, 4f, -4f, 3f));
        assertEquals(VectorMath.Relation.ORTHOGONAL, VectorMath.classifyRelation(3f, 4f, -4f, 3f));
    }

    @Test
    public void collinearVectorsDetected() {
        assertEquals(0.0, VectorMath.angleBetweenDegrees(2f, 4f, 5f, 10f), DELTA);
        assertEquals(VectorMath.Relation.COLLINEAR_SAME, VectorMath.classifyRelation(2f, 4f, 5f, 10f));
        assertTrue(VectorMath.isCollinear(2f, 4f, 5f, 10f));

        assertEquals(180.0, VectorMath.angleBetweenDegrees(2f, 4f, -1f, -2f), DELTA);
        assertEquals(VectorMath.Relation.COLLINEAR_OPPOSITE, VectorMath.classifyRelation(2f, 4f, -1f, -2f));
        assertTrue(VectorMath.isCollinear(2f, 4f, -1f, -2f));
    }

    @Test
    public void acuteObtuseAndProjection() {
        assertEquals(45.0, VectorMath.angleBetweenDegrees(1f, 0f, 1f, 1f), DELTA);
        assertEquals(VectorMath.Relation.ACUTE, VectorMath.classifyRelation(1f, 0f, 1f, 1f));

        assertEquals(135.0, VectorMath.angleBetweenDegrees(1f, 0f, -1f, 1f), DELTA);
        assertEquals(VectorMath.Relation.OBTUSE, VectorMath.classifyRelation(1f, 0f, -1f, 1f));

        // Projection of (3, 4) onto (1, 0) is 3
        assertEquals(3.0, VectorMath.scalarProjectionV1OnV2(3f, 4f, 5f, 0f), DELTA);
        assertEquals(VectorMath.Relation.UNDEFINED, VectorMath.classifyRelation(0f, 0f, 3f, 4f));
    }
}
