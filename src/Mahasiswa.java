public class Mahasiswa {
    // Properties
    private String nim;
    private String nama;
    private String jurusan;
    private double ipk;

    // Constructor
    public Mahasiswa(String nim, String nama, String jurusan, double ipk) {
        this.nim = nim;
        this.nama = nama;
        this.jurusan = jurusan;
        this.ipk = ipk;
    }

    // Override toString
    @Override
    public String toString() {
        return "Latihan1.Mahasiswa{" +
                "nim='" + nim + '\'' +
                ", nama='" + nama + '\'' +
                ", jurusan='" + jurusan + '\'' +
                ", ipk=" + ipk +
                '}';
    }

    // Override equals - compare by NIM
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true; // sama referensi
        if (obj == null || getClass() != obj.getClass()) return false; // bukan Latihan1.Mahasiswa
        Mahasiswa mhs = (Mahasiswa) obj;
        return nim.equals(mhs.nim); // bandingkan berdasarkan NIM
    }

    // Override hashCode (best practice dengan equals)
    @Override
    public int hashCode() {
        return nim.hashCode();
    }
}
