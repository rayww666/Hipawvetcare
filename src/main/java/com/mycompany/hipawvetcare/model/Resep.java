/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hipawvetcare.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author syahrilfarhan
 */
public class Resep {
     private final int idResep;
    private final int idRekamMedis;
    private final List<ItemResep> items = new ArrayList<>();

    public Resep(int idResep, int idRekamMedis) {
        this.idResep = idResep;
        this.idRekamMedis = idRekamMedis;
    }

    public void tambahItem(ItemResep item) {
        items.add(Objects.requireNonNull(item, "item resep tidak boleh null"));
    }

    public List<ItemResep> getItems() {
        return Collections.unmodifiableList(items);
    }

    public int getIdResep() {
        return idResep;
    }

    public int getIdRekamMedis() {
        return idRekamMedis;
    }
}
