public class Motor2 {
    // attribute
    private String warna;
    private String merk;
    // constructor
    public Motor2(String warna, String merk) {
        this.warna = warna;
        this.merk = merk;
    }
    // metode
    public void setWarna(String warna) {
        this.warna = warna;
    }
    public void setMerk(String merk) {
        this.merk = merk;
    }
    public void tampilkaninfo() {
        System.out.println("Warna: " + warna);
        System.out.println("Merk: " + merk);
    }
}
