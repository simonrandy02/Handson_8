public class Triangle extends Shape {
    // Properties
    private double base;
    private double height;
    private double sideA;
    private double sideB;
    private double sideC;

    // Constructor
    public Triangle(String kuning, int height1, int i1, int i, double base, double height) {
        super(); // Memanggil constructor dari Shape
        this.base = base;
        this.height = height;
        this.sideA = sideA;
        this.sideB = sideB;
        this.sideC = sideC;
    }

    // Override hitungLuas
    @Override
    public double hitungLuas() {
        return 0.5 * base * height;
    }

    // Override hitungKeliling
    @Override
    public double hitungKeliling() {
        return sideA + sideB + sideC;
    }

    // Override scale
    @Override
    public void scale(double factor) {
        base *= factor;
        height *= factor;
        sideA *= factor;
        sideB *= factor;
        sideC *= factor;
    }
}
