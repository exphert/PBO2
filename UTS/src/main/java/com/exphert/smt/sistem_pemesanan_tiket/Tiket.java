/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.exphert.smt.sistem_pemesanan_tiket;

/**
 *
 * @author Exphert
 */
// SRP: class ini hanya bertanggung jawab menyimpan data tiket
public class Tiket {
    private String nama;
    private String jenis;
    private double harga;
 
    public Tiket(String nama, String jenis, double harga) {
        this.nama  = nama;
        this.jenis = jenis;
        this.harga = harga;
    }
 
    public String getNama()    { return nama;  }
    public String getJenis()   { return jenis; }
    public double getHarga()   { return harga; }
 
    @Override
    public String toString() {
        return String.format("Tiket[nama=%s, jenis=%s, harga=Rp%.0f]", nama, jenis, harga);
    }
}
