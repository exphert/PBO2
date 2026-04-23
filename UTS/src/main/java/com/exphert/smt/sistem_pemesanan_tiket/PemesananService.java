/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.exphert.smt.sistem_pemesanan_tiket;

/**
 *
 * @author Exphert
 */
// SRP: class ini hanya bertanggung jawab memproses pemesanan
// Strategy Pattern: menerima strategy dari luar (dependency injection)
public class PemesananService {
 
    private PemrosesanTiket strategy;
 
    public PemesananService(PemrosesanTiket strategy) {
        this.strategy = strategy;
    }
 
    // Ganti strategy saat runtime jika diperlukan
    public void setStrategy(PemrosesanTiket strategy) {
        this.strategy = strategy;
    }
 
    public String pesan(Tiket tiket) {
        // Tidak ada if-else panjang di sini — diserahkan ke strategy
        return strategy.proses(tiket);
    }
}
 