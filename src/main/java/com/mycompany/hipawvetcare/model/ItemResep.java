/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.model;

/**
 *
 * @author syahrilfarhan
 */
public class ItemResep {
     private final int idItemResep;
    private final int idResep;
    private final TipeItemResep tipe;
    private final int idBarang;
    private final double jumlah;
    private final String dosisAturanPakai;

    public ItemResep(int idItemResep, int idResep, TipeItemResep tipe,
            int idBarang, double jumlah, String dosisAturanPakai) {
        this.idItemResep = idItemResep;
        this.idResep = idResep;
        this.tipe = tipe;
        this.idBarang = idBarang;
        this.jumlah = jumlah;
        this.dosisAturanPakai = dosisAturanPakai;
    }

    /** Item sah jika tipe dan barang terisi, jumlah lebih dari nol, dan dosis diisi. */
    public boolean validasi() {
        return tipe != null
                && idBarang > 0
                && jumlah > 0
                && dosisAturanPakai != null
                && !dosisAturanPakai.isBlank();
    }

    public int getIdItemResep() {
        return idItemResep;
    }

    public int getIdResep() {
        return idResep;
    }

    public TipeItemResep getTipe() {
        return tipe;
    }

    public int getIdBarang() {
        return idBarang;
    }

    public double getJumlah() {
        return jumlah;
    }

    public String getDosisAturanPakai() {
        return dosisAturanPakai;
    }
}
