package pert10;

public class kelinci extends hewan {
    public kelinci(String nama, int kaki){
        super(nama, kaki);
    }
    @Override 
    public void banyakKaki(){
        System.out.println(getNama()+" Memiliki Kaki "+getKaki());
    }
    
    
}
