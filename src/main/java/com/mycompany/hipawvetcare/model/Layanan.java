/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.model;

import java.math.BigDecimal;

/**
 *
 * @author Ray Wishnu
 */
public class Layanan {

    private final int idLayanan;
    private String namaLayanan;
    private BigDecimal harga;

    public Layanan(int idLayanan, String namaLayanan, BigDecimal harga) {
        this.idLayanan = idLayanan;
        this.namaLayanan = namaLayanan;
        this.harga = harga;
    }

    public int getIdLayanan() {
        return idLayanan;
    }

    public String getNamaLayanan() {
        return namaLayanan;
    }

    public BigDecimal getHarga() {
        return harga;
    }

    public void setNamaLayanan(String namaLayanan) {
        this.namaLayanan = namaLayanan;
    }

    public void setHarga(BigDecimal harga) {
        this.harga = harga;
    }
    
    public String toString(){
        return namaLayanan;
    }
}
