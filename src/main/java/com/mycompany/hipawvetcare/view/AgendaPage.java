/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.mycompany.hipawvetcare.view;

import com.mycompany.hipawvetcare.controller.PemeriksaanController;
import com.mycompany.hipawvetcare.model.AgendaItem;
import com.mycompany.hipawvetcare.model.DetailPasien;
import com.mycompany.hipawvetcare.model.Hewan;
import com.mycompany.hipawvetcare.model.User;
import java.sql.SQLException;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.util.function.Consumer;

/**
 *
 * @author syahrilfarhan
 */
public class AgendaPage extends javax.swing.JPanel {

    /**
     * Creates new form AgendaPage
     */
    
    private static final String[] KOLOM = {"Jam", "Hewan", "Jenis", "Pemilik", "Layanan", "Status"};
    private static final DateTimeFormatter FORMAT_JAM = DateTimeFormatter.ofPattern("HH:mm");

    private final PemeriksaanController controller;
    private final User petugas;
    private List<AgendaItem> agenda = List.of();
    private DefaultTableModel tableModel;
    
    public AgendaPage(PemeriksaanController controller, User petugas) {
        this.controller = controller;
        this.petugas = petugas;
        initComponents();

        // Model tabel dibuat di kode supaya sel pasti tidak bisa diedit
        tableModel = new DefaultTableModel(KOLOM, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblAgenda.setModel(tableModel);
    }

        /** Memuat antrean dari database lalu menampilkannya. */
    public void bukaMenuAgenda() {
        try {
            tampilkanAgenda(controller.bukaMenuAgenda(petugas));
        } catch (SQLException e) {
            tampilkanError("Database error: " + e.getMessage());
        } catch (SecurityException e) {
            tampilkanError(e.getMessage());
        }
    }

    private void pilihPasien() {
        int baris = tblAgenda.getSelectedRow();
        if (baris < 0) {
            JOptionPane.showMessageDialog(this, "Pilih pasien dari tabel terlebih dahulu.",
                    "Belum Memilih", JOptionPane.WARNING_MESSAGE);
            return;
        }
        AgendaItem item = agenda.get(tblAgenda.convertRowIndexToModel(baris));
        try {
            Optional<DetailPasien> detail = controller.pilihPasien(item.getIdReservasi(), petugas);
            bukaMenuAgenda();
            if (detail.isPresent()) {
                tampilkanDetail(detail.get());
                onPasienDipilih.accept(detail.get());
            } else {
                pesanDitangani();
            }
        } catch (SQLException e) {
            tampilkanError("Database error: " + e.getMessage());
        } catch (SecurityException e) {
            tampilkanError(e.getMessage());
        }
    }
    
    private Consumer<DetailPasien> onPasienDipilih = pasien -> {
    };

    public void setOnPasienDipilih(Consumer<DetailPasien> onPasienDipilih) {
        this.onPasienDipilih = onPasienDipilih;
    }

    private void tampilkanAgenda(List<AgendaItem> daftar) {
        agenda = daftar;
        tableModel.setRowCount(0);
        for (AgendaItem item : daftar) {
            tableModel.addRow(new Object[]{
                FORMAT_JAM.format(item.getJamReservasi()),
                item.getNamaHewan(),
                item.getJenisHewan(),
                item.getNamaPemilik(),
                item.getNamaLayanan(),
                teksStatus(item)
            });
        }
        if (daftar.isEmpty()) {
            pesanKosong();
        }
    }

    private void pesanKosong() {
        taDetailPasien.setText("Tidak ada antrean pemeriksaan hari ini.");
    }

    private void tampilkanDetail(DetailPasien detail) {
        Hewan hewan = detail.getHewan();
        AgendaItem item = detail.getAgenda();
        taDetailPasien.setText(String.join("\n",
                "Nama hewan : " + hewan.getNama(),
                "Jenis / ras : " + hewan.getJenis() + " / " + atauStrip(hewan.getRas()),
                "Umur : " + hewan.getUmur(),
                "Pemilik : " + item.getNamaPemilik(),
                "Layanan : " + item.getNamaLayanan(),
                "Jadwal : " + item.getTanggalReservasi() + " " + FORMAT_JAM.format(item.getJamReservasi())));
    }

    private void pesanDitangani() {
        JOptionPane.showMessageDialog(this,
                "Pasien ini sudah ditangani petugas lain atau tidak dapat diperiksa.",
                "Tidak Dapat Dipilih", JOptionPane.WARNING_MESSAGE);
    }

    private void tampilkanError(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private String teksStatus(AgendaItem item) {
        if (item.isSedangDiperiksa()) {
            return "Sedang diperiksa";
        }
        return switch (item.getStatusReservasi()) {
            case MENUNGGU -> "Menunggu";
            case DIKONFIRMASI -> "Dikonfirmasi";
            case SELESAI -> "Selesai";
            case DIBATALKAN -> "Dibatalkan";
        };
    }

    private String atauStrip(String teks) {
        return teks == null || teks.isBlank() ? "-" : teks;
    }
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        header = new javax.swing.JPanel();
        lblJudul = new javax.swing.JLabel();
        panelRefresh = new javax.swing.JPanel();
        btnRefresh = new javax.swing.JButton();
        scrollAgenda = new javax.swing.JScrollPane();
        tblAgenda = new javax.swing.JTable();
        bawah = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        taDetailPasien = new javax.swing.JTextArea();
        tombol = new javax.swing.JPanel();
        btnPilihPasien = new javax.swing.JButton();

        setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 15, 15, 15));
        setLayout(new java.awt.BorderLayout());

