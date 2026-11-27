package sistemRental;
public class mobil {
    private String merk;
    private String nama;
    private int harga;
    private boolean tersedia;
    private int asuransi;

    public mobil(String merk, String nama, int harga) {
        this.merk = merk;
        this.nama = nama;
        this.harga = harga;
        this.tersedia = true;
        this.asuransi = 0;
    }
    public String getMerk() {
        return merk;
    }
    public String getNama() {
        return nama;
    }
    public int getHarga() {
        return harga;
    }
    public boolean getTersedia() {
        return tersedia;
    }
    public int getAsuransi() {
        return asuransi;
    }
    public void setTersedia(boolean tersedia) {
        this.tersedia = tersedia;
    }
    public void setAsuransi(int asuransi) {
        this.asuransi = asuransi;
    }
}