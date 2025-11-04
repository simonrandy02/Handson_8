public class Square extends Rectangle {
    // Constructor - hanya butuh sisi
    public Square(String warna, double sisi) {
        super(warna, sisi, sisi); // Panggil constructor Rectangle dengan panjang = lebar = sisi
        this.nama = "Square"; // Ubah nama agar tidak tertulis "Rectangle"
    }

    // Setter untuk sisi (pastikan tetap persegi)
    public void setSisi(double sisi) {
        this.panjang = sisi;
        this.lebar = sisi;
    }

    // Override displayInfo untuk tampil beda
    @Override
    public void displayInfo() {
        System.out.println("=== Info Shape ===");
        System.out.println("Nama: " + nama);
        System.out.println("Warna: " + warna);
        System.out.println("Sisi: " + panjang);
        System.out.println("Luas: " + hitungLuas());
        System.out.println("Keliling: " + hitungKeliling());
    }
}
