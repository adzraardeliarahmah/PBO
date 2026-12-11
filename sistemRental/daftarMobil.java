package sistemRental;
import java.util.Scanner;
public class daftarMobil{
    public void tampildaftarMobil(mobil mobil1, mobil mobil2) {
        System.out.println("--------------------");
        System.out.println("    DAFTAR MOBIL    ");
        System.out.println("--------------------");
        System.out.println("    Data mobil 1    ");
        System.out.println("Merk Mobil : "+ mobil1.getMerk() + " " + mobil1.getNama());
        System.out.println("Harga Mobil : " + mobil1.getHarga());

        if (mobil1.getTersedia() == true) {
            System.out.println("TERSEDIA");
        } else {
            System.out.println("TERSEWA");
        }
        System.out.println("--------------------");
        System.out.println("    DATA MOBIL 2    ");
        System.out.println("--------------------");
        System.out.println("Merk Mobil : "+ mobil2.getMerk() + " " + mobil2.getNama());
        System.out.println("Harga Mobil : " + mobil2.getHarga());

        if (mobil2.getTersedia() == true) {
            System.out.println("TERSEDIA");
        } else {
            System.out.println("TERSEWA");
        }
    }
    
    public void proses(Scanner rntl, mobil mobil1, mobil mobil2){
        System.out.println("Proses Belum ditentukan");
    }
}