package pert10;

public class bebek extends hewan {
    public bebek(String nama, int kaki){
        super(nama, kaki);
    }
    @Override 
    public void banyakKaki(){
        System.out.println(getNama()+" Memiliki Kaki "+getKaki());
    }
    @Override 
    protected void punyaSayap(){
        System.out.println(getNama()+" Memiliki 2 Sayap");
    }
    
}
