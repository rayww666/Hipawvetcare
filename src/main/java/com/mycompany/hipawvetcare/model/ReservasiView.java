/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.model;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 *
 * @author Ray Wishnu
 */
public class ReservasiView {

    private String namaHewan;
    private LocalDate tanggalReservasi;
    private LocalTime jamReservasi;
    private String namaLayanan;

    public ReservasiView(
            String namaHewan,
            LocalDate tanggalReservasi,
            LocalTime jamReservasi,
            String namaLayanan
    ) {
        this.namaHewan = namaHewan;
        this.tanggalReservasi = tanggalReservasi;
        this.jamReservasi = jamReservasi;
        this.namaLayanan = namaLayanan;
    }
    
    public String getNamaHewan(){
        return namaHewan;
    }
    
    public LocalDate getTanggalReservasi(){
        return tanggalReservasi;
    }
    
    public LocalTime getJamReservasi(){
        return jamReservasi;
    }
    
    public String getNamaLayanan(){
        return namaLayanan;
    }
}
