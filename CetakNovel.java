package PBO9_pertemuan3;
import java.util.Scanner;
public class CetakNovel {
    public static void main(String[] args) {     
    Scanner input = new Scanner(System.in);
     System.out.println("Keterangan");
        System.out.print("Masukkan jumlah novel        : ");
        int jumlhnovel = input.nextInt();
        System.out.print("Masukkan lembar per novel    : ");
        int lembrnovel = input.nextInt();   
       int totallembar = jumlhnovel * lembrnovel;
       int totaldetik = totallembar;
       int menit = 60;
       int jam = 3600;
       int hari = 86400;
       int hari1 = totaldetik / hari;
       int sisa1 = totaldetik % hari;
       int jam1 = sisa1 / jam;
       int sisa2 = sisa1 % jam;
       int menit1 = sisa2 / menit;
       int detik1 = sisa2 % menit;
        System.out.println("Berapa waktu yang dibutuhkan?");
        System.out.println(detik1 + " detik");
        System.out.println(menit1 + " menit" );
        System.out.println(jam1 + " jam");
        System.out.println(hari1 + " hari");
    }
}
