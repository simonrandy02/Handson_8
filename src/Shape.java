public class Shape {
    // Properties
    protected String nama;
    protected String warna;

    // Constructor
    public Shape() {
        this.nama = nama;
        this.warna = warna;
    }

    // Method yang akan di-override
    public double hitungLuas() {
        return 0; // default
    }

    public double hitungKeliling() {
        return 0; // default
    }

    // Method display info
    public void displayInfo() {
        System.out.println("Nama Shape  : " + nama);
        System.out.println("Warna Shape : " + warna);
        System.out.printf("Luas         : %.2f\n", hitungLuas());
        System.out.printf("Keliling     : %.2f\n", hitungKeliling());
    }

    // Method untuk scale shape
    public void scale(double factor) {
        // Akan dioverride oleh subclass
        System.out.println("Scaling tidak diterapkan untuk shape generic.");
    }
}
