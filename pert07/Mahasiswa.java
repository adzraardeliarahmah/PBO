package pert07;

public class Mahasiswa {
    private int NIM;
    private String nama;
    private int nilaiTugas;
    private int nilaiUTS;
    private int nilaiUAS;

    public Mahasiswa(int NIM, String nama, int nilaiTugas, int nilaiUTS, int nilaiUAS){
        this.NIM = NIM;
        this.nama = nama;
        
        setNilaiTugas(nilaiTugas);
        setNilaiUTS(nilaiUTS);
        setNilaiUAS(nilaiUAS);
    }public void setNilaiTugas(int nilaiTugas){
        if(nilaiTugas >= 0 && nilaiTugas <= 100){
            this.nilaiTugas=nilaiTugas;
        }else{
            System.out.println("Nilai Tidak Memenuhi Kriteria!!!");
        }
    }public void setNilaiUTS(int nilaiUTS){
        if(nilaiUTS >= 0 && nilaiUTS <= 100){
            this.nilaiUTS=nilaiUTS;
        }else{
            System.out.println("Nilai Tidak Memenuhi Kriteria!!!");
        }
    }public void setNilaiUAS(int nilaiUAS){
        if(nilaiUAS >= 0 && nilaiUAS <= 100){
            this.nilaiUAS=nilaiUAS;
        }else{
            System.out.println("Nilai Tidak Memenuhi Kriteria!!!");
        }
    }public int getNIM(){
        return NIM;
    }public String getNama(){
        return nama;
    }public int getNilaiTugas(){
        return nilaiTugas;
    }public int getNilaiUTS(){
        return nilaiUTS;
    }public int getNilaiUAS(){
        return nilaiUAS;
    }
    public double hitungNilaiAkhir(){
        return (nilaiTugas*0.3)+(nilaiUTS*0.3)+(nilaiUAS*0.4);
    }
    public void tentukanStatus(){
        if(hitungNilaiAkhir()>=60){
            System.out.println("LULUS");
        }else{
            System.out.println("TIDAK LULUS");
        }
    }
    public void tampilNilai(){
        System.out.println("== HASIL NILAI MAHASISWA ==");
        System.out.println("NIM             : "+getNIM());
        System.out.println("NAMA            : "+getNIM());
        System.out.println("NILAI TUGAS     : "+getNilaiTugas());
        System.out.println("NILAI UTS       : "+getNilaiUTS());
        System.out.println("NILAI UAS       : "+getNilaiUAS());
        System.out.println("NILAI AKHIR     : "+hitungNilaiAkhir());
        System.out.print("STATUS            : ");
        tentukanStatus();

    }
}


    