        header.setLayout(new java.awt.BorderLayout(10, 10));

        lblJudul.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblJudul.setText("Agenda Pemeriksaan Hari Ini");
        header.add(lblJudul, java.awt.BorderLayout.WEST);

        btnRefresh.setText("Muat Ulang");
        btnRefresh.addActionListener(this::btnRefreshActionPerformed);

        javax.swing.GroupLayout panelRefreshLayout = new javax.swing.GroupLayout(panelRefresh);
        panelRefresh.setLayout(panelRefreshLayout);
        panelRefreshLayout.setHorizontalGroup(
            panelRefreshLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelRefreshLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnRefresh, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        panelRefreshLayout.setVerticalGroup(
            panelRefreshLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelRefreshLayout.createSequentialGroup()
                .addContainerGap(20, Short.MAX_VALUE)
                .addComponent(btnRefresh)
                .addContainerGap())
        );

        header.add(panelRefresh, java.awt.BorderLayout.LINE_END);

        add(header, java.awt.BorderLayout.PAGE_START);

        tblAgenda.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Jam", "Hewan", "Jenis", "Pemilik", "Layanan", "Status"
            }
        ));
        scrollAgenda.setViewportView(tblAgenda);

        add(scrollAgenda, java.awt.BorderLayout.CENTER);

        bawah.setName("bawah "); // NOI18N
        bawah.setVerifyInputWhenFocusTarget(false);
        bawah.setLayout(new java.awt.BorderLayout(10, 0));

        jScrollPane1.setBorder(javax.swing.BorderFactory.createTitledBorder("Detail Pasien"));

        taDetailPasien.setEditable(false);
        taDetailPasien.setColumns(30);
        taDetailPasien.setLineWrap(true);
        taDetailPasien.setRows(7);
        taDetailPasien.setWrapStyleWord(true);
        jScrollPane1.setViewportView(taDetailPasien);

        bawah.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        btnPilihPasien.setText("Pilih Pasien");
        btnPilihPasien.addActionListener(this::btnPilihPasienActionPerformed);

        javax.swing.GroupLayout tombolLayout = new javax.swing.GroupLayout(tombol);
        tombol.setLayout(tombolLayout);
        tombolLayout.setHorizontalGroup(
            tombolLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tombolLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnPilihPasien)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        tombolLayout.setVerticalGroup(
            tombolLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tombolLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnPilihPasien)
                .addContainerGap(110, Short.MAX_VALUE))
        );

        bawah.add(tombol, java.awt.BorderLayout.LINE_END);

        add(bawah, java.awt.BorderLayout.SOUTH);
    }// </editor-fold>//GEN-END:initComponents

    private void btnPilihPasienActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPilihPasienActionPerformed
        // TODO add your handling code here:
         pilihPasien();
    }//GEN-LAST:event_btnPilihPasienActionPerformed

    private void btnRefreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshActionPerformed
        // TODO add your handling code here:
        bukaMenuAgenda();
    }//GEN-LAST:event_btnRefreshActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel bawah;
    private javax.swing.JButton btnPilihPasien;
    private javax.swing.JButton btnRefresh;
    private javax.swing.JPanel header;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblJudul;
    private javax.swing.JPanel panelRefresh;
    private javax.swing.JScrollPane scrollAgenda;
    private javax.swing.JTextArea taDetailPasien;
    private javax.swing.JTable tblAgenda;
    private javax.swing.JPanel tombol;
    // End of variables declaration//GEN-END:variables
}
