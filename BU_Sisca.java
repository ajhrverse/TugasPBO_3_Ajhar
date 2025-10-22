
package PBO9_pertemuan3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class BU_Sisca {
    public static void main(String[] args) throws IOException {
        
        // Membuat objek BufferedReader untuk input
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        // Input jumlah buah mangga
        System.out.print("Masukkan jumlah buah mangga yang dibeli: ");
        int mangga = Integer.parseInt(br.readLine());
        
        // Input jumlah buah jambu yang diberikan ke setiap tetangga
        System.out.print("Masukkan jumlah buah jambu yang diberikan ke setiap tetangga: ");
        int jambuPerTetangga = Integer.parseInt(br.readLine());
        
        // Input jumlah tetangga
        System.out.print("Masukkan jumlah tetangga: ");
        int tetangga = Integer.parseInt(br.readLine());
        
        // Input jumlah mangga yang busuk
        System.out.print("Masukkan jumlah buah mangga yang busuk: ");
        int manggaBusuk = Integer.parseInt(br.readLine());
        
        // Hitung total buah jambu
        int totalJambu = jambuPerTetangga * tetangga;
        
        // Hitung total mangga yang masih bagus
        int totalManggaBagus = mangga - manggaBusuk;
        
        // Hitung total keseluruhan buah
        int totalBuah = totalManggaBagus + totalJambu;
        
        // Tampilkan hasil
        System.out.println("\n=== HASIL PERHITUNGAN ===");
        System.out.println("Total buah jambu     : " + totalJambu);
        System.out.println("Total mangga bagus   : " + totalManggaBagus);
        System.out.println("TOTAL BUAH KESELURUHAN: " + totalBuah);

    }
}
