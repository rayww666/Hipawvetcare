/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

/**
 *
 * @author Ray Wishnu
 */
public class Reservasi {

    private final int idReservasi;
    private final int idUser;
    private final int idHewan;
    private final int idLayanan;
    private LocalDate tanggalReservasi;
    private LocalTime jamReservasi;
    private StatusReservasi statusReservasi;
    private final LocalDateTime tanggalDibuat;

    public Reservasi(int idReservasi, int idUser, int idHewam,
            int idLayanan, LocalDate tanggalReservasi,
            LocalTime jamReservasi, StatusReservasi statusReservasi,
            LocalDateTime tanggalDibuat) {

        this.idReservasi = idReservasi;
        this.idUser = idUser;
        this.idHewan = idHewam;
        this.idLayanan = idLayanan;
        this.tanggalReservasi = tanggalReservasi;
        this.jamReservasi = jamReservasi;
        this.statusReservasi = statusReservasi;
        this.tanggalDibuat = tanggalDibuat;
    }
    
    public int getIdReservasi(){
        return idReservasi;
    }
    
    public int getIdUser(){
        return idUser;
    }
    
    public int getIdHewan(){
        return idHewan;
    }
    
    public int getIdLayanan(){
        return idLayanan;
    }
    
    public LocalDate getTanggalReservasi(){
        return tanggalReservasi;
    }
    
    public LocalTime getJamReservasi(){
        return jamReservasi;
    }
    
    public StatusReservasi getStatusReservasi(){
        return statusReservasi;
    }
    
    public LocalDateTime getTanggalDibuat(){
        return tanggalDibuat;
    }
    
    public void setTanggalReservasi(LocalDate tanggalReservasi){
        this.tanggalReservasi = tanggalReservasi;
    }
    
    public void setJamReservasi(LocalTime jamReservasi){
        this.jamReservasi = jamReservasi;
    }
    
    public void setStatusReservasi(StatusReservasi statusReservasi){
        this.statusReservasi = statusReservasi;
    }
    
}
