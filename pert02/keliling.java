package pert02;
import java.lang.Math;
import java.util.Scanner;

public class keliling {
    static double Luas(int r){
        return Math.PI*r*r;
    }
    public static void main(String[] args){
        int r;

        Scanner kbd= new Scanner(System.in);
        System.out.print("Masukkan jari jari : ");
        r = kbd.nextInt();


        double lingkaran = Luas(r);
        System.out.println("Jari-jari lingkaran = "+r);
        System.out.println("Luas Lingkaran = "+Math.ceil(lingkaran));
        kbd.close();
    }
    
}
