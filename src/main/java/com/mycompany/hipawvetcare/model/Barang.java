/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.model;

/**
 *
 * @author syahrilfarhan
 */
public class Barang {
    private final int idBarang;
    private final String namaBarang;
    private final KategoriBarang kategoriBarang;
    private final double stok;
    private final int hargaSatuan;

    public Barang(int idBarang, String namaBarang,
            KategoriBarang kategoriBarang, double stok, int hargaSatuan) {
        this.idBarang = idBarang;
        this.namaBarang = namaBarang;
        this.kategoriBarang = kategoriBarang;
        this.stok = stok;
        this.hargaSatuan = hargaSatuan;
    }

    public int getIdBarang() {
        return idBarang;
    }

    public String getNamaBarang() {
        return namaBarang;
    }

    public KategoriBarang getKategoriBarang() {
        return kategoriBarang;
    }

    public double getStok() {
        return stok;
    }

    public int getHargaSatuan() {
        return hargaSatuan;
    }
}
