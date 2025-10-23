// Program Hitung Luas
// by @LuthfiFarizqi

import java.util.Scanner;

public class HitungLuas {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("=== Program Hitung Luas ===");
        System.out.println("Pilih bentuk yang ingin dihitung:");
        System.out.println("1. Persegi");
        System.out.println("2. Persegi Panjang");
        System.out.println("3. Segitiga");
        System.out.println("4. Lingkaran");
        System.out.print("Masukkan pilihan (1-4): ");
        int pilihan = input.nextInt();
        
        switch (pilihan) {
            case 1:
                System.out.print("Masukkan sisi persegi: ");
                double sisi = input.nextDouble();
                System.out.println("Luas persegi = " + (sisi * sisi));
                break;
                
            case 2:
                System.out.print("Masukkan panjang: ");
                double panjang = input.nextDouble();
                System.out.print("Masukkan lebar: ");
                double lebar = input.nextDouble();
                System.out.println("Luas persegi panjang = " + (panjang * lebar));
                break;
                
            case 3:
                System.out.print("Masukkan alas: ");
                double alas = input.nextDouble();
                System.out.print("Masukkan tinggi: ");
                double tinggi = input.nextDouble();
                System.out.println("Luas segitiga = " + (0.5 * alas * tinggi));
                break;
                
            case 4:
                System.out.print("Masukkan jari-jari: ");
                double r = input.nextDouble();
                System.out.println("Luas lingkaran = " + (Math.PI * r * r));
                break;
                
            default:
                System.out.println("Pilihan tidak valid!");
        }
        
        input.close();
    }
}
