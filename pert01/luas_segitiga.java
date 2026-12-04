package pert01;

public class luas_segitiga {
    static double luas(double alas, double tinggi){ //METHOD
        return 0.5*alas*tinggi;
    }

    public static void main(String[] args){ //methode main
        double alas = 7;        //double tipe data, alas tinggi variabel
        double tinggi = 3;

        double hasil = luas(alas, tinggi);
        System.out.println("Alas = " +alas+ ", Tinggi = "+tinggi);
        System.out.println("Luas segitiga ="+Math.ceil(hasil));
    }   
}
