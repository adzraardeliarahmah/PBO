package pert08;

class fruitz{
    String nama;
    void tampilkanDt(){
        System.out.println("    DAFTAR BUAH     ");
        System.out.println("Nama Buah   : "+nama);
    }
}
class DURIAN extends fruitz{
    int harga;
    int stok;
    void detailDURIAN(){
        System.out.println("Harga Buah  : "+harga);
        System.out.println("Stok        : "+stok);
    }
}
class DUKU extends fruitz{
    int harga;
    int stok;
    void detailDUKU(){
        System.out.println("Harga       : "+harga);
        System.out.println("Stok        : "+stok+" Karung");
    }
}
public class latFruitz {
    public static void main (String[]args){
        DURIAN dr = new DURIAN();
        dr.nama = "Durian";
        dr.harga = 100000;
        dr.stok = 15;
        dr.tampilkanDt();
        dr.detailDURIAN();

        DUKU dk = new DUKU();
        dk.nama = "DUKU";
        dk.harga = 20000;
        dk.stok = 2;//karung
        dk.tampilkanDt();
        dk.detailDUKU();

    }
}
