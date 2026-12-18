/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.model;

/**
 *
 * @author syahrilfarhan
 */
public class DetailPasien {

    private final AgendaItem agenda;
    private final Hewan hewan;

    public DetailPasien(AgendaItem agenda, Hewan hewan) {
        this.agenda = agenda;
        this.hewan = hewan;
    }

    public AgendaItem getAgenda() {
        return agenda;
    }

    public Hewan getHewan() {
        return hewan;
    }
}
