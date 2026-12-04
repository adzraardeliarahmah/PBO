package pert03;
import java.util.Scanner;
public class diskon {
    public static void main(String[] args){
        Scanner dsk = new Scanner(System.in);

        System.out.print("Total Pembelian : Rp.");
        double pmbl = dsk.nextDouble();
        double diskon;
        if(pmbl >= 500000){
            diskon = 0.25;
        } else if ( pmbl >= 250000 ){
            diskon = 0.15;
        } else {
            diskon = 0.05;
        }

        double dskn = pmbl * diskon;

        double total = pmbl - dskn;

        System.out.println("Total pembelanjaan : Rp. "+pmbl);
        System.out.println("Diskon : "+(diskon*100)+"%");
        System.out.println("Jumlah Diskon : Rp."+dskn);
        System.out.println("Total pembayaran : Rp. "+total);

        dsk.close();

    }
}
