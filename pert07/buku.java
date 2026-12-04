package pert07;

public class buku {
    String judul;
    String penulis;
    int tahunTerbit;

    public buku(String judul, String penulis, int tahunTerbit){
        this.judul = judul;
        this.penulis = penulis;
        this.tahunTerbit = tahunTerbit;
    }
    public void tampilkanInfo(){
        System.out.println("===  DATA BUKU  ===");
        System.out.println("Judul           : "+judul);
        System.out.println("Penulis         : "+penulis);
        System.out.println("Tahun Terbit    : "+tahunTerbit);
    }
    public static void main(String[]args){
        buku bk1 = new buku("RINTIHAN KECIL","ADZRA ARDELIA",2025);
        buku bk2 = new buku("MELEPASKAN","NADIA FADLI",2026);

        bk1.tampilkanInfo();
        bk2.tampilkanInfo();
    }
}
