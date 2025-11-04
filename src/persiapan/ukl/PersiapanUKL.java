/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package persiapan.ukl;

/**
 *
 * @author LOQ
 */
import java.util.Scanner;
public class PersiapanUKL {

    /**
     * @param args the command line arguments
     */
    
    //SOAL 1 MUDAH
    public static void main(String[] args) {
        
        //MENGHITUNG BIAYA EKSPIDISI
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan berat paket (kg): ");
        double berat = input.nextDouble();

        System.out.print("Masukkan jarak tempuh (km): ");
        double jarak = input.nextDouble();

        System.out.print("Masukkan panjang (cm): ");
        double p = input.nextDouble();
        System.out.print("Masukkan lebar (cm): ");
        double l = input.nextDouble();
        System.out.print("Masukkan tinggi (cm): ");
        double t = input.nextDouble();

        double volume = p * l * t;
        double biayaPerKg = (jarak <= 10) ? 4250 : 6000;
        double biaya = berat * biayaPerKg;

        if (volume > 100) {
            biaya += 50000;
        }

        //GANJIL DAN GENAP
        System.out.println("\n=== HASIL PENGHITUNGAN ===");
        System.out.println("Volume: " + volume + " cm³");
        System.out.println("Total Biaya Pengiriman: Rp " + biaya);
        
        System.out.print("Masukkan bilangan: ");
        int bil = input.nextInt();

        if (bil % 2 == 0) {
            System.out.println(bil + " adalah bilangan genap.");
        } else {
            System.out.println(bil + " adalah bilangan ganjil.");
        }
      }
   }



