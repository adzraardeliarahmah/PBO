package pert10;
import java.util.Scanner;
public class main {
    public static void main (String[] args){
        Scanner hwn = new Scanner(System.in);

        
        System.out.print("Masukkan nama hewan kucing : ");
        String hwn1= hwn.nextLine();
        System.out.print("Masukkan jumlah kaki : ");
        int kki1= hwn.nextInt();
        hewan kakiKucing = new kucing(hwn1,kki1);
        hwn.nextLine();

        System.out.print("Masukkan nama hewan Anjing : ");
        String hwn2= hwn.nextLine();
        System.out.print("Masukkan jumlah kaki Anjing: ");
        int kki2= hwn.nextInt();
        hewan kakiAnjing = new anjing(hwn2,kki2);
        hwn.nextLine();

        System.out.print("Masukkan nama hewan Kelinci : ");
        String hwn4= hwn.nextLine();
        System.out.print("Masukkan jumlah kaki : ");
        int kki4= hwn.nextInt();
        hewan kakiKelinci = new kelinci(hwn4,kki4);
        hwn.nextLine();

        System.out.print("Masukkan nama hewan Ayam : ");
        String hwn3= hwn.nextLine();
        System.out.print("Masukkan jumlah kaki : ");
        int kki3= hwn.nextInt();
        hewan kakiAyam = new ayam(hwn3,kki3);
        hwn.nextLine();


        System.out.print("Masukkan nama hewan Bebek : ");
        String hwn5= hwn.nextLine();
        System.out.print("Masukkan jumlah kaki : ");
        int kki5= hwn.nextInt();
        hewan kakiBebek = new bebek(hwn5,kki5);
        hwn.nextLine();
        System.out.println("\n");
    
        kakiKucing.banyakKaki();
        kakiAnjing.banyakKaki();
        kakiKelinci.banyakKaki();
        kakiAyam.banyakKaki();
        kakiBebek.banyakKaki();

        System.out.println("\n");
        kakiAyam.punyaSayap();
        kakiBebek.punyaSayap();
        hwn.close();
    }
}
