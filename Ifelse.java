/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ifelse;

import java.util.Scanner;

/**
 *
 * @author ASUS
 */
public class Ifelse {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
          Scanner scanner = new Scanner(System.in);

          System.out.print("Masukkan username: ");
          String user = scanner.nextLine();

          System.out.print("Masukkan password: ");
          String pass = scanner.nextLine();

          if (user.equals("admin") && pass.equals("1234")) {
              System.out.println("Login berhasil, selamat datang " + user + "!");
          } else {
              System.out.println("Login gagal, coba lagi.");
          }
      }
  }
  
//        int angka = 10;
//
//  if (angka > 0) {
//      System.out.println("Positif");
//  }
//  if (angka % 2 == 0) {
//      System.out.println("Genap");
//        Scanner input = new Scanner(System.in) ;
//        System.out.print("Masukkan bilangan pertama: ");
//         int nilai = input.nextInt();
//
//  if (nilai >= 90) {
//      System.out.println("Nilai A");
//  } else if (nilai >= 75) {
//      System.out.println("Nilai B");
//  } else if (nilai >= 60) {
//      System.out.println("Nilai C");
//  } else {
//      System.out.println("Nilai D");
  }
  
    }
    
}
