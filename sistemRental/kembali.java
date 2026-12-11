package sistemRental;
import java.util.Scanner;
public class kembali extends daftarMobil {
    @Override 
    public void proses(Scanner rntl, mobil mobil1, mobil mobil2){
        
        System.out.println("    PENGEMBALIAN MOBIL   ");
        tampildaftarMobil(mobil1, mobil2);
        System.out.print("Pilih Mobil Yang Dikembalikan : ");
        int pilih = rntl.nextInt();

        if(pilih==1){
            if (mobil1.getTersedia()==false){
                System.out.println("KONDISI MOBIL :");
                System.out.println("1. MINUS \n2. NO MINUS ");
                System.out.print("Kondisi : ");
                int kondisi = rntl.nextInt();

                if(kondisi==1){
                    System.out.println("Asuransi Sebesar : "+ mobil1.getAsuransi()+" Tidak dikembalikan \n MOBIL TELAH DIKEMBALIKAN ");
                }else{
                    System.out.println("Asuransi Sebesar : "+mobil1.getAsuransi()+" Dikembalikan \n MOBIL TELAH DIKEMBALIKAN");
                }
                mobil1.setTersedia(true);
            }else{
                System.out.println("MOBIL SEDANG TIDAK DISEWA!!!");
            }
        }else if(pilih==2){
            if (mobil2.getTersedia()==false){
                System.out.println("KONDISI MOBIL :");
                System.out.println("1. MINUS \n2. NO MINUS ");
                System.out.print("Kondisi : ");
                int kondisi = rntl.nextInt();

                if(kondisi==1){
                    System.out.println("Asuransi Sebesar : "+ mobil2.getAsuransi()+" Tidak dikembalikan");
                }else{
                    System.out.println("Asuransi Sebesar : "+mobil2.getAsuransi()+" Dikembalikan ");
                }
                mobil2.setTersedia(true);
            }else{
                System.out.println("MOBIL SEDANG TIDAK DISEWA!!!");
            }
        }
    }
    
}