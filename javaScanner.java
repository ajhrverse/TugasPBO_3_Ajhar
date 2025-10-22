package PBO9_pertemuan3;
import java.util.Scanner;
public class javaScanner {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Masukan nama :");
        String nama = input.nextLine();
        System.out.print("Masukan NPM :");
        Double npm = input.nextDouble();
        System.out.println("Hasil Scanner");
        System.out.println("Nama :" + nama);
        System.out.println("NPM :" + npm);
    }
}
