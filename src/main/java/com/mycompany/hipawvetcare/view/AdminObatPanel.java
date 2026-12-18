package com.mycompany.hipawvetcare.view;

import com.mycompany.hipawvetcare.controller.AdministrasiController;
import com.mycompany.hipawvetcare.model.Barang;
import com.mycompany.hipawvetcare.model.KategoriBarang;
import com.mycompany.hipawvetcare.model.User;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author LEGION
 */
public class AdminObatPanel extends JPanel {

    private static final String[] KOLOM = {
        "ID", "Nama Produk / Obat", "Kategori", "Stok", "Harga Satuan"
    };

    private final AdministrasiController controller;
    private final User staff;
    private List<Barang> daftarBarang = List.of();
    private int selectedIdBarang = 0;

    private final DefaultTableModel tableModel;
    private final JTable tblBarang;
    private final JTextField tfCari;
    private final JTextField tfNamaBarang;
    private final JComboBox<KategoriBarang> cbKategori;
    private final JTextField tfStok;
    private final JTextField tfHargaSatuan;

    public AdminObatPanel(AdministrasiController controller, User staff) {
        this.controller = controller;
        this.staff = staff;

        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        setLayout(new BorderLayout(10, 10));

        JPanel header = new JPanel(new BorderLayout(10, 8));
        JLabel lblJudul = new JLabel("Kelola Produk & Stok Obat");
        lblJudul.setFont(new Font("Segoe UI", Font.BOLD, 18));
        header.add(lblJudul, BorderLayout.NORTH);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        searchPanel.add(new JLabel("Cari Nama:"));
        tfCari = new JTextField(20);
        searchPanel.add(tfCari);
        JButton btnCari = new JButton("Cari");
        JButton btnRefresh = new JButton("Muat Ulang");
        searchPanel.add(btnCari);
        searchPanel.add(btnRefresh);
        header.add(searchPanel, BorderLayout.CENTER);
        add(header, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(KOLOM, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblBarang = new JTable(tableModel);
        tblBarang.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblBarang.getTableHeader().setReorderingAllowed(false);
        add(new JScrollPane(tblBarang), BorderLayout.CENTER);

        JPanel formPanel = new JPanel(new BorderLayout(8, 8));
        formPanel.setBorder(BorderFactory.createTitledBorder("Data Produk / Obat"));

        JPanel gridForm = new JPanel(new GridLayout(2, 4, 10, 8));
        gridForm.add(new JLabel("Nama Produk / Obat:"));
        tfNamaBarang = new JTextField();
        gridForm.add(tfNamaBarang);

        gridForm.add(new JLabel("Kategori:"));
        cbKategori = new JComboBox<>(KategoriBarang.values());
        gridForm.add(cbKategori);

        gridForm.add(new JLabel("Stok:"));
        tfStok = new JTextField();
        gridForm.add(tfStok);

        gridForm.add(new JLabel("Harga Satuan (Rp):"));
        tfHargaSatuan = new JTextField();
        gridForm.add(tfHargaSatuan);

        formPanel.add(gridForm, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 4));
        JButton btnTambah = new JButton("Tambah");
        JButton btnSimpan = new JButton("Simpan Perubahan");
        JButton btnHapus = new JButton("Hapus");
        JButton btnClear = new JButton("Bersihkan");
        buttonPanel.add(btnTambah);
        buttonPanel.add(btnSimpan);
        buttonPanel.add(btnHapus);
        buttonPanel.add(btnClear);
        formPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(formPanel, BorderLayout.SOUTH);

        btnCari.addActionListener(e -> muatData());
        tfCari.addActionListener(e -> muatData());
        btnRefresh.addActionListener(e -> {
            tfCari.setText("");
            muatData();
        });
        btnTambah.addActionListener(e -> tambahBarang());
        btnSimpan.addActionListener(e -> simpanPerubahan());
        btnHapus.addActionListener(e -> hapusBarang());
        btnClear.addActionListener(e -> bersihkanForm());

        tblBarang.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                isiFormDariTabel();
            }
        });
    }

    public void muatData() {
        try {
            daftarBarang = controller.getAllBarang(staff, tfCari.getText());
            tableModel.setRowCount(0);
            for (Barang barang : daftarBarang) {
                tableModel.addRow(new Object[]{
                    barang.getIdBarang(),
                    barang.getNamaBarang(),
                    barang.getKategoriBarang(),
                    rapikanAngka(barang.getStok()),
                    "Rp " + barang.getHargaSatuan()
                });
            }
        } catch (SQLException e) {
            tampilkanError("Database error: " + e.getMessage());
        } catch (SecurityException e) {
            tampilkanError(e.getMessage());
        }
    }

    private void tambahBarang() {
        String nama = tfNamaBarang.getText().trim();
        KategoriBarang kategori = (KategoriBarang) cbKategori.getSelectedItem();
        if (nama.isEmpty() || tfStok.getText().trim().isEmpty() || tfHargaSatuan.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Lengkapi semua data produk/obat terlebih dahulu.",
                    "Data Belum Lengkap", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            double stok = Double.parseDouble(tfStok.getText().trim().replace(',', '.'));
            int harga = Integer.parseInt(tfHargaSatuan.getText().trim());
            if (controller.addBarang(staff, nama, kategori, stok, harga)) {
                JOptionPane.showMessageDialog(this, "Produk/obat berhasil ditambahkan.",
                        "Berhasil", JOptionPane.INFORMATION_MESSAGE);
                bersihkanForm();
                muatData();
            } else {
                JOptionPane.showMessageDialog(this, "Stok dan harga tidak boleh bernilai negatif.",
                        "Input Tidak Valid", JOptionPane.WARNING_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Stok dan harga harus berupa angka.",
                    "Input Tidak Valid", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException e) {
            tampilkanError("Database error: " + e.getMessage());
        } catch (SecurityException e) {
            tampilkanError(e.getMessage());
        }
    }

    private void simpanPerubahan() {
        if (selectedIdBarang <= 0) {
            JOptionPane.showMessageDialog(this, "Pilih produk/obat dari tabel terlebih dahulu.",
                    "Belum Memilih", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String nama = tfNamaBarang.getText().trim();
        KategoriBarang kategori = (KategoriBarang) cbKategori.getSelectedItem();
        if (nama.isEmpty() || tfStok.getText().trim().isEmpty() || tfHargaSatuan.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Lengkapi semua data produk/obat terlebih dahulu.",
                    "Data Belum Lengkap", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            double stok = Double.parseDouble(tfStok.getText().trim().replace(',', '.'));
            int harga = Integer.parseInt(tfHargaSatuan.getText().trim());
            if (controller.updateBarang(staff, selectedIdBarang, nama, kategori, stok, harga)) {
                JOptionPane.showMessageDialog(this, "Data dan stok produk/obat berhasil diperbarui.",
                        "Berhasil", JOptionPane.INFORMATION_MESSAGE);
                bersihkanForm();
                muatData();
            } else {
                JOptionPane.showMessageDialog(this, "Data tidak valid. Stok dan harga minimal 0.",
                        "Input Tidak Valid", JOptionPane.WARNING_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Stok dan harga harus berupa angka.",
                    "Input Tidak Valid", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException e) {
            tampilkanError("Database error: " + e.getMessage());
        } catch (SecurityException e) {
            tampilkanError(e.getMessage());
        }
    }

    private void hapusBarang() {
        if (selectedIdBarang <= 0) {
            JOptionPane.showMessageDialog(this, "Pilih produk/obat dari tabel terlebih dahulu.",
                    "Belum Memilih", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int konfirmasi = JOptionPane.showConfirmDialog(this,
                "Yakin ingin menghapus produk/obat ini?",
                "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        if (konfirmasi != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            if (controller.deleteBarang(staff, selectedIdBarang)) {
                JOptionPane.showMessageDialog(this, "Produk/obat berhasil dihapus.",
                        "Berhasil", JOptionPane.INFORMATION_MESSAGE);
                bersihkanForm();
                muatData();
            }
        } catch (SQLIntegrityConstraintViolationException e) {
            JOptionPane.showMessageDialog(this,
                    "Produk/obat sudah dipakai dalam resep dan tidak dapat dihapus.",
                    "Tidak Dapat Dihapus", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException e) {
            tampilkanError("Database error: " + e.getMessage());
        } catch (SecurityException e) {
            tampilkanError(e.getMessage());
        }
    }

    private void isiFormDariTabel() {
        int baris = tblBarang.getSelectedRow();
        if (baris < 0) {
            return;
        }
        Barang barang = daftarBarang.get(tblBarang.convertRowIndexToModel(baris));
        selectedIdBarang = barang.getIdBarang();
        tfNamaBarang.setText(barang.getNamaBarang());
        cbKategori.setSelectedItem(barang.getKategoriBarang());
        tfStok.setText(rapikanAngka(barang.getStok()));
        tfHargaSatuan.setText(String.valueOf(barang.getHargaSatuan()));
    }

    private void bersihkanForm() {
        selectedIdBarang = 0;
        tfNamaBarang.setText("");
        cbKategori.setSelectedIndex(0);
        tfStok.setText("");
        tfHargaSatuan.setText("");
        tblBarang.clearSelection();
    }

    private String rapikanAngka(double nilai) {
        return BigDecimal.valueOf(nilai).stripTrailingZeros().toPlainString();
    }

    private void tampilkanError(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
