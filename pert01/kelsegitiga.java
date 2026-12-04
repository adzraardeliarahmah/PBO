package pert01;

public class kelsegitiga {
    static int segitiga(int a, int b, int c){
        return a+b+c;
    }
    public static void main(String[] args){
        int a=5;
        int b=5;
        int c=3;

        int Kel = segitiga(a,b,c);

        System.out.println("Sisi 1 = "+a+"\nSisi 2 = "+b+"\nSisi 3 = "+c);
        System.out.println("Keliling segitiga adalah = "+Kel);

    }
    
}
