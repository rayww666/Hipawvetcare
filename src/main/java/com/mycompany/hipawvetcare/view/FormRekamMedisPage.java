/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.mycompany.hipawvetcare.view;

import com.mycompany.hipawvetcare.controller.PemeriksaanController;
import com.mycompany.hipawvetcare.model.DataFormRekamMedis;
import com.mycompany.hipawvetcare.model.DetailPasien;
import com.mycompany.hipawvetcare.model.Hewan;
import com.mycompany.hipawvetcare.model.RekamMedis;
import com.mycompany.hipawvetcare.model.User;
import java.sql.SQLException;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;
import java.util.function.BiConsumer;
import javax.swing.JOptionPane;

/**
 *
 * @author syahrilfarhan
 */
public class FormRekamMedisPage extends javax.swing.JPanel {

    private static final DateTimeFormatter FORMAT_WAKTU = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    private final PemeriksaanController controller;
    private final User petugas;
    private DetailPasien pasienAktif;
    private RekamMedis rekamMedisAktif;
    private Runnable onKembali = () -> { };
    private BiConsumer<DetailPasien, RekamMedis> onLanjutResep = (pasien, rekamMedis) -> { };

    /**
     * Creates new form FormRekamMedisPage
     */
    public FormRekamMedisPage(PemeriksaanController controller, User petugas) {
        this.controller = controller;
        this.petugas = petugas;
        initComponents();
    }
    
    public void setOnKembali(Runnable onKembali) {
        this.onKembali = onKembali;
    }
    
    public void setOnLanjutResep(BiConsumer<DetailPasien, RekamMedis> onLanjutResep) {
        this.onLanjutResep = onLanjutResep;
    }
    
    public void mulaiPeriksa(DetailPasien pasien) {
        pasienAktif = pasien;
        btnLanjutResep.setEnabled(false);
        Hewan hewan = pasien.getHewan();
        lblPasien.setText(hewan.getNama() + " (" + hewan.getJenis() + "), pemilik "
                + pasien.getAgenda().getNamaPemilik());
        try {
            Optional<RekamMedis> rekamMedis
                    = controller.mulaiPeriksa(pasien.getAgenda().getIdReservasi(), petugas);
            if (rekamMedis.isPresent()) {
                tampilkanForm(rekamMedis.get());
            } else {
                pesanTidakBisaDibuka();
            }
        } catch (SQLException e) {
            tampilkanError("Database error: " + e.getMessage());
        } catch (SecurityException e) {
            tampilkanError(e.getMessage());
        }
    }
    
    private void simpan() {
        DataFormRekamMedis dataForm = new DataFormRekamMedis(
                tfBeratBadan.getText(),
                taHasilPemeriksaan.getText(),
                taDiagnosis.getText(),
                taCatatanTindakan.getText());
        try {
            List<String> kesalahan = controller.kirimData(dataForm, petugas);
            if (!kesalahan.isEmpty()) {
                pesanKesalahan(kesalahan);
                return;
            }
            boolean tersimpan = controller.simpanRekamMedis(
                    pasienAktif.getAgenda().getIdReservasi(), dataForm, petugas);
            if (tersimpan) {
                notifikasiBerhasil();
                btnLanjutResep.setEnabled(true);
            } else {
                pesanGagalSimpan();
            }
        } catch (SQLException e) {
            tampilkanError("Database error: " + e.getMessage());
        } catch (SecurityException e) {
            tampilkanError(e.getMessage());
        }
    }

    private void tampilkanForm(RekamMedis rekamMedis) {
        rekamMedisAktif = rekamMedis;
        lblStatusRekam.setText("Status: " + rekamMedis.getStatusRekam()
                + " | Mulai: " + FORMAT_WAKTU.format(rekamMedis.getWaktuMulai()));
        Double beratBadan = rekamMedis.getBeratBadan();
        tfBeratBadan.setText(beratBadan == null ? "" : String.valueOf(beratBadan));
        taHasilPemeriksaan.setText(atauKosong(rekamMedis.getHasilPemeriksaan()));
        taDiagnosis.setText(atauKosong(rekamMedis.getDiagnosis()));
        taCatatanTindakan.setText(atauKosong(rekamMedis.getCatatanTindakan()));
        btnLanjutResep.setEnabled(draftLengkap(rekamMedis));
    }
    
    private boolean draftLengkap(RekamMedis rekamMedis) {
    return rekamMedis.getBeratBadan() != null
            && rekamMedis.getHasilPemeriksaan() != null
            && !rekamMedis.getHasilPemeriksaan().isBlank()
            && rekamMedis.getDiagnosis() != null
            && !rekamMedis.getDiagnosis().isBlank();
    }
    
