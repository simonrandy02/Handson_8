public class DosenProfessor extends Dosen {
    // Properties tambahan
    private String gelarProfesor;
    private int jumlahPenelitian;

    // Constructor
    public DosenProfessor(String nip, String nama, String jurusan,
                          String mataKuliah, int pengalamanMengajar,
                          String gelarProfesor) {
        // Panggil constructor dari Latihan1.Dosen (parent)
        super(nip, nama, jurusan, mataKuliah, pengalamanMengajar);
        this.gelarProfesor = gelarProfesor;
        this.jumlahPenelitian = jumlahPenelitian;
        System.out.println("Latihan1.DosenProfessor constructor called");
    }

    // Override displayInfo (chain dari Latihan1.Dosen)
    @Override
    public void displayInfo() {
        // Panggil method displayInfo() dari parent (Latihan1.Dosen)
        super.displayInfo();
        System.out.println("Gelar Profesor: " + gelarProfesor);
        System.out.println("Jumlah Penelitian: " + jumlahPenelitian);
    }
}
