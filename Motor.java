public class Motor {
    // attribute
    private String warna;
    private String merk;
    // constructor
    public Motor(String warna, String merk) {
        this.warna = warna;
        this.merk = merk;
    }
    // metode
    public void tampilkaninfo() {
        System.out.println("Warna: " + warna);
        System.out.println("Merk: " + merk);
    }
}