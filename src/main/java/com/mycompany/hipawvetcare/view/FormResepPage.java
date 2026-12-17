/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.mycompany.hipawvetcare.view;

import com.mycompany.hipawvetcare.controller.PemeriksaanController;
import com.mycompany.hipawvetcare.model.Barang;
import com.mycompany.hipawvetcare.model.DataFormItemResep;
import com.mycompany.hipawvetcare.model.DetailPasien;
import com.mycompany.hipawvetcare.model.Hewan;
import com.mycompany.hipawvetcare.model.ItemResep;
import com.mycompany.hipawvetcare.model.Resep;
import com.mycompany.hipawvetcare.model.User;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author syahrilfarhan
 */
public class FormResepPage extends javax.swing.JPanel {
    
    private static final String[] KOLOM_OBAT = {"Nama Obat", "Harga Satuan"};
    private static final String[] KOLOM_ITEM = {"Obat", "Jumlah", "Dosis / Aturan Pakai"};
    private static final String TEKS_BELUM_MEMILIH = "Pilih obat dari daftar di atas.";
    private static final NumberFormat FORMAT_RUPIAH
            = NumberFormat.getIntegerInstance(Locale.forLanguageTag("id-ID"));

    private final PemeriksaanController controller;
    private final User petugas;
    private int idRekamMedisAktif;
    private List<Barang> hasilPencarian = List.of();
    private Runnable onKembali = () -> { };
    private DefaultTableModel modelObat;
    private DefaultTableModel modelItemResep;

