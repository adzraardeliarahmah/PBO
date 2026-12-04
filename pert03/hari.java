package pert03;
import java.util.Scanner;
public class hari {
    public static void main(String[] args){
        Scanner hr = new Scanner(System.in);
        System.out.print("Masukkan kode hari : ");
        int hari = hr.nextInt();

        if(hari == 0){
            System.out.println("MINGGU");
        }else if(hari == 1){
            System.out.println("SENIN");
        }else if(hari == 2){
            System.out.println("SELASA");
        }else if(hari == 3){
            System.out.println("RABU");
        }else if(hari == 4){
            System.out.println("KAMIS");
        }else if(hari == 5){
            System.out.println("JUMAT");
        }else if(hari == 6){
            System.out.println("SABTU");
        }
        hr.close();
    }
    
}
