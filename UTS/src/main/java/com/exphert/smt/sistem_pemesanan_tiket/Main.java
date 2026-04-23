/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.exphert.smt.sistem_pemesanan_tiket;

import java.util.Scanner;

/**
 *
 * @author Exphert
 * 
 */
// Main hanya bertugas menerima input dan menampilkan output
// Semua logika bisnis ada di class masing-masing
public class Main {
 
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
 
        System.out.println("========================================");
        System.out.println("   SISTEM PEMESANAN TIKET               ");
        System.out.println("========================================");
        System.out.println("Jenis tiket tersedia: bioskop, konser, olahraga");
        System.out.print("Masukkan jenis tiket: ");
        String jenis = scanner.nextLine().trim();
 
        System.out.print("Masukkan nama acara/film: ");
        String nama = scanner.nextLine().trim();
 
        System.out.print("Masukkan harga tiket (Rp): ");
        double harga;
        try {
            harga = Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Harga tidak valid.");
            scanner.close();
            return;
        }
 
        try {
            // Factory membuat strategy yang tepat — object tidak dibuat langsung di main
            PemrosesanTiket strategy = TiketFactory.create(jenis);
 
            // Buat tiket (model data)
            Tiket tiket = new Tiket(nama, jenis, harga);
 
            // Service memproses pemesanan menggunakan strategy
            PemesananService service = new PemesananService(strategy);
 
            System.out.println("\n----------------------------------------");
            System.out.println(service.pesan(tiket));
            System.out.println("----------------------------------------");
 
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
