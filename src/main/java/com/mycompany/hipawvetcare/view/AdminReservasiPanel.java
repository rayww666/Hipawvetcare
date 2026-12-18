package com.mycompany.hipawvetcare.view;

import com.mycompany.hipawvetcare.controller.AdministrasiController;
import com.mycompany.hipawvetcare.model.ReservasiAdminView;
import com.mycompany.hipawvetcare.model.StatusReservasi;
import com.mycompany.hipawvetcare.model.User;
import com.toedter.calendar.JDateChooser;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;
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
public class AdminReservasiPanel extends JPanel {

    private static final String[] KOLOM = {
        "ID", "Pelanggan", "Hewan", "Jenis", "Layanan", "Tanggal", "Jam", "Status"
    };
    private static final DateTimeFormatter FORMAT_JAM = DateTimeFormatter.ofPattern("HH:mm");

    private final AdministrasiController controller;
    private final User staff;
    private List<ReservasiAdminView> daftarReservasi = List.of();
    private final DefaultTableModel tableModel;

    private final JDateChooser dcFilterTanggal;
    private final JComboBox<String> cbFilterStatus;
    private final JTextField tfKeyword;
    private final JTable tblReservasi;
    private final JComboBox<StatusReservasi> cbStatusBaru;
    private final JDateChooser dcTanggalBaru;
    private final JComboBox<String> cbJamBaru;

