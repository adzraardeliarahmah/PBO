package pert10;

public class anjing extends hewan {
    public anjing(String nama, int kaki){
        super(nama, kaki);
    }
    @Override
    public void banyakKaki( ){
        System.out.println(getNama()+" Memiliki Kaki "+getKaki());
    }
}