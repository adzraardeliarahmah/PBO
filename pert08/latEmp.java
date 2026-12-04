package pert08;
import java.util.Scanner;
class Employee{
        String nama;
        int gaji;
    void print_data(){
        System.out.println("Nama Staff  : "+nama);
        System.out.println("Gaji        : "+gaji);
    }
}
class Departemen extends Employee{
    void print_depart(){
        System.out.println("Departemen  : Marketing");    
    }
}
class Lama extends Departemen {
    void print_Lama(){
        System.out.println("Lama Kerja  : 5 Tahun");
    }
}

public class latEmp {
    public static void main(String[]args){
        Scanner em = new Scanner(System.in);
        Lama lm = new Lama();

        System.out.print("Masukkan Nama : ");
        lm.nama=em.nextLine();
        System.out.print("Masukkan Gaji : ");
        lm.gaji=em.nextInt();
        lm.print_data();
        lm.print_depart();
        lm.print_Lama();

        em.close();
    } 

}
