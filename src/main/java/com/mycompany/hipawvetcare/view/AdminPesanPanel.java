package com.mycompany.hipawvetcare.view;

import com.mycompany.hipawvetcare.controller.AdministrasiController;
import com.mycompany.hipawvetcare.model.Percakapan;
import com.mycompany.hipawvetcare.model.Pesan;
import com.mycompany.hipawvetcare.model.User;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.sql.SQLException;
import java.time.format.DateTimeFormatter;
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
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author LEGION
 */
public class AdminPesanPanel extends JPanel {

    private static final String[] KOLOM = {"ID", "Pelanggan", "Waktu", "Status"};
    private static final DateTimeFormatter FORMAT_WAKTU = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    private final AdministrasiController controller;
    private final User staff;
    private List<User> daftarPelanggan = List.of();
    private List<Percakapan> daftarPercakapan = List.of();

    private final JComboBox<String> cbPelanggan;
    private final DefaultTableModel tableModel;
    private final JTable tblPercakapan;
    private final JTextArea taPesan;
    private final JTextField tfBalasan;

    public AdminPesanPanel(AdministrasiController controller, User staff) {
        this.controller = controller;
        this.staff = staff;

        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        setLayout(new BorderLayout(10, 10));

        JPanel header = new JPanel(new BorderLayout(10, 8));
        JLabel lblJudul = new JLabel("Layanan & Pesan Pelanggan");
        lblJudul.setFont(new Font("Segoe UI", Font.BOLD, 18));
        header.add(lblJudul, BorderLayout.NORTH);

        JPanel topBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        topBar.add(new JLabel("Pelanggan:"));
        cbPelanggan = new JComboBox<>();
        topBar.add(cbPelanggan);
        JButton btnMulai = new JButton("Mulai Percakapan");
        JButton btnRefresh = new JButton("Muat Ulang");
        topBar.add(btnMulai);
        topBar.add(btnRefresh);
        header.add(topBar, BorderLayout.CENTER);
        add(header, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(KOLOM, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblPercakapan = new JTable(tableModel);
        tblPercakapan.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblPercakapan.getTableHeader().setReorderingAllowed(false);

        JPanel leftPanel = new JPanel(new BorderLayout(5, 5));
        leftPanel.setBorder(BorderFactory.createTitledBorder("Daftar Percakapan"));
        leftPanel.add(new JScrollPane(tblPercakapan), BorderLayout.CENTER);
        JButton btnTutup = new JButton("Tutup Percakapan");
        JPanel leftAction = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        leftAction.add(btnTutup);
        leftPanel.add(leftAction, BorderLayout.SOUTH);

        JPanel rightPanel = new JPanel(new BorderLayout(5, 5));
        rightPanel.setBorder(BorderFactory.createTitledBorder("Isi Pesan"));
        taPesan = new JTextArea();
        taPesan.setEditable(false);
        taPesan.setLineWrap(true);
        taPesan.setWrapStyleWord(true);
        rightPanel.add(new JScrollPane(taPesan), BorderLayout.CENTER);

        JPanel replyPanel = new JPanel(new BorderLayout(5, 5));
        tfBalasan = new JTextField();
        JButton btnKirim = new JButton("Kirim Balasan");
        replyPanel.add(tfBalasan, BorderLayout.CENTER);
        replyPanel.add(btnKirim, BorderLayout.EAST);
        rightPanel.add(replyPanel, BorderLayout.SOUTH);

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, leftPanel, rightPanel);
        splitPane.setResizeWeight(0.45);
        add(splitPane, BorderLayout.CENTER);

        btnMulai.addActionListener(e -> mulaiPercakapan());
        btnRefresh.addActionListener(e -> muatData());
        btnTutup.addActionListener(e -> tutupPercakapan());
        btnKirim.addActionListener(e -> kirimBalasan());
        tfBalasan.addActionListener(e -> kirimBalasan());

        tblPercakapan.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                muatIsiPesan();
            }
        });
    }

    public void muatData() {
        try {
            daftarPelanggan = controller.getDaftarPelanggan(staff);
            cbPelanggan.removeAllItems();
            for (User u : daftarPelanggan) {
                cbPelanggan.addItem(u.getName() + " (" + u.getUsername() + ")");
            }

            daftarPercakapan = controller.getAllPercakapan(staff);
            tableModel.setRowCount(0);
            for (Percakapan p : daftarPercakapan) {
                tableModel.addRow(new Object[]{
                    p.getIdPercakapan(),
                    p.getNamaPelanggan(),
                    FORMAT_WAKTU.format(p.getWaktuDibuat()),
                    p.getStatusPercakapan()
                });
            }
            if (daftarPercakapan.isEmpty()) {
                taPesan.setText("Belum ada percakapan.");
            } else {
                tblPercakapan.setRowSelectionInterval(0, 0);
            }
        } catch (SQLException e) {
            tampilkanError("Database error: " + e.getMessage());
        } catch (SecurityException e) {
            tampilkanError(e.getMessage());
        }
    }

    private void mulaiPercakapan() {
        int idx = cbPelanggan.getSelectedIndex();
        if (idx < 0 || idx >= daftarPelanggan.size()) {
            JOptionPane.showMessageDialog(this, "Tidak ada data pelanggan.",
                    "Informasi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        User pelanggan = daftarPelanggan.get(idx);
        try {
            if (controller.createPercakapan(staff, pelanggan.getIdUser())) {
                muatData();
            }
        } catch (SQLException e) {
            tampilkanError("Database error: " + e.getMessage());
        } catch (SecurityException e) {
            tampilkanError(e.getMessage());
        }
    }

    private void muatIsiPesan() {
        int baris = tblPercakapan.getSelectedRow();
        if (baris < 0) {
            return;
        }
        Percakapan p = daftarPercakapan.get(tblPercakapan.convertRowIndexToModel(baris));
        try {
            List<Pesan> daftarPesan = controller.getPesanByPercakapan(staff, p.getIdPercakapan());
            if (daftarPesan.isEmpty()) {
                taPesan.setText("Belum ada pesan pada percakapan ini.");
                return;
            }
            List<String> lines = new ArrayList<>();
            for (Pesan pesan : daftarPesan) {
                lines.add("[" + FORMAT_WAKTU.format(pesan.getWaktuKirim()) + "] "
                        + pesan.getNamaPengirim() + " (" + pesan.getTipePengirim() + "):");
                lines.add(pesan.getIsiPesan());
                lines.add("");
            }
            taPesan.setText(String.join("\n", lines));
            taPesan.setCaretPosition(taPesan.getDocument().getLength());
        } catch (SQLException e) {
            tampilkanError("Database error: " + e.getMessage());
        } catch (SecurityException e) {
            tampilkanError(e.getMessage());
        }
    }

    private void kirimBalasan() {
        int baris = tblPercakapan.getSelectedRow();
        if (baris < 0) {
            JOptionPane.showMessageDialog(this, "Pilih percakapan terlebih dahulu.",
                    "Belum Memilih", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Percakapan p = daftarPercakapan.get(tblPercakapan.convertRowIndexToModel(baris));
        String isi = tfBalasan.getText().trim();
        if (isi.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Isi pesan tidak boleh kosong.",
                    "Pesan Kosong", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            if (controller.kirimBalasan(staff, p, isi)) {
                tfBalasan.setText("");
                muatIsiPesan();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Gagal mengirim pesan. Pastikan percakapan masih berstatus TERBUKA.",
                        "Gagal", JOptionPane.WARNING_MESSAGE);
            }
        } catch (SQLException e) {
            tampilkanError("Database error: " + e.getMessage());
        } catch (SecurityException e) {
            tampilkanError(e.getMessage());
        }
    }

    private void tutupPercakapan() {
        int baris = tblPercakapan.getSelectedRow();
        if (baris < 0) {
            JOptionPane.showMessageDialog(this, "Pilih percakapan terlebih dahulu.",
                    "Belum Memilih", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Percakapan p = daftarPercakapan.get(tblPercakapan.convertRowIndexToModel(baris));
        try {
            if (controller.tutupPercakapan(staff, p.getIdPercakapan())) {
                JOptionPane.showMessageDialog(this, "Percakapan ditutup.",
                        "Berhasil", JOptionPane.INFORMATION_MESSAGE);
                muatData();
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
