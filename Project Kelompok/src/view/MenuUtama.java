package view;

import javax.swing.*;

public class MenuUtama extends JFrame {

    JButton btnUser = new JButton("Data User");
    JButton btnBarang = new JButton("Data Barang");
    JButton btnPelanggan = new JButton("Data Pelanggan");
    JButton btnTransaksi = new JButton("Transaksi Penjualan");
    JButton btnLaporan = new JButton("Laporan Penjualan");
    JButton btnLogout = new JButton("Logout");

    public MenuUtama() {

        setTitle("Menu Utama");
        setSize(450, 400);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        btnUser.setBounds(120, 20, 200, 35);
        btnBarang.setBounds(120, 70, 200, 35);
        btnPelanggan.setBounds(120, 120, 200, 35);
        btnTransaksi.setBounds(120, 170, 200, 35);
        btnLaporan.setBounds(120, 220, 200, 35);
        btnLogout.setBounds(120, 270, 200, 35);

        add(btnUser);
        add(btnBarang);
        add(btnPelanggan);
        add(btnTransaksi);
        add(btnLaporan);
        add(btnLogout);

        btnBarang.addActionListener(e ->
                new FormBarang().setVisible(true));

        btnPelanggan.addActionListener(e ->
                new FormPelanggan().setVisible(true));

        btnTransaksi.addActionListener(e ->
                new FormTransaksi().setVisible(true));

        btnLaporan.addActionListener(e ->
                new FormLaporan().setVisible(true));

        btnLogout.addActionListener(e -> {
            dispose();
            new LoginForm().setVisible(true);
        });
    }
}