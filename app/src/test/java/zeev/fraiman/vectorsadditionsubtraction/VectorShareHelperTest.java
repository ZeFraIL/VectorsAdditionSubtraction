package zeev.fraiman.vectorsadditionsubtraction;

import org.junit.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class VectorShareHelperTest {

    @Test
    public void buildCsvContentIncludesHeaderAndCalculatedMetrics() {
        List<VectorRecord> records = Arrays.asList(
                new VectorRecord(1, 3f, 4f, -4f, 3f, "Addition", -1f, 7f, Math.hypot(-1, 7)),
                new VectorRecord(2, 3f, 4f, -4f, 3f, "Subtraction", 7f, 1f, Math.hypot(7, 1))
        );

        String csv = VectorShareHelper.buildCsvContent(records);
        String[] lines = csv.trim().split("\n");

        assertEquals(3, lines.length);
        assertEquals("id,operation,x1,y1,x2,y2,result_x,result_y,length,angle_deg,dot_product", lines[0]);
        assertTrue(lines[1].startsWith("1,Addition,3.00,4.00,-4.00,3.00,-1.00,7.00,"));
        assertTrue(lines[1].endsWith(",90.00,0.00"));
        assertTrue(lines[2].startsWith("2,Subtraction,3.00,4.00,-4.00,3.00,7.00,1.00,"));
        assertTrue(lines[2].endsWith(",90.00,0.00"));
    }
}
