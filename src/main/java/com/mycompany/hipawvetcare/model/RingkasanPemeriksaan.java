/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.model;

/**
 *
 * @author syahrilfarhan
 */
public class RingkasanPemeriksaan {

    private final RekamMedis rekamMedis;
    private final Resep resep;

    public RingkasanPemeriksaan(RekamMedis rekamMedis, Resep resep) {
        this.rekamMedis = rekamMedis;
        this.resep = resep;
    }

    public RekamMedis getRekamMedis() {
        return rekamMedis;
    }

    /** Resep pemeriksaan ini; tanpa item jika tidak ada obat yang dicatat. */
    public Resep getResep() {
        return resep;
    }
}
