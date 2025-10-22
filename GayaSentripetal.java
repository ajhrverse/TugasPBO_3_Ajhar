
package PBO9_pertemuan3;
import java.util.Scanner;
public class GayaSentripetal {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("program Gaya Sentripetal");
        System.out.println("Fc = gaya sentripetal(newton)");
        System.out.println("m  = massa (kg)");
        System.out.println("v  = kecepatan (m/s)");
        System.out.println("r  = jari-jari lintasan (meter)");
        System.out.println("Masukan inputan");
        System.out.print("Masukan m : ");
        double m = input.nextDouble();
        System.out.print("Masukan v : ");
        double v = input.nextDouble();
        System.out.print("Masukan r : ");
        double r = input.nextDouble();
        double fc = (m * (v * v))/r;
        System.out.println("hasilnya adalah :" + fc + "newton");
    }
}
