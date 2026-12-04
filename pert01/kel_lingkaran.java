package pert01;

public class kel_lingkaran {
    static double KelilingLingkaran(double r){
        return 2*Math.PI*r;
    }

    public static void main(String[] args){
        double r = 6;

        double hasil = KelilingLingkaran( r);
        System.out.println("Jari-jari lingkaran = "+r);
        System.out.println("Keliling Lingkaran = "+hasil);
    }
}
