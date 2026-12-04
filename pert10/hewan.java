package pert10;

public class hewan {
    private String nama;
    private int kaki;

    public hewan(String nama, int kaki){
        this.nama=nama;
        this.kaki=kaki;
    }
    public String getNama(){
        return nama;
    }
    public int getKaki(){
        return kaki;
    }
    public void banyakKaki(){
        System.out.println("Memiliki Kaki");
    }
    protected void punyaSayap(){
        System.out.println("Memiliki Sayap");
    }
}
