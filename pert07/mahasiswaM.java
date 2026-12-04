package pert07;
import java.util.Scanner;
public class mahasiswaM {
    public static void main(String[]args){
        Scanner nl = new Scanner(System.in);
        System.out.println("== HASIL PENILAIAN MAHASISWA ==");
        System.out.print("NIM           : ");
        int nim = nl.nextInt();
        nl.nextLine();
        System.out.print("Nama          : ");
        String nama = nl.nextLine();
        System.out.print("Nilai Tugas   : ");
        int tugas = nl.nextInt();
        System.out.print("Nilai UTS     : ");
        int UTS = nl.nextInt();
        System.out.print("Nilai UAS     : ");
        int UAS = nl.nextInt();
        
        Mahasiswa mhs = new Mahasiswa(nim,nama,tugas,UTS,UAS);
        mhs.tampilNilai();
    }
    
}
