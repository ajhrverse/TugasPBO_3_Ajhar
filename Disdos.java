package PBO9_pertemuan3;
import java.io.DataInputStream;
import java.io.IOException;
public class Disdos {
    public static void main(String[] args) throws IOException {
        DataInputStream input = new DataInputStream(System.in);
         // variabel
        String nama;
        int tobel;
        int diskon;
        int total;
        int bayar;
        int kembalian;
        int todis;
        System.out.print("Nama    :");
        nama = input.readLine();
        System.out.print("Total Belanja   : ");
        tobel = Integer.parseInt(input.readLine());
        System.out.print("Diskon (%)      : ");
        diskon = Integer.parseInt(input.readLine());
        System.out.print("Bayar           : ");
        bayar = Integer.parseInt(input.readLine());
        // hitung
        todis = tobel * diskon / 100;
        total = tobel - todis;
        kembalian = bayar - total;
        // output hasil
        System.out.println("\n=== STRUK PEMBAYARAN ===");
        System.out.println("Nama          : " + nama);
        System.out.println("Total Belanja : " + tobel);
        System.out.println("Diskon        : " + diskon + "%");
        System.out.println("Total Bayar   : " + total);
        System.out.println("Bayar         : " + bayar);
        System.out.println("Kembalian     : " + kembalian);
    }
}
