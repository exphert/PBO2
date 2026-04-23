/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.exphert.smt.sistem_pemesanan_tiket;

/**
 *
 * @author Exphert
 */
// Strategy 3 — Pemrosesan tiket olahraga
public class OlahragaStrategy implements PemrosesanTiket {
 
    @Override
    public String proses(Tiket tiket) {
        int poinLoyalti = (int)(tiket.getHarga() / 10000);
        return String.format(
            "=== TIKET OLAHRAGA ===\n" +
            "Pertandingan: %s\n" +
            "Harga       : Rp%.0f\n" +
            "Poin Loyalti: +%d poin\n" +
            "Tribun      : Ditentukan saat masuk\n" +
            "Status      : BERHASIL DIPESAN",
            tiket.getNama(), tiket.getHarga(), poinLoyalti
        );
    }
}
 