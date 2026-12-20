/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.hipawvetcare.view;

import com.mycompany.hipawvetcare.controller.HewanController;
import com.mycompany.hipawvetcare.controller.LayananController;
import com.mycompany.hipawvetcare.controller.ReservasiController;
import com.mycompany.hipawvetcare.service.IInvoiceService;
import com.mycompany.hipawvetcare.model.Invoice;
import com.mycompany.hipawvetcare.model.Layanan;
import com.mycompany.hipawvetcare.model.User;
import com.mycompany.hipawvetcare.model.Hewan;
import com.mycompany.hipawvetcare.model.ReservasiView;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;
import java.sql.SQLException;
import java.awt.CardLayout;
import java.util.List;
import java.util.Date;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;

/**
 *
 * @author Ray Wishnu
 */
public class CustomerFrame extends javax.swing.JFrame {

    private final HewanController hewanController;
    private final LayananController layananController;
    private final ReservasiController reservasiController;
    private final IInvoiceService invoiceService;
    private final CardLayout cardLayout;
    private final User currentUser;
    private List<ReservasiView> reservasiList;
    private List<Invoice> invoiceList;
    private final LoginFrame logout;

    /**
     * Creates new form CustomerFrame
     *
     * @param hewanController
     * @param layananController
     * @param reservasiController
     * @param invoiceService
     * @param user
     * @param logout
     */
    public CustomerFrame(
            HewanController hewanController,
            LayananController layananController,
            ReservasiController reservasiController,
            IInvoiceService invoiceService,
            User user,
            LoginFrame logout) {

        this.hewanController = hewanController;
        this.layananController = layananController;
        this.reservasiController = reservasiController;
        this.invoiceService = invoiceService;
        this.currentUser = user;
        this.logout = logout;

        initComponents();
        
        tblListHewan.setDefaultEditor(Object.class, null);

        cbDate.setMinSelectableDate(new Date());

        cbDate.addPropertyChangeListener("date", evt -> {
            if (cbDate.getDate() != null) {
                LocalDate selectedDate = cbDate.getDate()
                        .toInstant()
                        .atZone(ZoneId.systemDefault())
                        .toLocalDate();

                loadTimeOptions(selectedDate);
            } else {
                cbTime.removeAllItems();
            }
        });

        cardLayout = (CardLayout) ContentPanel.getLayout();
        cardLayout.show(ContentPanel, "home");

        loadHewanTable();
        loadHewanComboBox();
        loadLayananComboBox();
        loadReservasiTable();

        setLocationRelativeTo(null);
    }

