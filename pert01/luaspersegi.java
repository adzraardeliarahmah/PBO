package pert01;

public class luaspersegi {
    static int LuasPersegi(int s){
        return s*s;
    }

    public static void main(String[] args){
        int s = 6;

        int hasilLuas=LuasPersegi(s);

        System.out.println("Sisi persegi = "+s);
        System.out.println("Luas Persegi = "+hasilLuas);
    }
    
}
