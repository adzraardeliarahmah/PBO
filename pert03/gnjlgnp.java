package pert03;
import java.util.Scanner;

public class gnjlgnp {

    public static void main(String[] args){
        Scanner ggn = new Scanner (System.in);

        System.out.print("Masukkan angka pertama : ");
        int blg = ggn.nextInt();

        if(blg %2 == 0){
            System.out.println(+blg+" adalah bilangan genap!");
        }else{
            System.out.println(+blg+" adalah bilangan ganjil!");
        }

        ggn.close();

    }
    
}
