/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.exphert.smt.sistem_pemesanan_tiket;

/**
 *
 * @author Exphert
 */
// Strategy 2 — Pemrosesan tiket konser
public class KonserStrategy implements PemrosesanTiket {
 
    @Override
    public String proses(Tiket tiket) {
        double biayaAdmin = 15000;
        double total      = tiket.getHarga() + biayaAdmin;
        return String.format(
            "=== TIKET KONSER ===\n" +
            "Acara      : %s\n" +
            "Harga      : Rp%.0f\n" +
            "Biaya Admin: Rp%.0f\n" +
            "Total      : Rp%.0f\n" +
            "Catatan    : Tiket dikirim via email\n" +
            "Status     : BERHASIL DIPESAN",
            tiket.getNama(), tiket.getHarga(), biayaAdmin, total
        );
    }
}
 