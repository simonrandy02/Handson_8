public class Dosen extends Pegawai {
    // Properties tambahan
    private String mataKuliah;
    private int pengalamanMengajar;

    // Constructor
    public Dosen(String nip, String nama, String jurusan,
                 String mataKuliah, int pengalamanMengajar) {
        super(nip, nama, jurusan); // panggil constructor Latihan1.Pegawai
        this.mataKuliah = mataKuliah;
        this.pengalamanMengajar = pengalamanMengajar;
        System.out.println("Latihan1.Dosen constructor called");
    }

    // Override displayInfo
    @Override
    public void displayInfo() {
        // panggil method parent (opsional jika mau menampilkan info pegawai dulu)
        super.displayInfo();
        System.out.println("Mata Kuliah: " + mataKuliah);
        System.out.println("Pengalaman: " + pengalamanMengajar + " tahun");
    }

    // Override clone dengan covariant return type
    @Override
    public Dosen clone() {
        // Mengembalikan objek baru dengan data yang sama
        return new Dosen(this.nip, this.nama, this.jurusan, this.mataKuliah, this.pengalamanMengajar);
    }

    // Override dengan widening access
    @Override
    public void methodProtected() {
        // widening dari protected -> public (VALID)
        System.out.println("Protected method in Latihan1.Dosen (now public)");
    }
}
