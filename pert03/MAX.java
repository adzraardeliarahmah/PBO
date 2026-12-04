package pert03;
import java.util.Scanner;
public class MAX {
    public static void main(String[] args){

        Scanner bmm = new Scanner(System.in);
        System.out.print("Masukkan angka pertama = ");
        int blg1 = bmm.nextInt();

        System.out.print("Masukkan angka kedua = ");
        int blg2 = bmm.nextInt();

        if(blg1 > blg2){
            System.out.println("Bilangan terbesar adalah : "+blg1);
        } else if (blg2 > blg1) {
            System.out.println("Bilangan terbsesar adalah : "+blg2);
        } else {
            System.out.println("Kedua bilangan sama");
        }

        bmm.close();
    }

}
