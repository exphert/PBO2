/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.exphert.smt.sistem_pemesanan_tiket;

/**
 *
 * @author Exphert
 */
// Factory Pattern — object tidak dibuat langsung di main
// OCP: untuk menambah jenis baru, cukup tambah case di sini tanpa ubah class lain
public class TiketFactory {
 
    public static PemrosesanTiket create(String jenis) {
        switch (jenis.toLowerCase()) {
            case "bioskop":
                return new BioskopStrategy();
            case "konser":
                return new KonserStrategy();
            case "olahraga":
                return new OlahragaStrategy();
            default:
                throw new IllegalArgumentException(
                    "Jenis tiket tidak dikenal: " + jenis +
                    "\nJenis tersedia: bioskop, konser, olahraga"
                );
        }
    }
}
 
