/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.mycompany.hipawvetcare.view;

import com.mycompany.hipawvetcare.controller.PemeriksaanController;
import com.mycompany.hipawvetcare.model.DetailPasien;
import com.mycompany.hipawvetcare.model.Hewan;
import com.mycompany.hipawvetcare.model.RiwayatKunjungan;
import com.mycompany.hipawvetcare.model.User;
import java.sql.SQLException;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.function.Consumer;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author syahrilfarhan
 */
public class RiwayatMedisPage extends javax.swing.JPanel {
    
    private static final String[] KOLOM = {"Tanggal", "Layanan", "Petugas", "Diagnosis"};
    private static final DateTimeFormatter FORMAT_TANGGAL = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    private final PemeriksaanController controller;
    private final User petugas;
    private List<RiwayatKunjungan> riwayat = List.of();
    private Runnable onKembali = () -> { };
    private DetailPasien pasienAktif;
    private Consumer<DetailPasien> onMulaiPemeriksaan = pasien -> {};
    private final DefaultTableModel tableModel;
    
    /**
     * Creates new form RiwayatMedisPage
     * @param controller
     * @param petugas
     */
     public RiwayatMedisPage(PemeriksaanController controller, User petugas) {
        this.controller = controller;
        this.petugas = petugas;
        initComponents();

        // Model dibuat di kode supaya sel pasti tidak bisa diedit
        tableModel = new DefaultTableModel(KOLOM, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblRiwayat.setModel(tableModel);

        tblRiwayat.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                tampilkanDetailKunjungan();
            }
        });
    }

    public void setOnKembali(Runnable onKembali) {
        this.onKembali = onKembali;
    }

    public void bukaRiwayat(DetailPasien pasien) {
        pasienAktif = pasien;
        Hewan hewan = pasien.getHewan();
        lblPasien.setText(hewan.getNama() + " (" + hewan.getJenis() + " / "
                + atauStrip(hewan.getRas()) + "), pemilik " + pasien.getAgenda().getNamaPemilik());
        try {
            tampilkanRiwayat(controller.getRiwayat(hewan.getIdHewan(), petugas));
        } catch (SQLException e) {
            tampilkanError("Database error: " + e.getMessage());
        } catch (SecurityException e) {
            tampilkanError(e.getMessage());
        }
    }

    private void tampilkanRiwayat(List<RiwayatKunjungan> daftar) {
        riwayat = daftar;
        tableModel.setRowCount(0);
        for (RiwayatKunjungan kunjungan : daftar) {
            tableModel.addRow(new Object[]{
                FORMAT_TANGGAL.format(kunjungan.getTanggalPemeriksaan()),
                kunjungan.getNamaLayanan(),
                kunjungan.getNamaTenagaMedis(),
                kunjungan.getDiagnosis()
            });
        }
        if (daftar.isEmpty()) {
            pesanBelumAda();
        } else {
            tblRiwayat.setRowSelectionInterval(0, 0);
        }
    }

    private void tampilkanDetailKunjungan() {
        int baris = tblRiwayat.getSelectedRow();
        if (baris < 0) {
            return;
        }
        RiwayatKunjungan kunjungan = riwayat.get(tblRiwayat.convertRowIndexToModel(baris));
        taDetailKunjungan.setText(String.join("\n",
                "Tanggal : " + FORMAT_TANGGAL.format(kunjungan.getTanggalPemeriksaan()),
                "Layanan : " + kunjungan.getNamaLayanan(),
                "Petugas : " + kunjungan.getNamaTenagaMedis(),
                "Berat badan : " + kunjungan.getBeratBadan() + " kg",
                "Hasil pemeriksaan : " + kunjungan.getHasilPemeriksaan(),
                "Diagnosis : " + kunjungan.getDiagnosis(),
                "Catatan tindakan : " + atauStrip(kunjungan.getCatatanTindakan())));
        taDetailKunjungan.setCaretPosition(0);
    }

    private void pesanBelumAda() {
        taDetailKunjungan.setText("Belum ada riwayat medis untuk hewan ini.");
    }

    private void tampilkanError(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private String atauStrip(String teks) {
        return teks == null || teks.isBlank() ? "-" : teks;
    }
  
    public void setOnMulaiPemeriksaan(Consumer<DetailPasien> onMulaiPemeriksaan) {
        this.onMulaiPemeriksaan = onMulaiPemeriksaan;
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
        judul = new javax.swing.JPanel();
        lblJudul = new javax.swing.JLabel();
        lblPasien = new javax.swing.JLabel();
        panelKembali = new javax.swing.JPanel();
        btnMulaiPemeriksaan = new javax.swing.JButton();
        btnKembali = new javax.swing.JButton();
        scrollRiwayat = new javax.swing.JScrollPane();
        tblRiwayat = new javax.swing.JTable();
        scrollDetail = new javax.swing.JScrollPane();
        taDetailKunjungan = new javax.swing.JTextArea();

        setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 15, 15, 15));
        setLayout(new java.awt.BorderLayout(10, 10));

        header.setLayout(new java.awt.BorderLayout());

        judul.setLayout(new java.awt.BorderLayout());

        lblJudul.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblJudul.setText("Riwayat Medis");
        judul.add(lblJudul, java.awt.BorderLayout.NORTH);

        lblPasien.setText(" ");
        judul.add(lblPasien, java.awt.BorderLayout.SOUTH);

        header.add(judul, java.awt.BorderLayout.WEST);

        panelKembali.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 5, 0));

        btnMulaiPemeriksaan.setText("Mulai Pemeriksaan");
        btnMulaiPemeriksaan.addActionListener(this::btnMulaiPemeriksaanActionPerformed);
        panelKembali.add(btnMulaiPemeriksaan);

        btnKembali.setText("Kembali ke Agenda");
        btnKembali.addActionListener(this::btnKembaliActionPerformed);
        panelKembali.add(btnKembali);

        header.add(panelKembali, java.awt.BorderLayout.EAST);

        add(header, java.awt.BorderLayout.PAGE_START);

        tblRiwayat.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Tanggal", "Layanan", "Petugas", "Diagnosis"
            }
        ));
        tblRiwayat.setRowHeight(26);
        tblRiwayat.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tblRiwayat.getTableHeader().setReorderingAllowed(false);
        scrollRiwayat.setViewportView(tblRiwayat);

        add(scrollRiwayat, java.awt.BorderLayout.CENTER);

        scrollDetail.setBorder(javax.swing.BorderFactory.createTitledBorder("Detail Kunjungan"));

        taDetailKunjungan.setEditable(false);
        taDetailKunjungan.setColumns(30);
        taDetailKunjungan.setLineWrap(true);
        taDetailKunjungan.setRows(9);
        taDetailKunjungan.setWrapStyleWord(true);
        scrollDetail.setViewportView(taDetailKunjungan);

        add(scrollDetail, java.awt.BorderLayout.SOUTH);
    }// </editor-fold>//GEN-END:initComponents

    private void btnKembaliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKembaliActionPerformed
        // TODO add your handling code here:
        onKembali.run();
    }//GEN-LAST:event_btnKembaliActionPerformed

    private void btnMulaiPemeriksaanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMulaiPemeriksaanActionPerformed
        // TODO add your handling code here:
         onMulaiPemeriksaan.accept(pasienAktif);
    }//GEN-LAST:event_btnMulaiPemeriksaanActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnKembali;
    private javax.swing.JButton btnMulaiPemeriksaan;
    private javax.swing.JPanel header;
    private javax.swing.JPanel judul;
    private javax.swing.JLabel lblJudul;
    private javax.swing.JLabel lblPasien;
    private javax.swing.JPanel panelKembali;
    private javax.swing.JScrollPane scrollDetail;
    private javax.swing.JScrollPane scrollRiwayat;
    private javax.swing.JTextArea taDetailKunjungan;
    private javax.swing.JTable tblRiwayat;
    // End of variables declaration//GEN-END:variables
}
