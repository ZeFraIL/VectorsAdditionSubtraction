package zeev.fraiman.vectorsadditionsubtraction;

public class VectorRecord {
    private int id;
    private float x1, y1, x2, y2;
    private String operation; // "Addition" or "Subtraction"
    private float resultX, resultY;
    private double length;

    public VectorRecord(int id, float x1, float y1, float x2, float y2, String operation, float resultX, float resultY, double length) {
        this.id = id;
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
        this.operation = operation;
        this.resultX = resultX;
        this.resultY = resultY;
        this.length = length;
    }

    // Getters
    public int getId() { return id; }
    public float getX1() { return x1; }
    public float getY1() { return y1; }
    public float getX2() { return x2; }
    public float getY2() { return y2; }
    public String getOperation() { return operation; }
    public float getResultX() { return resultX; }
    public float getResultY() { return resultY; }
    public double getLength() { return length; }
}
