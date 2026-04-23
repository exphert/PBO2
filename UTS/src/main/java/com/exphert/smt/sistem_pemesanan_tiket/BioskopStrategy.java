/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.exphert.smt.sistem_pemesanan_tiket;

/**
 *
 * @author Exphert
 */
// Strategy 1 — Pemrosesan tiket bioskop
// SRP: hanya menangani logika tiket bioskop
public class BioskopStrategy implements PemrosesanTiket {
 
    @Override
    public String proses(Tiket tiket) {
        double diskon = tiket.getHarga() * 0.10; // diskon member 10%
        double bayar  = tiket.getHarga() - diskon;
        return String.format(
            "=== TIKET BIOSKOP ===\n" +
            "Film    : %s\n" +
            "Harga   : Rp%.0f\n" +
            "Diskon  : Rp%.0f (10%% member)\n" +
            "Total   : Rp%.0f\n" +
            "Kursi   : Pilih sendiri di bioskop\n" +
            "Status  : BERHASIL DIPESAN",
            tiket.getNama(), tiket.getHarga(), diskon, bayar
        );
    }
}
 