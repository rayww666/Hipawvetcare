/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.mycompany.hipawvetcare.view;

import com.mycompany.hipawvetcare.controller.PemeriksaanController;
import com.mycompany.hipawvetcare.model.DetailPasien;
import com.mycompany.hipawvetcare.model.Hewan;
import com.mycompany.hipawvetcare.model.ItemResep;
import com.mycompany.hipawvetcare.model.RekamMedis;
import com.mycompany.hipawvetcare.model.RingkasanPemeriksaan;
import com.mycompany.hipawvetcare.model.User;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import javax.swing.JOptionPane;

/**
 *
 * @author syahrilfarhan
 */
public class SelesaiPeriksaPage extends javax.swing.JPanel {
    
    private final PemeriksaanController controller;
    private final User petugas;
    private int idRekamMedisAktif;
    private Runnable onKembali = () -> { };
    private Runnable onSelesai = () -> { };

    /**
     * Creates new form SelesaiPeriksaPage
     * @param controller
     * @param petugas
     */
    public SelesaiPeriksaPage(PemeriksaanController controller, User petugas) {
        this.controller = controller;
        this.petugas = petugas;
        initComponents();
    }
    
    public void setOnKembali(Runnable onKembali) {
        this.onKembali = onKembali;
    }
    
    public void setOnSelesai(Runnable onSelesai) {
        this.onSelesai = onSelesai;
    }
    
    public void bukaRingkasan(DetailPasien pasien) {
        Hewan hewan = pasien.getHewan();
        lblPasien.setText(hewan.getNama() + " (" + hewan.getJenis() + "), pemilik "
                + pasien.getAgenda().getNamaPemilik());
        try {
            Optional<RingkasanPemeriksaan> ringkasan
                    = controller.bukaRingkasan(pasien.getAgenda().getIdReservasi(), petugas);
            if (ringkasan.isPresent()) {
                idRekamMedisAktif = ringkasan.get().getRekamMedis().getIdRekamMedis();
                tampilkanRingkasan(ringkasan.get());
            } else {
                pesanTidakBisaDibuka();
            }
        } catch (SQLException e) {
            tampilkanError("Database error: " + e.getMessage());
        } catch (SecurityException e) {
            tampilkanError(e.getMessage());
        }
    }
    
    private void selesaiPeriksa() {
        try {
            List<String> kesalahan = controller.selesaiPeriksa(idRekamMedisAktif, petugas);
            if (kesalahan.isEmpty()) {
                notifikasiBerhasil();
                onSelesai.run();
            } else {
                pesanKesalahan(kesalahan);
            }
        } catch (SQLException e) {
            tampilkanError("Database error: " + e.getMessage());
        } catch (SecurityException e) {
            tampilkanError(e.getMessage());
        }
    }
    
    private void tampilkanRingkasan(RingkasanPemeriksaan ringkasan) {
        RekamMedis rekamMedis = ringkasan.getRekamMedis();
        List<String> baris = new ArrayList<>();
        baris.add("REKAM MEDIS");
        baris.add("Berat badan : " + atauStrip(rekamMedis.getBeratBadan()) + " kg");
        baris.add("Hasil pemeriksaan : " + atauStrip(rekamMedis.getHasilPemeriksaan()));
        baris.add("Diagnosis : " + atauStrip(rekamMedis.getDiagnosis()));
        baris.add("Catatan tindakan : " + atauStrip(rekamMedis.getCatatanTindakan()));
        baris.add("");
        baris.add("RESEP OBAT");
        List<ItemResep> items = ringkasan.getResep().getItems();
        if (items.isEmpty()) {
            baris.add("(tidak ada obat dalam resep)");
        }
        int nomor = 1;
        for (ItemResep item : items) {
            baris.add(nomor++ + ". " + item.getNamaBarang() + " - jumlah "
                    + rapikanAngka(item.getJumlah()) + " - " + item.getDosisAturanPakai());
        }
        taRingkasan.setText(String.join("\n", baris));
        taRingkasan.setCaretPosition(0);
    }
    
    private String rapikanAngka(double nilai) {
        return BigDecimal.valueOf(nilai).stripTrailingZeros().toPlainString();
    }

    private String atauStrip(Object nilai) {
        return nilai == null || nilai.toString().isBlank() ? "-" : nilai.toString();
    }

    private void pesanKesalahan(List<String> kesalahan) {
        JOptionPane.showMessageDialog(this, String.join("\n", kesalahan),
                "Belum Dapat Diselesaikan", JOptionPane.WARNING_MESSAGE);
    }

