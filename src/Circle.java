public class Circle extends Shape {
    // Properties
    private double radius;
    private static final double PI = 3.14159;

    // Constructor
    public Circle(String warna, double radius) {
        super(); // Memanggil constructor superclass
        this.radius = radius;
    }

    public Circle(int i) {
        super();
    }
    // Override hitungLuas
    @Override
    public double hitungLuas() {
        return PI * radius * radius;
    }

    // Override hitungKeliling
    @Override
    public double hitungKeliling() {
        return 2 * PI * radius;
    }

    // Override scale
    @Override
    public void scale(double factor) {
        radius *= factor;
    }

    // Getter
    public double getRadius() {
        return radius;
    }
}
