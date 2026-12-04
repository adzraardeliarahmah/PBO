package pert08;

class Prs {
    String nama;
    int umur;
    void tampilkanData() {
        System.out.println("Nama: " + nama);
        System.out.println("Umur: " + umur);
    }
}

class Coach extends Prs {
    String jadwal;
    void tampilkanNIM() {
        System.out.println("Jadwal : " + jadwal);
    }
}

class Member extends Prs {
    String kursus;

    void tampilkanPelajaran() {
        System.out.println("Level Kursus: " + kursus);
    }
}

public class latPerson {
    public static void main(String[] args) {
        Coach s1 = new Coach();
        s1.nama = "Dina";
        s1.umur = 20;
        s1.jadwal = "Kamis, Jumat, Sabtu";

        System.out.println("=== DATA COACH ===");
        s1.tampilkanData();
        s1.tampilkanNIM();

        Member t1 = new Member();
        t1.nama = " Budi";
        t1.umur = 15;
        t1.kursus = "Pemrograman Java";

        System.out.println("\n=== DATA MEMBER ===");
        t1.tampilkanData();
        t1.tampilkanPelajaran();
    }
}