    /**
     * Creates new form FormResepPage
     */
    public FormResepPage(PemeriksaanController controller, User petugas) {
        this.controller = controller;
        this.petugas = petugas;
        initComponents();

        // Model dibuat di kode supaya sel pasti tidak bisa diedit
        modelObat = tabelTidakBisaDiedit(KOLOM_OBAT);
        tblObat.setModel(modelObat);
        modelItemResep = tabelTidakBisaDiedit(KOLOM_ITEM);
        tblItemResep.setModel(modelItemResep);

        tblObat.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                tampilkanObatTerpilih();
            }
        });
    }
    
    /** Aksi yang dijalankan saat tombol "Kembali ke Rekam Medis" atau input resep selesai. */
    public void setOnKembali(Runnable onKembali) {
        this.onKembali = onKembali;
    }

    /** Membuka form resep untuk rekam medis yang sedang diisi. */
    public void bukaFormResep(int idRekamMedis, DetailPasien pasien) {
        idRekamMedisAktif = idRekamMedis;
        Hewan hewan = pasien.getHewan();
        lblPasien.setText(hewan.getNama() + " (" + hewan.getJenis() + "), pemilik "
                + pasien.getAgenda().getNamaPemilik());
        tfCariObat.setText("");
        tfJumlah.setText("");
        tfDosisAturanPakai.setText("");
        if (muatResep()) {
            cariObat();
        }
    }

    /** @return false jika resep tidak bisa dibuka (layar kembali ke rekam medis) */
    private boolean muatResep() {
        try {
            Optional<Resep> resep = controller.bukaFormResep(idRekamMedisAktif, petugas);
            if (resep.isPresent()) {
                tampilkanItem(resep.get());
                return true;
            }
            pesanTidakBisaDibuka();
        } catch (SQLException e) {
            tampilkanError("Database error: " + e.getMessage());
        } catch (SecurityException e) {
            tampilkanError(e.getMessage());
        }
        return false;
    }

    private void cariObat() {
        try {
            hasilPencarian = controller.cariObat(tfCariObat.getText(), petugas);
            tampilkanDaftarObat(hasilPencarian);
        } catch (SQLException e) {
            tampilkanError("Database error: " + e.getMessage());
        } catch (SecurityException e) {
            tampilkanError(e.getMessage());
        }
    }

    private void tambahItem() {
        int baris = tblObat.getSelectedRow();
        int idBarang = baris < 0
                ? 0
                : hasilPencarian.get(tblObat.convertRowIndexToModel(baris)).getIdBarang();
        DataFormItemResep dataForm = new DataFormItemResep(
                idBarang, tfJumlah.getText(), tfDosisAturanPakai.getText());
        try {
            List<String> kesalahan = controller.tambahItem(idRekamMedisAktif, dataForm, petugas);
            if (!kesalahan.isEmpty()) {
                pesanKesalahan(kesalahan);
                return;
            }
            tfJumlah.setText("");
            tfDosisAturanPakai.setText("");
            muatResep();
        } catch (SQLException e) {
            tampilkanError("Database error: " + e.getMessage());
        } catch (SecurityException e) {
            tampilkanError(e.getMessage());
        }
    }

    private void selesaiInput() {
        try {
            Optional<Resep> resep = controller.selesaiInput(idRekamMedisAktif, petugas);
            if (resep.isPresent()) {
                notifikasiBerhasil(resep.get().getItems().size());
                onKembali.run();
            } else {
                pesanTidakBisaDibuka();
            }
        } catch (SQLException e) {
            tampilkanError("Database error: " + e.getMessage());
        } catch (SecurityException e) {
            tampilkanError(e.getMessage());
        }
    }

    private void tampilkanDaftarObat(List<Barang> daftar) {
        modelObat.setRowCount(0);
        for (Barang obat : daftar) {
            modelObat.addRow(new Object[]{
                obat.getNamaBarang(),
                "Rp " + FORMAT_RUPIAH.format(obat.getHargaSatuan())
            });
        }
        lblObatTerpilih.setText(daftar.isEmpty() ? "Obat tidak ditemukan." : TEKS_BELUM_MEMILIH);
    }

    private void tampilkanItem(Resep resep) {
        modelItemResep.setRowCount(0);
        for (ItemResep item : resep.getItems()) {
            modelItemResep.addRow(new Object[]{
                item.getNamaBarang(),
                item.getJumlah(),
                item.getDosisAturanPakai()
            });
        }
    }

    private void tampilkanObatTerpilih() {
        int baris = tblObat.getSelectedRow();
        if (baris >= 0) {
            Barang obat = hasilPencarian.get(tblObat.convertRowIndexToModel(baris));
            lblObatTerpilih.setText("Obat terpilih: " + obat.getNamaBarang());
        }
    }

    private void pesanKesalahan(List<String> kesalahan) {
        JOptionPane.showMessageDialog(this, String.join("\n", kesalahan),
                "Isian Belum Lengkap", JOptionPane.WARNING_MESSAGE);
    }

    private void notifikasiBerhasil(int jumlahItem) {
        String pesan = jumlahItem == 0
                ? "Resep kosong: tidak ada obat yang dicatat."
                : "Resep tersimpan dengan " + jumlahItem + " item obat.";
        JOptionPane.showMessageDialog(this, pesan, "Resep", JOptionPane.INFORMATION_MESSAGE);
    }

    private void pesanTidakBisaDibuka() {
        JOptionPane.showMessageDialog(this,
                "Resep tidak dapat dibuka. Rekam medis sudah dikunci atau bukan milik Anda.",
                "Tidak Dapat Dibuka", JOptionPane.WARNING_MESSAGE);
        onKembali.run();
    }

    private void tampilkanError(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private static DefaultTableModel tabelTidakBisaDiedit(String[] kolom) {
        return new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        FormResepPage = new javax.swing.JPanel();
        header = new javax.swing.JPanel();
        judul = new javax.swing.JPanel();
        lblJudul = new javax.swing.JLabel();
        lblPasien = new javax.swing.JLabel();
        panelKembali = new javax.swing.JPanel();
        btnKembali = new javax.swing.JButton();
        isi = new javax.swing.JPanel();
        panelKiri = new javax.swing.JPanel();
        pencarian = new javax.swing.JPanel();
        tfCariObat = new javax.swing.JTextField();
        btnCariObat = new javax.swing.JButton();
        scrollObat = new javax.swing.JScrollPane();
        tblObat = new javax.swing.JTable();
        formIsian = new javax.swing.JPanel();
        lblObatTerpilih = new javax.swing.JLabel();
        panelIsian = new javax.swing.JPanel();
        lblJumlah = new javax.swing.JLabel();
        tfJumlah = new javax.swing.JTextField();
        lblDosis = new javax.swing.JLabel();
        tfDosisAturanPakai = new javax.swing.JTextField();
        panelTambah = new javax.swing.JPanel();
        btnTambahItem = new javax.swing.JButton();
        penelKanan = new javax.swing.JPanel();
        scrollItem = new javax.swing.JScrollPane();
        tblItemResep = new javax.swing.JTable();
        panelSelesai = new javax.swing.JPanel();
        btnSelesaiInput = new javax.swing.JButton();

        setLayout(new java.awt.BorderLayout(15, 15));

        FormResepPage.setLayout(new java.awt.BorderLayout(10, 10));

        header.setLayout(new java.awt.BorderLayout(10, 10));

        judul.setLayout(new java.awt.BorderLayout(10, 10));

        lblJudul.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblJudul.setText("Resep Obat");
        judul.add(lblJudul, java.awt.BorderLayout.CENTER);

        lblPasien.setText(" ");
        judul.add(lblPasien, java.awt.BorderLayout.SOUTH);

        header.add(judul, java.awt.BorderLayout.WEST);

        btnKembali.setText("Kembali Ke Rekam Medis");
        btnKembali.addActionListener(this::btnKembaliActionPerformed);
        panelKembali.add(btnKembali);

        header.add(panelKembali, java.awt.BorderLayout.EAST);

        FormResepPage.add(header, java.awt.BorderLayout.NORTH);

        isi.setLayout(new java.awt.GridLayout(1, 2, 10, 0));

        panelKiri.setBorder(javax.swing.BorderFactory.createTitledBorder("Cari Obat"));
        panelKiri.setLayout(new java.awt.BorderLayout(5, 5));

        pencarian.setLayout(new java.awt.BorderLayout(5, 5));

        tfCariObat.setText(" ");
        tfCariObat.addActionListener(this::tfCariObatActionPerformed);
        pencarian.add(tfCariObat, java.awt.BorderLayout.CENTER);

        btnCariObat.setText("Cari");
        btnCariObat.addActionListener(this::btnCariObatActionPerformed);
        pencarian.add(btnCariObat, java.awt.BorderLayout.EAST);

        panelKiri.add(pencarian, java.awt.BorderLayout.NORTH);

        tblObat.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Nama Obat", "Harga Satuan"
            }
        ));
        scrollObat.setViewportView(tblObat);

        panelKiri.add(scrollObat, java.awt.BorderLayout.CENTER);

        formIsian.setLayout(new java.awt.BorderLayout(0, 4));

        lblObatTerpilih.setText("Pilih obat dari daftar di atas");
        formIsian.add(lblObatTerpilih, java.awt.BorderLayout.NORTH);

        panelIsian.setLayout(new java.awt.GridLayout(2, 0, 2, 4));

        lblJumlah.setText("Jumlah");
        panelIsian.add(lblJumlah);

        tfJumlah.setText(" ");
        panelIsian.add(tfJumlah);

        lblDosis.setText("Dosis/Aturan Pakai");
        panelIsian.add(lblDosis);

        tfDosisAturanPakai.setText(" ");
        panelIsian.add(tfDosisAturanPakai);

        formIsian.add(panelIsian, java.awt.BorderLayout.CENTER);

        panelTambah.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT));

        btnTambahItem.setText("Tambah Ke Resep");
        btnTambahItem.addActionListener(this::btnTambahItemActionPerformed);
        panelTambah.add(btnTambahItem);

        formIsian.add(panelTambah, java.awt.BorderLayout.SOUTH);

        panelKiri.add(formIsian, java.awt.BorderLayout.SOUTH);

        isi.add(panelKiri);

        penelKanan.setBorder(javax.swing.BorderFactory.createTitledBorder("Item Resep"));
        penelKanan.setLayout(new java.awt.BorderLayout());

        tblItemResep.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Obat", "Jumlah", "Dosis/Aturan Pakai"
            }
        ));
        scrollItem.setViewportView(tblItemResep);

        penelKanan.add(scrollItem, java.awt.BorderLayout.CENTER);

        isi.add(penelKanan);

        FormResepPage.add(isi, java.awt.BorderLayout.CENTER);

        btnSelesaiInput.setText("Selesaikan Input Resep");
        btnSelesaiInput.addActionListener(this::btnSelesaiInputActionPerformed);
        panelSelesai.add(btnSelesaiInput);

        FormResepPage.add(panelSelesai, java.awt.BorderLayout.SOUTH);

        add(FormResepPage, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void btnKembaliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKembaliActionPerformed
        // TODO add your handling code here:
        onKembali.run();
    }//GEN-LAST:event_btnKembaliActionPerformed

    private void btnCariObatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariObatActionPerformed
        // TODO add your handling code here:
        cariObat();
    }//GEN-LAST:event_btnCariObatActionPerformed

    private void tfCariObatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tfCariObatActionPerformed
        // TODO add your handling code here:
        cariObat();
    }//GEN-LAST:event_tfCariObatActionPerformed

    private void btnTambahItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahItemActionPerformed
        // TODO add your handling code here:
        tambahItem();
    }//GEN-LAST:event_btnTambahItemActionPerformed

    private void btnSelesaiInputActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSelesaiInputActionPerformed
        // TODO add your handling code here:
        selesaiInput();
    }//GEN-LAST:event_btnSelesaiInputActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel FormResepPage;
    private javax.swing.JButton btnCariObat;
    private javax.swing.JButton btnKembali;
    private javax.swing.JButton btnSelesaiInput;
    private javax.swing.JButton btnTambahItem;
    private javax.swing.JPanel formIsian;
    private javax.swing.JPanel header;
    private javax.swing.JPanel isi;
    private javax.swing.JPanel judul;
    private javax.swing.JLabel lblDosis;
    private javax.swing.JLabel lblJudul;
    private javax.swing.JLabel lblJumlah;
    private javax.swing.JLabel lblObatTerpilih;
    private javax.swing.JLabel lblPasien;
    private javax.swing.JPanel panelIsian;
    private javax.swing.JPanel panelKembali;
    private javax.swing.JPanel panelKiri;
    private javax.swing.JPanel panelSelesai;
    private javax.swing.JPanel panelTambah;
    private javax.swing.JPanel pencarian;
    private javax.swing.JPanel penelKanan;
    private javax.swing.JScrollPane scrollItem;
    private javax.swing.JScrollPane scrollObat;
    private javax.swing.JTable tblItemResep;
    private javax.swing.JTable tblObat;
    private javax.swing.JTextField tfCariObat;
    private javax.swing.JTextField tfDosisAturanPakai;
    private javax.swing.JTextField tfJumlah;
    // End of variables declaration//GEN-END:variables
}
