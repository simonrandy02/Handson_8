public class ShapeCalculatorSystem {
    public static void main(String[] args) {
        /*
         * CHALLENGE PROJECT: Shape Calculator with Inheritance
         */

        System.out.println("=== SHAPE CALCULATOR SYSTEM ===\n");

        // ===== LATIHAN 1 =====
        Circle circle = new Circle("Merah", 7);
        Rectangle rectangle = new Rectangle("Biru", 10, 5);
        Triangle triangle = new Triangle("Kuning", 6, 8, 6, 7, 8);

        System.out.printf("Circle: Luas = %.2f, Keliling = %.2f%n", circle.hitungLuas(), circle.hitungKeliling());
        System.out.printf("Rectangle: Luas = %.2f, Keliling = %.2f%n", rectangle.hitungLuas(), rectangle.hitungKeliling());
        System.out.printf("Triangle: Luas = %.2f, Keliling = %.2f%n%n", triangle.hitungLuas(), triangle.hitungKeliling());

        // ===== LATIHAN 2 =====
        Square square = new Square("Hijau", 8);
        System.out.printf("Square: Luas = %.2f, Keliling = %.2f%n%n", square.hitungLuas(), square.hitungKeliling());

        // ===== LATIHAN 3 =====
        Shape largest = compareArea(circle, rectangle);
        if (largest == circle)
            System.out.printf("Circle memiliki area terbesar: %.2f%n%n", circle.hitungLuas());
        else
            System.out.printf("%s memiliki area terbesar: %.2f%n%n", largest.nama, largest.hitungLuas());

        // ===== LATIHAN 4 =====
        System.out.printf("Original Circle area: %.2f%n", circle.hitungLuas());
        circle.scale(2);
        System.out.printf("Scaled Circle area: %.2f%n", circle.hitungLuas());
        System.out.println("Scale factor: 2.0\n");

        // Rectangle diskalakan 0.5
        System.out.printf("Original Rectangle area: %.2f%n", rectangle.hitungLuas());
        rectangle.scale(0.5);
        System.out.printf("Scaled Rectangle area: %.2f%n", rectangle.hitungLuas());
        System.out.println("Scale factor: 0.5\n");

        // ===== LATIHAN 5 =====
        Shape[] shapes = { circle, rectangle, triangle, square };
        double totalArea = 0;
        for (Shape s : shapes) {
            totalArea += s.hitungLuas();
        }
        System.out.printf("Total area dari semua shapes: %.2f%n", totalArea);
    }

    // Method pembanding luas dua shape
    public static Shape compareArea(Shape s1, Shape s2) {
        return (s1.hitungLuas() > s2.hitungLuas()) ? s1 : s2;
    }
}
