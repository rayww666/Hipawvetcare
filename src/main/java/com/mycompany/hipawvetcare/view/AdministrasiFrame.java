package com.mycompany.hipawvetcare.view;

import com.mycompany.hipawvetcare.controller.AdministrasiController;
import com.mycompany.hipawvetcare.controller.AuthController;
import com.mycompany.hipawvetcare.model.User;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 *
 * @author LEGION
 */
public class AdministrasiFrame extends JFrame {

    private static final String CARD_RESERVASI = "reservasi";
    private static final String CARD_OBAT = "obat";
    private static final String CARD_INVOICE = "invoice";
    private static final String CARD_PESAN = "pesan";

    private final AuthController authController;
    private final LoginFrame loginFrame;
    private final CardLayout cardLayout;
    private final JPanel contentPanel;

    private final AdminReservasiPanel reservasiPanel;
    private final AdminObatPanel obatPanel;
    private final AdminInvoicePanel invoicePanel;
    private final AdminPesanPanel pesanPanel;

    public AdministrasiFrame(
            AuthController authController,
            AdministrasiController controller,
            User staff,
            LoginFrame loginFrame) {
        this.authController = authController;
        this.loginFrame = loginFrame;

        setTitle("Hi Paw VetCare - Staf Administrasi");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 620);
        setLayout(new BorderLayout());

        JPanel sidePanel = new JPanel(new GridBagLayout());
        sidePanel.setPreferredSize(new Dimension(190, 0));
        sidePanel.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        gbc.insets = new Insets(0, 0, 8, 0);

        JLabel lblNama = new JLabel(staff.getName());
        lblNama.setFont(new Font("Segoe UI", Font.BOLD, 14));
        gbc.gridy = 0;
        sidePanel.add(lblNama, gbc);

        JLabel lblRole = new JLabel("Staf Administrasi");
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 20, 0);
        sidePanel.add(lblRole, gbc);

        gbc.insets = new Insets(0, 0, 10, 0);
        JButton btnReservasi = new JButton("Jadwal Reservasi");
        gbc.gridy = 2;
        sidePanel.add(btnReservasi, gbc);

        JButton btnObat = new JButton("Produk & Obat");
        gbc.gridy = 3;
        sidePanel.add(btnObat, gbc);

        JButton btnInvoice = new JButton("Invoice & Pembayaran");
        gbc.gridy = 4;
        sidePanel.add(btnInvoice, gbc);

        JButton btnPesan = new JButton("Pesan Pelanggan");
        gbc.gridy = 5;
        sidePanel.add(btnPesan, gbc);

        JPanel spacer = new JPanel();
        gbc.gridy = 6;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        sidePanel.add(spacer, gbc);

        JButton btnLogout = new JButton("Logout");
        gbc.gridy = 7;
        gbc.weighty = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(0, 0, 0, 0);
        sidePanel.add(btnLogout, gbc);

        add(sidePanel, BorderLayout.WEST);

        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);

        reservasiPanel = new AdminReservasiPanel(controller, staff);
        obatPanel = new AdminObatPanel(controller, staff);
        invoicePanel = new AdminInvoicePanel(controller, staff);
        pesanPanel = new AdminPesanPanel(controller, staff);

        contentPanel.add(reservasiPanel, CARD_RESERVASI);
        contentPanel.add(obatPanel, CARD_OBAT);
        contentPanel.add(invoicePanel, CARD_INVOICE);
        contentPanel.add(pesanPanel, CARD_PESAN);

        add(contentPanel, BorderLayout.CENTER);

        btnReservasi.addActionListener(e -> tampilkanReservasi());
        btnObat.addActionListener(e -> tampilkanObat());
        btnInvoice.addActionListener(e -> tampilkanInvoice());
        btnPesan.addActionListener(e -> tampilkanPesan());
        btnLogout.addActionListener(e -> logout());

        tampilkanReservasi();
        setLocationRelativeTo(null);
    }

    private void tampilkanReservasi() {
        cardLayout.show(contentPanel, CARD_RESERVASI);
        reservasiPanel.muatData();
    }

    private void tampilkanObat() {
        cardLayout.show(contentPanel, CARD_OBAT);
        obatPanel.muatData();
    }

    private void tampilkanInvoice() {
        cardLayout.show(contentPanel, CARD_INVOICE);
        invoicePanel.muatData();
    }

    private void tampilkanPesan() {
        cardLayout.show(contentPanel, CARD_PESAN);
        pesanPanel.muatData();
    }

    private void logout() {
        if (loginFrame != null) {
            loginFrame.setVisible(true);
        } else {
            new LoginFrame(authController).setVisible(true);
        }
        dispose();
    }
}
