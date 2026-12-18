package com.mycompany.hipawvetcare.view;

import com.mycompany.hipawvetcare.controller.AdministrasiController;
import com.mycompany.hipawvetcare.model.Invoice;
import com.mycompany.hipawvetcare.model.StatusPembayaran;
import com.mycompany.hipawvetcare.model.User;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author LEGION
 */
public class AdminInvoicePanel extends JPanel {

    private static final String[] KOLOM = {
        "ID Reservasi", "Tanggal", "Pelanggan", "Hewan", "Layanan", "Total Tagihan", "Status"
    };

    private final AdministrasiController controller;
    private final User staff;
    private List<Invoice> daftarInvoice = List.of();

    private final DefaultTableModel tableModel;
    private final JTable tblInvoice;
    private final JComboBox<String> cbFilterStatus;
    private final JTextArea taDetailInvoice;

    public AdminInvoicePanel(AdministrasiController controller, User staff) {
        this.controller = controller;
        this.staff = staff;

        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        setLayout(new BorderLayout(10, 10));

        JPanel header = new JPanel(new BorderLayout(10, 8));
        JLabel lblJudul = new JLabel("Invoice & Validasi Pembayaran");
        lblJudul.setFont(new Font("Segoe UI", Font.BOLD, 18));
        header.add(lblJudul, BorderLayout.NORTH);

        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        filterPanel.add(new JLabel("Filter Status:"));
        cbFilterStatus = new JComboBox<>(new String[]{"Semua", "BELUM_LUNAS", "LUNAS"});
        filterPanel.add(cbFilterStatus);
        JButton btnRefresh = new JButton("Muat Ulang");
        filterPanel.add(btnRefresh);
        header.add(filterPanel, BorderLayout.CENTER);
        add(header, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(KOLOM, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblInvoice = new JTable(tableModel);
        tblInvoice.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblInvoice.getTableHeader().setReorderingAllowed(false);

        taDetailInvoice = new JTextArea(9, 30);
        taDetailInvoice.setEditable(false);
        taDetailInvoice.setLineWrap(true);
        taDetailInvoice.setWrapStyleWord(true);
        JScrollPane scrollDetail = new JScrollPane(taDetailInvoice);
        scrollDetail.setBorder(BorderFactory.createTitledBorder("Rincian Invoice"));

        JSplitPane splitPane = new JSplitPane(
                JSplitPane.VERTICAL_SPLIT,
                new JScrollPane(tblInvoice),
                scrollDetail
        );
        splitPane.setResizeWeight(0.55);
        add(splitPane, BorderLayout.CENTER);

        JPanel aksiPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 4));
        JButton btnValidasiLunas = new JButton("Validasi Lunas");
        JButton btnBelumLunas = new JButton("Tandai Belum Lunas");
        aksiPanel.add(btnValidasiLunas);
        aksiPanel.add(btnBelumLunas);
        add(aksiPanel, BorderLayout.SOUTH);

        cbFilterStatus.addActionListener(e -> muatData());
        btnRefresh.addActionListener(e -> muatData());
        btnValidasiLunas.addActionListener(e -> ubahStatus(StatusPembayaran.LUNAS));
        btnBelumLunas.addActionListener(e -> ubahStatus(StatusPembayaran.BELUM_LUNAS));

        tblInvoice.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                tampilkanDetail();
            }
        });
    }

    public void muatData() {
        try {
            String pilihan = (String) cbFilterStatus.getSelectedItem();
            StatusPembayaran filter = "Semua".equals(pilihan)
                    ? null
                    : StatusPembayaran.valueOf(pilihan);
            daftarInvoice = controller.getAllInvoice(staff, filter);
            tableModel.setRowCount(0);
            for (Invoice inv : daftarInvoice) {
                tableModel.addRow(new Object[]{
                    inv.getIdReservasi(),
                    inv.getTanggalInvoice(),
                    inv.getNamaPelanggan(),
                    inv.getNamaHewan(),
                    inv.getNamaLayanan(),
                    "Rp " + inv.getTotalTagihan(),
                    inv.getStatusPembayaran()
                });
            }
            if (daftarInvoice.isEmpty()) {
                taDetailInvoice.setText("Belum ada data invoice.");
            } else {
                tblInvoice.setRowSelectionInterval(0, 0);
            }
        } catch (SQLException e) {
            tampilkanError("Database error: " + e.getMessage());
        } catch (SecurityException e) {
            tampilkanError(e.getMessage());
        }
    }

    private void tampilkanDetail() {
        int baris = tblInvoice.getSelectedRow();
        if (baris < 0) {
            return;
        }
        Invoice inv = daftarInvoice.get(tblInvoice.convertRowIndexToModel(baris));
        List<String> lines = new ArrayList<>();
        lines.add("ID Invoice        : " + (inv.getIdInvoice() > 0 ? inv.getIdInvoice() : "Belum divalidasi"));
        lines.add("ID Reservasi      : " + inv.getIdReservasi());
        lines.add("Tanggal           : " + inv.getTanggalInvoice());
        lines.add("Pelanggan         : " + inv.getNamaPelanggan());
        lines.add("Hewan             : " + inv.getNamaHewan());
        lines.add("Layanan           : " + inv.getNamaLayanan() + " (Rp " + inv.getSubtotalLayanan() + ")");
        lines.add("Diagnosis         : " + inv.getDiagnosis());
        lines.add("Status Pembayaran : " + inv.getStatusPembayaran());
        lines.add("");
        lines.add("Rincian Obat:");
        try {
            List<String> rincianObat = controller.getRincianObat(staff, inv.getIdReservasi());
            if (rincianObat.isEmpty()) {
                lines.add("- Tidak ada obat");
            } else {
                for (String item : rincianObat) {
                    lines.add("- " + item);
                }
            }
        } catch (SQLException e) {
            lines.add("- Gagal memuat rincian obat: " + e.getMessage());
        }
        lines.add("");
        lines.add("Subtotal Layanan  : Rp " + inv.getSubtotalLayanan());
        lines.add("Subtotal Obat     : Rp " + inv.getSubtotalObat());
        lines.add("Total Tagihan     : Rp " + inv.getTotalTagihan());
        taDetailInvoice.setText(String.join("\n", lines));
        taDetailInvoice.setCaretPosition(0);
    }

    private void ubahStatus(StatusPembayaran statusBaru) {
        int baris = tblInvoice.getSelectedRow();
        if (baris < 0) {
            JOptionPane.showMessageDialog(this, "Pilih invoice dari tabel terlebih dahulu.",
                    "Belum Memilih", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Invoice inv = daftarInvoice.get(tblInvoice.convertRowIndexToModel(baris));
        try {
            if (controller.ubahStatusPembayaran(staff, inv, statusBaru)) {
                JOptionPane.showMessageDialog(this,
                        "Status pembayaran berhasil diubah menjadi " + statusBaru + ".",
                        "Berhasil", JOptionPane.INFORMATION_MESSAGE);
                muatData();
            } else {
                JOptionPane.showMessageDialog(this, "Status pembayaran gagal diperbarui.",
                        "Gagal", JOptionPane.WARNING_MESSAGE);
            }
        } catch (SQLException e) {
            tampilkanError("Database error: " + e.getMessage());
        } catch (SecurityException e) {
            tampilkanError(e.getMessage());
        }
    }

    private void tampilkanError(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