    private void notifikasiBerhasil() {
        JOptionPane.showMessageDialog(this,
                "Pemeriksaan selesai. Rekam medis telah dikunci.",
                "Pemeriksaan Selesai", JOptionPane.INFORMATION_MESSAGE);
    }

    private void pesanTidakBisaDibuka() {
        JOptionPane.showMessageDialog(this,
                "Ringkasan tidak dapat dibuka. Rekam medis sudah dikunci atau bukan milik Anda.",
                "Tidak Dapat Dibuka", JOptionPane.WARNING_MESSAGE);
        onSelesai.run();
    }

    private void tampilkanError(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Error", JOptionPane.ERROR_MESSAGE);
    }



    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        SelesaiPeriksaPage = new javax.swing.JPanel();
        header = new javax.swing.JPanel();
        judul = new javax.swing.JPanel();
        lblJudul = new javax.swing.JLabel();
        lblPasien = new javax.swing.JLabel();
        panelKembali = new javax.swing.JPanel();
        btnKembali = new javax.swing.JButton();
        scrollRingkasan = new javax.swing.JScrollPane();
        taRingkasan = new javax.swing.JTextArea();
        bawah = new javax.swing.JPanel();
        lblPeringatan = new javax.swing.JLabel();
        panelTombol = new javax.swing.JPanel();
        btnSelesaiPeriksa = new javax.swing.JButton();

        setLayout(new java.awt.BorderLayout(10, 15));

        SelesaiPeriksaPage.setLayout(new java.awt.BorderLayout());

        header.setLayout(new java.awt.BorderLayout());

        judul.setLayout(new java.awt.BorderLayout());

        lblJudul.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblJudul.setText("Ringkasan Pemeriksaan");
        judul.add(lblJudul, java.awt.BorderLayout.NORTH);

        lblPasien.setText(" ");
        judul.add(lblPasien, java.awt.BorderLayout.SOUTH);

        header.add(judul, java.awt.BorderLayout.WEST);

        panelKembali.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT));

        btnKembali.setText("Kembali Ke Resep");
        btnKembali.addActionListener(this::btnKembaliActionPerformed);
        panelKembali.add(btnKembali);

        header.add(panelKembali, java.awt.BorderLayout.EAST);

        SelesaiPeriksaPage.add(header, java.awt.BorderLayout.NORTH);

        scrollRingkasan.setBorder(javax.swing.BorderFactory.createTitledBorder("Tinjau sebelum menyelesaikan"));

        taRingkasan.setEditable(false);
        taRingkasan.setColumns(40);
        taRingkasan.setLineWrap(true);
        taRingkasan.setRows(14);
        scrollRingkasan.setViewportView(taRingkasan);

        SelesaiPeriksaPage.add(scrollRingkasan, java.awt.BorderLayout.CENTER);

        bawah.setLayout(new java.awt.BorderLayout(0, 8));

        lblPeringatan.setText("Setelah diselesaikan, rekam medis dikunci dan tidak dapat diubah lagi.");
        bawah.add(lblPeringatan, java.awt.BorderLayout.NORTH);

        btnSelesaiPeriksa.setText("Selesai Periksa");
        btnSelesaiPeriksa.addActionListener(this::btnSelesaiPeriksaActionPerformed);
        panelTombol.add(btnSelesaiPeriksa);

        bawah.add(panelTombol, java.awt.BorderLayout.CENTER);

        SelesaiPeriksaPage.add(bawah, java.awt.BorderLayout.SOUTH);

        add(SelesaiPeriksaPage, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void btnSelesaiPeriksaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSelesaiPeriksaActionPerformed
        // TODO add your handling code here:
        selesaiPeriksa();
    }//GEN-LAST:event_btnSelesaiPeriksaActionPerformed

    private void btnKembaliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKembaliActionPerformed
        // TODO add your handling code here:
        onKembali.run();
    }//GEN-LAST:event_btnKembaliActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel SelesaiPeriksaPage;
    private javax.swing.JPanel bawah;
    private javax.swing.JButton btnKembali;
    private javax.swing.JButton btnSelesaiPeriksa;
    private javax.swing.JPanel header;
    private javax.swing.JPanel judul;
    private javax.swing.JLabel lblJudul;
    private javax.swing.JLabel lblPasien;
    private javax.swing.JLabel lblPeringatan;
    private javax.swing.JPanel panelKembali;
    private javax.swing.JPanel panelTombol;
    private javax.swing.JScrollPane scrollRingkasan;
    private javax.swing.JTextArea taRingkasan;
    // End of variables declaration//GEN-END:variables
}