     private void pesanKesalahan(List<String> kesalahan) {
        JOptionPane.showMessageDialog(this, String.join("\n", kesalahan),
                "Isian Belum Lengkap", JOptionPane.WARNING_MESSAGE);
    }

    private void notifikasiBerhasil() {
        JOptionPane.showMessageDialog(this, "Draf rekam medis tersimpan.",
                "Berhasil", JOptionPane.INFORMATION_MESSAGE);
    }

    private void pesanGagalSimpan() {
        JOptionPane.showMessageDialog(this,
                "Draf tidak dapat disimpan. Rekam medis sudah dikunci atau bukan milik Anda.",
                "Gagal Menyimpan", JOptionPane.WARNING_MESSAGE);
    }

    private void pesanTidakBisaDibuka() {
        JOptionPane.showMessageDialog(this,
                "Pemeriksaan pasien ini tidak dapat dibuka. Pasien belum dipilih atau sudah ditangani petugas lain.",
                "Tidak Dapat Dibuka", JOptionPane.WARNING_MESSAGE);
        onKembali.run();
    }

    private void tampilkanError(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private String atauKosong(String teks) {
        return teks == null ? "" : teks;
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
        lblStatusRekam = new javax.swing.JLabel();
        panelKembali = new javax.swing.JPanel();
        btnKembali = new javax.swing.JButton();
        panelForm = new javax.swing.JPanel();
        rowBerat = new javax.swing.JPanel();
        lblBerat = new javax.swing.JLabel();
        tfBeratBadan = new javax.swing.JTextField();
        panelArea = new javax.swing.JPanel();
        rowHasil = new javax.swing.JPanel();
        lblHasil = new javax.swing.JLabel();
        scrollHasil = new javax.swing.JScrollPane();
        taHasilPemeriksaan = new javax.swing.JTextArea();
        rowDiagnosis = new javax.swing.JPanel();
        lblDiagnosis = new javax.swing.JLabel();
        scrollDiagnosis = new javax.swing.JScrollPane();
        taDiagnosis = new javax.swing.JTextArea();
        rowCatatan = new javax.swing.JPanel();
        lblCatatan = new javax.swing.JLabel();
        scrollCatatan = new javax.swing.JScrollPane();
        taCatatanTindakan = new javax.swing.JTextArea();
        panelSimpan = new javax.swing.JPanel();
        btnSimpanDraf = new javax.swing.JButton();
        btnLanjutResep = new javax.swing.JButton();

        setLayout(new java.awt.BorderLayout(10, 10));

        header.setLayout(new java.awt.BorderLayout());

        judul.setLayout(new java.awt.BorderLayout());

        lblJudul.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblJudul.setText("Pemeriksaan - Rekam Medis");
        judul.add(lblJudul, java.awt.BorderLayout.NORTH);

        lblPasien.setText(" ");
        judul.add(lblPasien, java.awt.BorderLayout.CENTER);

        lblStatusRekam.setText(" ");
        judul.add(lblStatusRekam, java.awt.BorderLayout.SOUTH);

        header.add(judul, java.awt.BorderLayout.CENTER);

        panelKembali.setRequestFocusEnabled(false);

        btnKembali.setText("Kembali ke Agenda");
        btnKembali.addActionListener(this::btnKembaliActionPerformed);

        javax.swing.GroupLayout panelKembaliLayout = new javax.swing.GroupLayout(panelKembali);
        panelKembali.setLayout(panelKembaliLayout);
        panelKembaliLayout.setHorizontalGroup(
            panelKembaliLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelKembaliLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnKembali)
                .addContainerGap())
        );
        panelKembaliLayout.setVerticalGroup(
            panelKembaliLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelKembaliLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnKembali)
                .addContainerGap(28, Short.MAX_VALUE))
        );

        header.add(panelKembali, java.awt.BorderLayout.EAST);

        add(header, java.awt.BorderLayout.NORTH);

        panelForm.setLayout(new java.awt.BorderLayout());

        rowBerat.setVerifyInputWhenFocusTarget(false);
        rowBerat.setLayout(new java.awt.BorderLayout());

        lblBerat.setText("Berat badan (kg)");
        rowBerat.add(lblBerat, java.awt.BorderLayout.PAGE_START);

        tfBeratBadan.setColumns(10);
        tfBeratBadan.addActionListener(this::tfBeratBadanActionPerformed);
        rowBerat.add(tfBeratBadan, java.awt.BorderLayout.CENTER);

        panelForm.add(rowBerat, java.awt.BorderLayout.NORTH);

        panelArea.setLayout(new java.awt.GridLayout(3, 1, 0, 6));

        rowHasil.setLayout(new java.awt.BorderLayout());

        lblHasil.setText("Hasil Pemeriksaan");
        rowHasil.add(lblHasil, java.awt.BorderLayout.NORTH);

        taHasilPemeriksaan.setColumns(20);
        taHasilPemeriksaan.setRows(5);
        scrollHasil.setViewportView(taHasilPemeriksaan);

        rowHasil.add(scrollHasil, java.awt.BorderLayout.CENTER);

        panelArea.add(rowHasil);

        rowDiagnosis.setLayout(new java.awt.BorderLayout());

        lblDiagnosis.setText("Diagnosis");
        rowDiagnosis.add(lblDiagnosis, java.awt.BorderLayout.NORTH);

        taDiagnosis.setColumns(20);
        taDiagnosis.setRows(5);
        scrollDiagnosis.setViewportView(taDiagnosis);

        rowDiagnosis.add(scrollDiagnosis, java.awt.BorderLayout.CENTER);

        panelArea.add(rowDiagnosis);

        rowCatatan.setLayout(new java.awt.BorderLayout());

        lblCatatan.setText("tindakan (opsional)");
        rowCatatan.add(lblCatatan, java.awt.BorderLayout.NORTH);

        taCatatanTindakan.setColumns(20);
        taCatatanTindakan.setRows(5);
        scrollCatatan.setViewportView(taCatatanTindakan);

        rowCatatan.add(scrollCatatan, java.awt.BorderLayout.CENTER);

        panelArea.add(rowCatatan);

        panelForm.add(panelArea, java.awt.BorderLayout.CENTER);

        add(panelForm, java.awt.BorderLayout.CENTER);

        btnSimpanDraf.setText("Simpan Draf");
        btnSimpanDraf.addActionListener(this::btnSimpanDrafActionPerformed);
        panelSimpan.add(btnSimpanDraf);

        btnLanjutResep.setText("Lanjut ke Resep");
        btnLanjutResep.setEnabled(false);
        btnLanjutResep.addActionListener(this::btnLanjutResepActionPerformed);
        panelSimpan.add(btnLanjutResep);

        add(panelSimpan, java.awt.BorderLayout.SOUTH);
    }// </editor-fold>//GEN-END:initComponents

    private void tfBeratBadanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tfBeratBadanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tfBeratBadanActionPerformed

    private void btnSimpanDrafActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanDrafActionPerformed
        // TODO add your handling code here:
        simpan();
    }//GEN-LAST:event_btnSimpanDrafActionPerformed

    private void btnKembaliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKembaliActionPerformed
        // TODO add your handling code here:
        onKembali.run();
    }//GEN-LAST:event_btnKembaliActionPerformed

    private void btnLanjutResepActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLanjutResepActionPerformed
        // TODO add your handling code here:
       onLanjutResep.accept(pasienAktif, rekamMedisAktif);
    }//GEN-LAST:event_btnLanjutResepActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnKembali;
    private javax.swing.JButton btnLanjutResep;
    private javax.swing.JButton btnSimpanDraf;
    private javax.swing.JPanel header;
    private javax.swing.JPanel judul;
    private javax.swing.JLabel lblBerat;
    private javax.swing.JLabel lblCatatan;
    private javax.swing.JLabel lblDiagnosis;
    private javax.swing.JLabel lblHasil;
    private javax.swing.JLabel lblJudul;
    private javax.swing.JLabel lblPasien;
    private javax.swing.JLabel lblStatusRekam;
    private javax.swing.JPanel panelArea;
    private javax.swing.JPanel panelForm;
    private javax.swing.JPanel panelKembali;
    private javax.swing.JPanel panelSimpan;
    private javax.swing.JPanel rowBerat;
    private javax.swing.JPanel rowCatatan;
    private javax.swing.JPanel rowDiagnosis;
    private javax.swing.JPanel rowHasil;
    private javax.swing.JScrollPane scrollCatatan;
    private javax.swing.JScrollPane scrollDiagnosis;
    private javax.swing.JScrollPane scrollHasil;
    private javax.swing.JTextArea taCatatanTindakan;
    private javax.swing.JTextArea taDiagnosis;
    private javax.swing.JTextArea taHasilPemeriksaan;
    private javax.swing.JTextField tfBeratBadan;
    // End of variables declaration//GEN-END:variables
}
