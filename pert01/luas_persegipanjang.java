package pert01;
import java.util.Scanner;
public class luas_persegipanjang {
    static int LuasPersegipanjang(int panjang, int lebar){
        return panjang*lebar;
    }

    public static void main(String[] args){
        Scanner ajra = new Scanner(System.in);
        int panjang;
        int lebar;
        System.out.print("Masukkan panjang : ");
        panjang = ajra.nextInt();

        System.out.print("Masukkan lebar : ");
        lebar = ajra.nextInt();
       

        int hasil = LuasPersegipanjang(panjang, lebar);
        System.out.println("Panjang = "+panjang+", Lebar = "+lebar);
        System.out.println("Luas Persegi panjang = "+hasil);

        ajra.close();
    }
}
