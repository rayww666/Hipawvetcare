/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.model;

/**
 *
 * @author Ray Wishnu
 */
public class Hewan {

    private final int idHewan;
    private String nama;
    private String jenis;
    private String ras;
    private int umur;
    private final int idUser;

    public Hewan(int idHewan, String nama, String jenis, String ras, int umur, int idUser) {
        this.idHewan = idHewan;
        this.nama = nama;
        this.jenis = jenis;
        this.ras = ras;
        this.umur = umur;
        this.idUser = idUser;
    }

    public int getIdHewan() {
        return idHewan;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getJenis() {
        return jenis;
    }

    public void setJenis(String jenis) {
        this.jenis = jenis;
    }

    public String getRas() {
        return ras;
    }

    public void setRas(String ras) {
        this.ras = ras;
    }

    public int getUmur() {
        return umur;
    }

    public void setUmur(int umur) {
        this.umur = umur;
    }

    public int getIdUser() {
        return idUser;
    }
    
    @Override
    public String toString(){
        return nama;
    }
}
