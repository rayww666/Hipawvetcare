/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.model;

/**
 *
 * @author syahrilfarhan
 */
public class DataFormItemResep {
    private final int idBarang;
    private final String jumlah;
    private final String dosisAturanPakai;

    public DataFormItemResep(int idBarang, String jumlah, String dosisAturanPakai) {
        this.idBarang = idBarang;
        this.jumlah = jumlah;
        this.dosisAturanPakai = dosisAturanPakai;
    }

    /** 0 jika belum ada obat yang dipilih. */
    public int getIdBarang() {
        return idBarang;
    }

    public String getJumlah() {
        return jumlah;
    }

    public String getDosisAturanPakai() {
        return dosisAturanPakai;
    }
}
