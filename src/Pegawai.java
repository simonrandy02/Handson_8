public class Pegawai {
    // Properties
    protected String nip;
    protected String nama;
    protected String jurusan;

    // Constructor
    public Pegawai(String nip, String nama, String jurusan) {
        System.out.println("Latihan1.Pegawai constructor called");
        this.nip = nip;
        this.nama = nama;
        this.jurusan = jurusan;
    }

    // Method untuk di-override
    public void displayInfo() {
        System.out.println("=== Info Latihan1.Pegawai ===");
        System.out.println("NIP: " + nip);
        System.out.println("Nama: " + nama);
        System.out.println("Jurusan: " + jurusan);
    }

    // Method clone dengan return type Latihan1.Pegawai
    public Pegawai clone() {
        return new Pegawai(this.nip, this.nama, this.jurusan);
    }

    // Protected method untuk ditest widening
    protected void methodProtected() {
        System.out.println("Protected method in Latihan1.Pegawai");
    }

    // Final method - tidak bisa di-override
    public final void calculateSalary() {
        System.out.println("Menghitung gaji pegawai...");
    }

    @Override
    public String toString() {
        return "Latihan1.Pegawai{" +
                "nip='" + nip + '\'' +
                ", nama='" + nama + '\'' +
                ", jurusan='" + jurusan + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Pegawai pegawai = (Pegawai) obj;
        return nip.equals(pegawai.nip);
    }
}
