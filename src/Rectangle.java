public class Rectangle extends Shape {
    // Properties
    protected double panjang;
    protected double lebar;

    // Constructor
    public Rectangle(String warna, double panjang, double lebar) {
        super(); // Memanggil constructor superclass
        this.panjang = panjang;
        this.lebar = lebar;
    }

    // Override hitungLuas
    @Override
    public double hitungLuas() {
        return panjang * lebar;
    }

    // Override hitungKeliling
    @Override
    public double hitungKeliling() {
        return 2 * (panjang + lebar);
    }

    // Override scale
    @Override
    public void scale(double factor) {
        panjang *= factor;
        lebar *= factor;
    }
}
