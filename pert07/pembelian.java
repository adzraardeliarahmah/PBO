package pert07;
import java.util.Scanner;
public class pembelian {
    public static void main(String[]args){
        Scanner inp = new Scanner(System.in);
        Barang brg = new Barang("202","Keyboard",150000,5);
        int menu;
        
        do{
            System.out.println("===MENU TOKO===");
            System.out.println("1. Tampilkan Barang");
            System.out.println("2. Tambah Stok");
            System.out.println("3. Beli Barang");
            System.out.println("4. Keluar");
            System.out.print("Pilih Menu : ");
            menu = inp.nextInt();

            switch(menu){
                case 1: 
                    System.out.println("\n===BARANG===");
                    System.out.println("Kode Barang : "+brg.getKodeBarang());
                    System.out.println("Nama Barang : "+brg.getNamaBarang());
                    System.out.println("Harga Barang : "+brg.getHarga());
                    System.out.println("Stok Barang : "+brg.getStok());
                    break;
                case 2 : 
                    System.out.println("Nama Barang : "+brg.getNamaBarang());
                    System.out.print("Jumlah Stok   : ");
                    int tmbh = inp.nextInt();

                    int totalStok = brg.tambahStok(tmbh);
                    System.out.println("Total Stok : "+totalStok);
                    break;
                case 3 :
                    System.out.print("Jumlah Pembelian : ");
                    int beli = inp.nextInt();
                    int harga = brg.hitungTotal(beli);
                    
                    if(beli>0 && beli<brg.getStok()){
                        if(harga>=500000){
                            double dsk = 0.1*harga;
                            double diskon = harga - dsk;
                            System.out.println("=====STRUK PEMBELIAN====");
                            System.out.println("Nama Barang : "+brg.getNamaBarang());
                            System.out.println("Jumlah      : "+beli);
                            System.out.println("Subtotal    : "+harga);
                            System.out.println("Diskon 10%  : "+dsk);
                            System.out.println("Total Bayar : "+diskon);
                            System.out.println("Sisa Stok   : "+brg.getStok());
                        }else{
                            System.out.println("=====STRUK PEMBELIAN====");
                            System.out.println("Nama Barang : "+brg.getNamaBarang());
                            System.out.println("Jumlah      : "+beli);
                            System.out.println("Subtotal    : "+harga);
                            System.out.println("Total Bayar : "+harga);
                            System.out.println("Sisa Stok   : "+brg.getStok());   
                        }
                    }else{
                        System.out.println("Stok Tidak Mencukupi!!");
                    }
                    break;
                case 4:
                    System.out.println("KELUAR!!!");
                    break;
            }
        }while(menu!=4);
    }
    
}
