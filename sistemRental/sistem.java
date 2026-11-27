package sistemRental;
import java.util.Scanner;
public class sistem {
    public static void main(String[] args){
        Scanner rntl = new Scanner(System.in);

        mobil mobil1 = new mobil("TOYOTA","AVANZA",200000);
        mobil mobil2 = new mobil("HONDA", "BRIO",150000);

        rental dataRental = new rental();
        kembali pengembalian = new kembali();
        int menu;

        do{
            System.out.println("    SISTEM RENTAL MOBIL ");
            System.out.println("1. Daftar Mobil \n2. Rental Mobil \n3.Pengembalian Mobil \n4. Keluar");
            System.out.print("Pilih Menu : ");
            menu = rntl.nextInt();
            rntl.nextLine();

            switch(menu){
                case 1 : 
                    dataRental.tampildaftarMobil(mobil1, mobil2);
                    break;
                case 2 :
                    dataRental.prosesRental(rntl, mobil1, mobil2);
                    break;
                case 3 :
                    pengembalian.PengembalianRental(rntl, mobil1, mobil2);
                    break;
                case 4 :
                    System.out.println("KELUAR!!!");
                    break;
            }
        }while(menu!=4);
        rntl.close();
    }
    
}
