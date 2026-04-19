public class MahasiswaBeraksi {
    public static void main(String[] args) {
        MahasiswaBaru mahasiswa1 = new MahasiswaBaru();
        mahasiswa1.nama = "Ahmad";
        mahasiswa1.nim = "123456";
        mahasiswa1.tampilkanNama();
        mahasiswa1.tampilkanNim();
        mahasiswa1.olahraga();
        MahasiswaBaru mahasiswa2 = new MahasiswaBaru();
        mahasiswa2.nama = "Budi";
        mahasiswa2.nim = "654321";
        mahasiswa2.tampilkanNama();
        mahasiswa2.tampilkanNim();
        mahasiswa2.olahraga();
        MahasiswaBaru mahasiswa3 = new MahasiswaBaru();
        mahasiswa3.nama = "Citra";
        mahasiswa3.nim = "112233";
        mahasiswa3.tampilkanNama();
        mahasiswa3.tampilkanNim();
        mahasiswa3.olahraga();
    }
}
