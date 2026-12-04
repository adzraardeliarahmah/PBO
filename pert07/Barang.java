package pert07;

public class Barang {
    private String kodeBarang;
    private String namaBarang;
    private int harga;
    private int stok;

    public Barang(String kodeBarang, String namaBarang, int harga, int stok){
        this.kodeBarang = kodeBarang;
        this.namaBarang = namaBarang;
        if(harga > 0){
            this.harga = harga;
        }else{
            System.out.println("Harga Invalid!!");
        }if(stok >0){
            this.stok = stok;
        }else{
            System.out.println("Harga Invalid!!");
        }   
    }
    public String getKodeBarang(){
        return kodeBarang;
    }public String getNamaBarang(){
        return namaBarang;
    }public int getHarga(){
        return harga;
    }public int getStok(){
        return stok;
    }
    public int tambahStok(int jumlah){
        if(jumlah>0){
            stok = jumlah + stok;
            return stok;
        }else{
            System.out.println("INVALID");
            return 0;
        }
    }
    public void jualBarang(int jumlah){
        if(jumlah>0 && jumlah <= stok){
            stok = stok - jumlah;
            System.out.println("Transaksi Sukses");   
        }else{
            System.out.println("Transaksi Gagal");
        }
    }
    public int hitungTotal(int jumlah){
        return jumlah*harga;
    }
}