    public AdminReservasiPanel(AdministrasiController controller, User staff) {
        this.controller = controller;
        this.staff = staff;

        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        setLayout(new BorderLayout(10, 10));

        JPanel header = new JPanel(new BorderLayout(10, 8));
        JLabel lblJudul = new JLabel("Jadwal & Pengelolaan Reservasi");
        lblJudul.setFont(new Font("Segoe UI", Font.BOLD, 18));
        header.add(lblJudul, BorderLayout.NORTH);

        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        filterPanel.add(new JLabel("Tanggal:"));
        dcFilterTanggal = new JDateChooser();
        dcFilterTanggal.setPreferredSize(new Dimension(130, 25));
        filterPanel.add(dcFilterTanggal);

        filterPanel.add(new JLabel("Status:"));
        cbFilterStatus = new JComboBox<>(new String[]{
            "Semua", "MENUNGGU", "DIKONFIRMASI", "SELESAI", "DIBATALKAN"
        });
        filterPanel.add(cbFilterStatus);

        filterPanel.add(new JLabel("Cari:"));
        tfKeyword = new JTextField(12);
        filterPanel.add(tfKeyword);

        JButton btnFilter = new JButton("Filter");
        JButton btnReset = new JButton("Reset");
        filterPanel.add(btnFilter);
        filterPanel.add(btnReset);
        header.add(filterPanel, BorderLayout.CENTER);
        add(header, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(KOLOM, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblReservasi = new JTable(tableModel);
        tblReservasi.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblReservasi.getTableHeader().setReorderingAllowed(false);
        add(new JScrollPane(tblReservasi), BorderLayout.CENTER);

        JPanel aksiPanel = new JPanel(new GridLayout(2, 1, 0, 6));
        aksiPanel.setBorder(BorderFactory.createTitledBorder("Aksi Reservasi"));

        JPanel barisStatus = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        JButton btnCheckIn = new JButton("Check-In Pasien");
        barisStatus.add(btnCheckIn);
        barisStatus.add(new JLabel("Status Baru:"));
        cbStatusBaru = new JComboBox<>(StatusReservasi.values());
        barisStatus.add(cbStatusBaru);
        JButton btnUbahStatus = new JButton("Ubah Status");
        barisStatus.add(btnUbahStatus);

        JPanel barisReschedule = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        barisReschedule.add(new JLabel("Tanggal Baru:"));
        dcTanggalBaru = new JDateChooser();
        dcTanggalBaru.setPreferredSize(new Dimension(130, 25));
        barisReschedule.add(dcTanggalBaru);
        barisReschedule.add(new JLabel("Jam Baru:"));
        cbJamBaru = new JComboBox<>();
        muatPilihanJam();
        barisReschedule.add(cbJamBaru);
        JButton btnReschedule = new JButton("Ubah Jadwal");
        barisReschedule.add(btnReschedule);

        aksiPanel.add(barisStatus);
        aksiPanel.add(barisReschedule);
        add(aksiPanel, BorderLayout.SOUTH);

        btnFilter.addActionListener(e -> muatData());
        btnReset.addActionListener(e -> resetFilter());
        btnCheckIn.addActionListener(e -> checkInPasien());
        btnUbahStatus.addActionListener(e -> ubahStatus());
        btnReschedule.addActionListener(e -> reschedule());

        tblReservasi.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                isiFormDariTabel();
            }
        });
    }

    public void muatData() {
        try {
            LocalDate tanggal = konversiTanggal(dcFilterTanggal.getDate());
            String pilihanStatus = (String) cbFilterStatus.getSelectedItem();
            StatusReservasi status = "Semua".equals(pilihanStatus)
                    ? null
                    : StatusReservasi.valueOf(pilihanStatus);
            String keyword = tfKeyword.getText();

            daftarReservasi = controller.getReservasi(staff, tanggal, status, keyword);
            tableModel.setRowCount(0);
            for (ReservasiAdminView item : daftarReservasi) {
                tableModel.addRow(new Object[]{
                    item.getIdReservasi(),
                    item.getNamaPelanggan(),
                    item.getNamaHewan(),
                    item.getJenisHewan(),
                    item.getNamaLayanan(),
                    item.getTanggalReservasi(),
                    FORMAT_JAM.format(item.getJamReservasi()),
                    item.getStatusReservasi()
                });
            }
        } catch (SQLException e) {
            tampilkanError("Database error: " + e.getMessage());
        } catch (SecurityException e) {
            tampilkanError(e.getMessage());
        }
    }

    private void resetFilter() {
        dcFilterTanggal.setDate(null);
        cbFilterStatus.setSelectedIndex(0);
        tfKeyword.setText("");
        muatData();
    }

    private void checkInPasien() {
        ReservasiAdminView terpilih = getReservasiTerpilih();
        if (terpilih == null) {
            return;
        }
        try {
            if (controller.checkInPasien(staff, terpilih)) {
                JOptionPane.showMessageDialog(this, "Pasien berhasil check-in.",
                        "Berhasil", JOptionPane.INFORMATION_MESSAGE);
                muatData();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Check-in hanya dapat dilakukan untuk reservasi berstatus MENUNGGU.",
                        "Tidak Dapat Check-In", JOptionPane.WARNING_MESSAGE);
            }
        } catch (SQLException e) {
            tampilkanError("Database error: " + e.getMessage());
        } catch (SecurityException e) {
            tampilkanError(e.getMessage());
        }
    }

    private void ubahStatus() {
        ReservasiAdminView terpilih = getReservasiTerpilih();
        if (terpilih == null) {
            return;
        }
        StatusReservasi statusBaru = (StatusReservasi) cbStatusBaru.getSelectedItem();
        try {
            if (controller.updateStatusReservasi(staff, terpilih.getIdReservasi(), statusBaru)) {
                JOptionPane.showMessageDialog(this, "Status reservasi berhasil diperbarui.",
                        "Berhasil", JOptionPane.INFORMATION_MESSAGE);
                muatData();
            } else {
                JOptionPane.showMessageDialog(this, "Status reservasi gagal diperbarui.",
                        "Gagal", JOptionPane.WARNING_MESSAGE);
            }
        } catch (SQLException e) {
            tampilkanError("Database error: " + e.getMessage());
        } catch (SecurityException e) {
            tampilkanError(e.getMessage());
        }
    }

    private void reschedule() {
        ReservasiAdminView terpilih = getReservasiTerpilih();
        if (terpilih == null) {
            return;
        }
        LocalDate tanggalBaru = konversiTanggal(dcTanggalBaru.getDate());
        String jamStr = (String) cbJamBaru.getSelectedItem();
        if (tanggalBaru == null || jamStr == null) {
            JOptionPane.showMessageDialog(this, "Pilih tanggal dan jam baru terlebih dahulu.",
                    "Data Belum Lengkap", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            LocalTime jamBaru = LocalTime.parse(jamStr);
            if (controller.rescheduleReservasi(staff, terpilih.getIdReservasi(), tanggalBaru, jamBaru)) {
                JOptionPane.showMessageDialog(this, "Jadwal reservasi berhasil diubah.",
                        "Berhasil", JOptionPane.INFORMATION_MESSAGE);
                muatData();
            } else {
                JOptionPane.showMessageDialog(this, "Jadwal reservasi gagal diubah.",
                        "Gagal", JOptionPane.WARNING_MESSAGE);
            }
        } catch (SQLException e) {
            tampilkanError("Database error: " + e.getMessage());
        } catch (SecurityException e) {
            tampilkanError(e.getMessage());
        }
    }

    private void isiFormDariTabel() {
        int baris = tblReservasi.getSelectedRow();
        if (baris < 0) {
            return;
        }
        ReservasiAdminView item = daftarReservasi.get(tblReservasi.convertRowIndexToModel(baris));
        cbStatusBaru.setSelectedItem(item.getStatusReservasi());
        Date tanggal = Date.from(item.getTanggalReservasi().atStartOfDay(ZoneId.systemDefault()).toInstant());
        dcTanggalBaru.setDate(tanggal);
        cbJamBaru.setSelectedItem(FORMAT_JAM.format(item.getJamReservasi()));
    }

    private ReservasiAdminView getReservasiTerpilih() {
        int baris = tblReservasi.getSelectedRow();
        if (baris < 0) {
            JOptionPane.showMessageDialog(this, "Pilih reservasi dari tabel terlebih dahulu.",
                    "Belum Memilih", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        return daftarReservasi.get(tblReservasi.convertRowIndexToModel(baris));
    }

    private void muatPilihanJam() {
        for (int hour = 0; hour < 24; hour++) {
            cbJamBaru.addItem(String.format("%02d:00", hour));
            cbJamBaru.addItem(String.format("%02d:30", hour));
        }
    }

    private LocalDate konversiTanggal(Date date) {
        if (date == null) {
            return null;
        }
        return date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
    }

    private void tampilkanError(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
