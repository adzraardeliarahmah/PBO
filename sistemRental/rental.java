package sistemRental;
import java.util.Scanner;
public class rental extends daftarMobil {
    private mobil mobil1;
    private mobil mobil2;
    private int asr = 25000;

    public mobil getMobil1() {
        return mobil1;
    }
    public mobil getMobil2() {
        return mobil2;
    }
    public static int totalsewa(int harga, int sewa) {
        return harga * sewa;
    }
    @Override 
    public void proses(Scanner rntl, mobil mobil1, mobil mobil2) {
        tampildaftarMobil(mobil1, mobil2);
        System.out.print("Pilih Mobil : ");
        int pilihan = rntl.nextInt();
        rntl.nextLine();
        System.out.println("--------------------");
        System.out.println("    RENTAL MOBIL    ");
        System.out.println("--------------------");
        System.out.print("Nama Penyewa    : ");
        String nama = rntl.nextLine();       

        if (pilihan == 1) {
            if (mobil1.getTersedia() == true) {
                System.out.println("Merk Mobil : "+ mobil1.getMerk() + " " + mobil1.getNama());
                System.out.println("Harga Mobil : Rp. "+ mobil1.getHarga());
                System.out.print("Lama Sewa : ");
                int sewa = rntl.nextInt();

                System.out.println("Asuransi per hari : Rp. " + asr);

                mobil1.setAsuransi(asr * sewa);
                System.out.println("Asuransi : Rp. "+ mobil1.getAsuransi());

                int hargaSewa = totalsewa(mobil1.getHarga(), sewa);

                if (sewa >= 7) {
                    double diskon = hargaSewa * 0.25;
                    System.out.println("Mendapatkan diskon : Rp. "+ diskon);

                    double hargaD = hargaSewa - diskon;

                    System.out.println("Harga Sebelum Diskon : Rp."+ hargaSewa);
                    System.out.println("Harga Sewa Setelah Diskon : Rp. "+ hargaD+ "\nTotal harga sewa : Rp. "+ (hargaD + mobil1.getAsuransi()));
                } else {
                    System.out.println("Harga Sewa : Rp. "+ hargaSewa+"\nTotal harga sewa : Rp. "+ (hargaSewa + mobil1.getAsuransi()));
                }

                mobil1.setTersedia(false);
            } else {
                System.out.println("MOBIL SEDANG DISEWA!!!");
            }

        } else if (pilihan == 2) {
            if (mobil2.getTersedia() == true) {
                System.out.println("Merk Mobil : "+ mobil2.getMerk() + " " + mobil2.getNama());
                System.out.println("Harga Mobil : Rp. "+ mobil2.getHarga());
                System.out.print("Lama Sewa : ");
                int sewa = rntl.nextInt();

                System.out.println("Asuransi per hari : Rp. " + asr);

                mobil2.setAsuransi(asr * sewa);
                System.out.println("Asuransi : Rp. "+ mobil2.getAsuransi());

                int hargaSewa = totalsewa(mobil2.getHarga(), sewa);

                if (sewa >= 7) {
                    double diskon = hargaSewa * 0.25;
                    System.out.println("Mendapatkan diskon : Rp."+ diskon);
                    double hargaD = hargaSewa - diskon;
                    System.out.println("Harga Sebelum Diskon : Rp."+ hargaSewa);
                    System.out.println("Total Harga Sewa Setelah Diskon : Rp. "+ hargaD+ "\n Total Harga Sewa : Rp. "+ (hargaD + mobil2.getAsuransi()));
                } else {
                    System.out.println("Harga Sewa : Rp. "+ hargaSewa+ "\nTotal harga sewa : Rp. "+ (hargaSewa + mobil2.getAsuransi()));
                }

                mobil2.setTersedia(false);
            } else {
                System.out.println("MOBIL SEDANG DISEWA!!!");
            }

        } else {
            System.out.println("MOBIL TIDAK VALID!!!");
        }

    }
}