    private void loadTimeOptions(LocalDate selectedDate) {
        cbTime.removeAllItems();

        try {
            List<LocalTime> bookedTimes
                    = reservasiController.getBookedTimesByDate(selectedDate, 0);

            for (int hour = 0; hour < 24; hour++) {
                LocalTime time00 = LocalTime.of(hour, 0);
                LocalTime time30 = LocalTime.of(hour, 30);

                if (!bookedTimes.contains(time00)) {
                    cbTime.addItem(String.format("%02d:00", hour));
                }

                if (!bookedTimes.contains(time30)) {
                    cbTime.addItem(String.format("%02d:30", hour));
                }
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void loadHewanTable() {
        try {
            List<Hewan> hewanList
                    = hewanController.getHewanByUserId(currentUser.getIdUser());

            DefaultTableModel model
                    = (DefaultTableModel) tblListHewan.getModel();

            model.setRowCount(0);

            for (Hewan hewan : hewanList) {
                model.addRow(new Object[]{
                    hewan.getIdHewan(),
                    hewan.getNama(),
                    hewan.getJenis(),
                    hewan.getRas(),
                    hewan.getUmur()
                });
            }

            // Hide the ID column from the user
            tblListHewan.getColumnModel().getColumn(0).setMinWidth(0);
            tblListHewan.getColumnModel().getColumn(0).setMaxWidth(0);
            tblListHewan.getColumnModel().getColumn(0).setWidth(0);

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void loadReservasiTable() {
        try {
            reservasiList = reservasiController.getReservasiViewByUserId(currentUser.getIdUser());

            DefaultTableModel model
                    = (DefaultTableModel) tblReservasi.getModel();

            model.setRowCount(0);

            for (ReservasiView reservasi : reservasiList) {
                model.addRow(new Object[]{
                    reservasi.getNamaHewan(),
                    reservasi.getTanggalReservasi(),
                    reservasi.getJamReservasi(),
                    reservasi.getNamaLayanan()
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void loadInvoiceTable() {
        try {
            invoiceList = invoiceService.getInvoiceByCustomerId(
                    currentUser.getIdUser(),
                    null
            );

            DefaultTableModel model
                    = (DefaultTableModel) tblInvoice.getModel();

            model.setRowCount(0);

            for (Invoice invoice : invoiceList) {
                model.addRow(new Object[]{
                    invoice.getTanggalInvoice(),
                    invoice.getSubtotalLayanan(),
                    invoice.getSubtotalObat(),
                    invoice.getTotalTagihan(),
                    invoice.getStatusPembayaran()
                });
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void loadHewanComboBox() {
        cbHewan.removeAllItems();

        try {
            List<Hewan> hewanList = hewanController.getHewanByUserId(currentUser.getIdUser());

            for (Hewan hewan : hewanList) {
                cbHewan.addItem(hewan);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void loadLayananComboBox() {
        cbLayanan.removeAllItems();

        try {
            List<Layanan> layananList
                    = layananController.getAllLayanan();

            for (Layanan layanan : layananList) {
                cbLayanan.addItem(layanan);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        SidePanel = new javax.swing.JPanel();
        btnHome = new javax.swing.JButton();
        btnHewan = new javax.swing.JButton();
        btnReservasi = new javax.swing.JButton();
        btnRiwayatInvoice = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();
        ContentPanel = new javax.swing.JPanel();
        RiwayatInvoicePanel = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblInvoice = new javax.swing.JTable();
        HomePanel = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblReservasi = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        tfSearchReservasi = new javax.swing.JTextField();
        jLabel16 = new javax.swing.JLabel();
        btnEditReservation = new javax.swing.JButton();
        HewanPanel = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblListHewan = new javax.swing.JTable();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        tfNamaHewan = new javax.swing.JTextField();
        tfJenis = new javax.swing.JTextField();
        tfRas = new javax.swing.JTextField();
        tfUmur = new javax.swing.JTextField();
        btnAddHewan = new javax.swing.JButton();
        btnClearHewan = new javax.swing.JButton();
        jLabel10 = new javax.swing.JLabel();
        tfSearchHewan = new javax.swing.JTextField();
        btnDeleteHewan = new javax.swing.JButton();
        ReservasiPanel = new javax.swing.JPanel();
        cbHewan = new javax.swing.JComboBox<>();
        cbLayanan = new javax.swing.JComboBox<>();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        cbTime = new javax.swing.JComboBox<>();
        btnCreateReservasi = new javax.swing.JButton();
        btnClearReservasi = new javax.swing.JButton();
        cbDate = new com.toedter.calendar.JDateChooser();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new java.awt.GridBagLayout());

        btnHome.setText("Home");
        btnHome.addActionListener(this::btnHomeActionPerformed);

        btnHewan.setText("Hewan");
        btnHewan.addActionListener(this::btnHewanActionPerformed);

        btnReservasi.setText("Reservasi");
        btnReservasi.addActionListener(this::btnReservasiActionPerformed);

        btnRiwayatInvoice.setText("Riwayat Invoice");
        btnRiwayatInvoice.addActionListener(this::btnRiwayatInvoiceActionPerformed);

        btnLogout.setText("Logout");
        btnLogout.addActionListener(this::btnLogoutActionPerformed);

        javax.swing.GroupLayout SidePanelLayout = new javax.swing.GroupLayout(SidePanel);
        SidePanel.setLayout(SidePanelLayout);
        SidePanelLayout.setHorizontalGroup(
            SidePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(SidePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(SidePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnHome, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnHewan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnReservasi, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnRiwayatInvoice, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(SidePanelLayout.createSequentialGroup()
                        .addComponent(btnLogout)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        SidePanelLayout.setVerticalGroup(
            SidePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(SidePanelLayout.createSequentialGroup()
                .addGap(42, 42, 42)
                .addComponent(btnHome)
                .addGap(18, 18, 18)
                .addComponent(btnHewan)
                .addGap(18, 18, 18)
                .addComponent(btnReservasi)
                .addGap(18, 18, 18)
                .addComponent(btnRiwayatInvoice)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 161, Short.MAX_VALUE)
                .addComponent(btnLogout)
                .addContainerGap())
        );

        getContentPane().add(SidePanel, new java.awt.GridBagConstraints());

        ContentPanel.setLayout(new java.awt.CardLayout());

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("Riwayat Invoice");

        tblInvoice.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Tanggal", "Biaya Layanan", "Biaya Obat", "Total", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane2.setViewportView(tblInvoice);

        javax.swing.GroupLayout RiwayatInvoicePanelLayout = new javax.swing.GroupLayout(RiwayatInvoicePanel);
        RiwayatInvoicePanel.setLayout(RiwayatInvoicePanelLayout);
        RiwayatInvoicePanelLayout.setHorizontalGroup(
            RiwayatInvoicePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(RiwayatInvoicePanelLayout.createSequentialGroup()
                .addGap(140, 140, 140)
                .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(140, 140, 140))
            .addGroup(RiwayatInvoicePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        RiwayatInvoicePanelLayout.setVerticalGroup(
            RiwayatInvoicePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(RiwayatInvoicePanelLayout.createSequentialGroup()
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(176, Short.MAX_VALUE))
        );

        ContentPanel.add(RiwayatInvoicePanel, "RiwayatInvoice");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Welcome Customer");

        tblReservasi.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Nama", "Tanggal", "Waktu", "Layanan"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblReservasi);

        jLabel2.setText("Search :");

        jLabel16.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel16.setText("Active Reservation :");

        btnEditReservation.setText("Edit");
        btnEditReservation.addActionListener(this::btnEditReservationActionPerformed);

        javax.swing.GroupLayout HomePanelLayout = new javax.swing.GroupLayout(HomePanel);
        HomePanel.setLayout(HomePanelLayout);
        HomePanelLayout.setHorizontalGroup(
            HomePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(HomePanelLayout.createSequentialGroup()
                .addGroup(HomePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(HomePanelLayout.createSequentialGroup()
                        .addGroup(HomePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(HomePanelLayout.createSequentialGroup()
                                .addGap(148, 148, 148)
                                .addComponent(jLabel1))
                            .addGroup(HomePanelLayout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(btnEditReservation)))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(HomePanelLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(HomePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(HomePanelLayout.createSequentialGroup()
                                .addComponent(jLabel16)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(tfSearchReservasi, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap())
        );
        HomePanelLayout.setVerticalGroup(
            HomePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, HomePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 94, Short.MAX_VALUE)
                .addGroup(HomePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel16)
                    .addComponent(tfSearchReservasi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnEditReservation)
                .addContainerGap())
        );

        ContentPanel.add(HomePanel, "home");
        HomePanel.getAccessibleContext().setAccessibleName("");

        tblListHewan.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "ID", "Nama", "Jenis", "Ras", "Umur"
            }
        ));
        tblListHewan.getTableHeader().setReorderingAllowed(false);
        jScrollPane3.setViewportView(tblListHewan);

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("Hewan");

        jLabel6.setText("Nama :");

        jLabel7.setText("Jenis :");

        jLabel8.setText("Ras :");

        jLabel9.setText("Umur :");

        tfNamaHewan.addActionListener(this::tfNamaHewanActionPerformed);

        btnAddHewan.setText("Add");
        btnAddHewan.addActionListener(this::btnAddHewanActionPerformed);

        btnClearHewan.setText("Clear");
        btnClearHewan.addActionListener(this::btnClearHewanActionPerformed);

        jLabel10.setText("Search :");

        tfSearchHewan.addActionListener(this::tfSearchHewanActionPerformed);

        btnDeleteHewan.setText("Delete");
        btnDeleteHewan.addActionListener(this::btnDeleteHewanActionPerformed);

        javax.swing.GroupLayout HewanPanelLayout = new javax.swing.GroupLayout(HewanPanel);
        HewanPanel.setLayout(HewanPanelLayout);
        HewanPanelLayout.setHorizontalGroup(
            HewanPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(HewanPanelLayout.createSequentialGroup()
                .addGap(193, 193, 193)
                .addComponent(jLabel5)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(HewanPanelLayout.createSequentialGroup()
                .addGroup(HewanPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, HewanPanelLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane3))
                    .addGroup(HewanPanelLayout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addGroup(HewanPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(HewanPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel6)
                                .addGroup(HewanPanelLayout.createSequentialGroup()
                                    .addGap(6, 6, 6)
                                    .addComponent(jLabel7))
                                .addComponent(jLabel9, javax.swing.GroupLayout.Alignment.TRAILING))
                            .addComponent(jLabel8))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(HewanPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(tfUmur, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 111, Short.MAX_VALUE)
                            .addComponent(tfRas, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(tfJenis, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(tfNamaHewan, javax.swing.GroupLayout.Alignment.LEADING)))
                    .addGroup(HewanPanelLayout.createSequentialGroup()
                        .addGap(53, 53, 53)
                        .addComponent(btnAddHewan)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnDeleteHewan)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnClearHewan)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tfSearchHewan, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        HewanPanelLayout.setVerticalGroup(
            HewanPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, HewanPanelLayout.createSequentialGroup()
                .addComponent(jLabel5)
                .addGap(21, 21, 21)
                .addGroup(HewanPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(tfNamaHewan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(13, 13, 13)
                .addGroup(HewanPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(tfJenis, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7))
                .addGap(13, 13, 13)
                .addGroup(HewanPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(tfRas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8))
                .addGap(13, 13, 13)
                .addGroup(HewanPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(tfUmur, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel9))
                .addGap(18, 18, 18)
                .addGroup(HewanPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(HewanPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnAddHewan)
                        .addComponent(btnDeleteHewan)
                        .addComponent(btnClearHewan))
                    .addGroup(HewanPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel10)
                        .addComponent(tfSearchHewan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 145, Short.MAX_VALUE)
                .addContainerGap())
        );

        ContentPanel.add(HewanPanel, "hewan");

        cbHewan.addActionListener(this::cbHewanActionPerformed);

        cbLayanan.setModel(new javax.swing.DefaultComboBoxModel<>());
        cbLayanan.addActionListener(this::cbLayananActionPerformed);

        jLabel11.setText("Date:");

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel12.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel12.setText("Reservasi");

        jLabel13.setText("Hewan :");

        jLabel14.setText("Layanan :");

        jLabel15.setText("Time :");

        cbTime.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {}));
        cbTime.addActionListener(this::cbTimeActionPerformed);

        btnCreateReservasi.setText("Create");
        btnCreateReservasi.addActionListener(this::btnCreateReservasiActionPerformed);

        btnClearReservasi.setText("Clear");
        btnClearReservasi.addActionListener(this::btnClearReservasiActionPerformed);

        javax.swing.GroupLayout ReservasiPanelLayout = new javax.swing.GroupLayout(ReservasiPanel);
        ReservasiPanel.setLayout(ReservasiPanelLayout);
        ReservasiPanelLayout.setHorizontalGroup(
            ReservasiPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ReservasiPanelLayout.createSequentialGroup()
                .addGroup(ReservasiPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(ReservasiPanelLayout.createSequentialGroup()
                        .addGap(180, 180, 180)
                        .addComponent(jLabel12))
                    .addGroup(ReservasiPanelLayout.createSequentialGroup()
                        .addGap(164, 164, 164)
                        .addComponent(btnCreateReservasi)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnClearReservasi))
                    .addGroup(ReservasiPanelLayout.createSequentialGroup()
                        .addGap(62, 62, 62)
                        .addGroup(ReservasiPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(cbLayanan, 0, 339, Short.MAX_VALUE)
                            .addComponent(jLabel11)
                            .addComponent(cbHewan, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel13)
                            .addComponent(jLabel14)
                            .addComponent(jLabel15)
                            .addComponent(cbTime, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cbDate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap(63, Short.MAX_VALUE))
        );
        ReservasiPanelLayout.setVerticalGroup(
            ReservasiPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ReservasiPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel12)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel13)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cbHewan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel14)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cbLayanan, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel11)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cbDate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel15)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cbTime, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33)
                .addGroup(ReservasiPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCreateReservasi)
                    .addComponent(btnClearReservasi))
                .addGap(48, 48, 48))
        );

        ContentPanel.add(ReservasiPanel, "reservasi");

        getContentPane().add(ContentPanel, new java.awt.GridBagConstraints());

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnReservasiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReservasiActionPerformed
        // TODO add your handling code here:
        cardLayout.show(ContentPanel, "reservasi");
    }//GEN-LAST:event_btnReservasiActionPerformed

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        // TODO add your handling code here:

        logout.setVisible(true);

        this.dispose();
    }//GEN-LAST:event_btnLogoutActionPerformed

    private void tfNamaHewanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tfNamaHewanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tfNamaHewanActionPerformed

    private void tfSearchHewanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tfSearchHewanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tfSearchHewanActionPerformed

    private void cbHewanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbHewanActionPerformed
        // TODO add your handling code here:
        Hewan selectedHewan = (Hewan) cbHewan.getSelectedItem();

        if (selectedHewan != null) {
            int idHewan = selectedHewan.getIdHewan();

            System.out.println("Selected Hewan ID: " + idHewan);
        }
    }//GEN-LAST:event_cbHewanActionPerformed

    private void btnCreateReservasiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCreateReservasiActionPerformed
        // TODO add your handling code here:
        Hewan selectedHewan = (Hewan) cbHewan.getSelectedItem();
        Layanan selectedLayanan = (Layanan) cbLayanan.getSelectedItem();
        Date selectedDate = cbDate.getDate();
        String selectedTime = (String) cbTime.getSelectedItem();

        if (selectedHewan == null || selectedLayanan == null
                || selectedDate == null || selectedTime == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill in all fields!",
                    "Missing Information",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        try {
            //Convert Date to LocalDate
            LocalDate tanggalReservasi = selectedDate.toInstant()
                    .atZone(ZoneId.systemDefault())
                    .toLocalDate();

            //Convert String to LocalTime
            LocalTime jamReservasi = LocalTime.parse(selectedTime);

            boolean success = reservasiController.createReservasi(
                    currentUser.getIdUser(),
                    selectedHewan.getIdHewan(),
                    selectedLayanan.getIdLayanan(),
                    tanggalReservasi,
                    jamReservasi
            );

            if (success) {
                JOptionPane.showMessageDialog(
                        this,
                        "Reservation successfully created!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );

                cbHewan.setSelectedIndex(-1);
                cbLayanan.setSelectedIndex(-1);
                cbTime.setSelectedIndex(-1);
                cbDate.setDate(null);

                loadReservasiTable();
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "This time slot is already booked. Please select another time.",
                        "Reservation Failed",
                        JOptionPane.WARNING_MESSAGE
                );

                loadTimeOptions(tanggalReservasi);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Database error: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }

    }//GEN-LAST:event_btnCreateReservasiActionPerformed

    private void btnRiwayatInvoiceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRiwayatInvoiceActionPerformed
        // TODO add your handling code here:
        cardLayout.show(ContentPanel, "RiwayatInvoice");
        loadInvoiceTable();
    }//GEN-LAST:event_btnRiwayatInvoiceActionPerformed

    private void btnHewanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHewanActionPerformed
        // TODO add your handling code here:
        cardLayout.show(ContentPanel, "hewan");
        loadHewanTable();
    }//GEN-LAST:event_btnHewanActionPerformed

    private void btnHomeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHomeActionPerformed
        // TODO add your handling code here:
        cardLayout.show(ContentPanel, "home");
        loadReservasiTable();
    }//GEN-LAST:event_btnHomeActionPerformed

    private void btnAddHewanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddHewanActionPerformed
        // TODO add your handling code here:
        String namaHewan = tfNamaHewan.getText().trim();
        String jenis = tfJenis.getText().trim();
        String ras = tfRas.getText().trim();
        String umurText = tfUmur.getText().trim();

        if (namaHewan.isEmpty() || jenis.isEmpty()
                || ras.isEmpty() || umurText.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill in all fields!",
                    "Missing Information",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        try {
            int umur = Integer.parseInt(umurText);

            if (umur < 1) {
                JOptionPane.showMessageDialog(
                        this,
                        "Umur must be at least 1 year!",
                        "Failed",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            boolean succes = hewanController.addHewan(
                    namaHewan,
                    jenis,
                    ras,
                    umur,
                    currentUser.getIdUser()
            );

            if (succes) {
                JOptionPane.showMessageDialog(
                        this,
                        "Berhasil Menambah Hewan!",
                        "Succesfully added Pet",
                        JOptionPane.INFORMATION_MESSAGE
                );

                tfNamaHewan.setText("");
                tfJenis.setText("");
                tfRas.setText("");
                tfUmur.setText("");

                loadHewanTable();
                loadHewanComboBox();
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Hewan already exist!",
                        "Failed adding pet",
                        JOptionPane.WARNING_MESSAGE
                );
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Age must be a number!",
                    "Invalid Age",
                    JOptionPane.WARNING_MESSAGE
            );
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Database error: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }

    }//GEN-LAST:event_btnAddHewanActionPerformed

    private void btnClearHewanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearHewanActionPerformed
        // TODO add your handling code here:
        tfNamaHewan.setText("");
        tfJenis.setText("");
        tfRas.setText("");
        tfUmur.setText("");
    }//GEN-LAST:event_btnClearHewanActionPerformed

    private void cbLayananActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbLayananActionPerformed
        // TODO add your handling code here:
        Layanan selectedLayanan = (Layanan) cbLayanan.getSelectedItem();

        if (selectedLayanan != null) {
            int idLayanan = selectedLayanan.getIdLayanan();

            System.out.println("Selected Layanan ID: " + idLayanan);
        }
    }//GEN-LAST:event_cbLayananActionPerformed

    private void btnClearReservasiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearReservasiActionPerformed
        // TODO add your handling code here:
        cbHewan.setSelectedIndex(-1);
        cbLayanan.setSelectedIndex(-1);
        cbTime.setSelectedIndex(-1);
        cbDate.setDate(null);
    }//GEN-LAST:event_btnClearReservasiActionPerformed

    private void btnEditReservationActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditReservationActionPerformed
        // TODO add your handling code here:
        int selectedRow = tblReservasi.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Select a reservation first.");
            return;
        }

        ReservasiView selectedReservasi = reservasiList.get(
                tblReservasi.convertRowIndexToModel(selectedRow)
        );

        RescheduleDialog rescheduleDialog = new RescheduleDialog(
                this,
                true,
                selectedReservasi,
                reservasiController
        );

        rescheduleDialog.setVisible(true);

        loadReservasiTable();
    }//GEN-LAST:event_btnEditReservationActionPerformed

    private void cbTimeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbTimeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbTimeActionPerformed

    private void btnDeleteHewanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteHewanActionPerformed
        // TODO add your handling code here:
        int selectedRow = tblListHewan.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Select an animal first.",
                    "No Selection",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int modelRow = tblListHewan.convertRowIndexToModel(selectedRow);

        int idHewan = (int) tblListHewan.getModel().getValueAt(modelRow, 0);
        String namaHewan = (String) tblListHewan.getModel().getValueAt(modelRow, 1);

        int confirmation = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete " + namaHewan + "?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirmation != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            boolean success = hewanController.deleteHewan(
                    idHewan,
                    currentUser.getIdUser()
            );

            if (success) {
                JOptionPane.showMessageDialog(
                        this,
                        "Animal successfully deleted!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );

                loadHewanTable();
                loadHewanComboBox();

            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Animal not found or you don't have permission to delete it.",
                        "Delete Failed",
                        JOptionPane.WARNING_MESSAGE
                );
            }

        } catch (IllegalStateException e) {
            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Cannot Delete Animal",
                    JOptionPane.WARNING_MESSAGE
            );
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Database error: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }


    }//GEN-LAST:event_btnDeleteHewanActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel ContentPanel;
    private javax.swing.JPanel HewanPanel;
    private javax.swing.JPanel HomePanel;
    private javax.swing.JPanel ReservasiPanel;
    private javax.swing.JPanel RiwayatInvoicePanel;
    private javax.swing.JPanel SidePanel;
    private javax.swing.JButton btnAddHewan;
    private javax.swing.JButton btnClearHewan;
    private javax.swing.JButton btnClearReservasi;
    private javax.swing.JButton btnCreateReservasi;
    private javax.swing.JButton btnDeleteHewan;
    private javax.swing.JButton btnEditReservation;
    private javax.swing.JButton btnHewan;
    private javax.swing.JButton btnHome;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnReservasi;
    private javax.swing.JButton btnRiwayatInvoice;
    private com.toedter.calendar.JDateChooser cbDate;
    private javax.swing.JComboBox<Hewan> cbHewan;
    private javax.swing.JComboBox<Layanan> cbLayanan;
    private javax.swing.JComboBox<String> cbTime;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable tblInvoice;
    private javax.swing.JTable tblListHewan;
    private javax.swing.JTable tblReservasi;
    private javax.swing.JTextField tfJenis;
    private javax.swing.JTextField tfNamaHewan;
    private javax.swing.JTextField tfRas;
    private javax.swing.JTextField tfSearchHewan;
    private javax.swing.JTextField tfSearchReservasi;
    private javax.swing.JTextField tfUmur;
    // End of variables declaration//GEN-END:variables
}
