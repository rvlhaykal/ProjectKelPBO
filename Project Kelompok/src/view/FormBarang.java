package view;

import config.Koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FormBarang extends JFrame {

    JLabel lblNama = new JLabel("Nama Barang");
    JLabel lblHarga = new JLabel("Harga");
    JLabel lblStok = new JLabel("Stok");

    JTextField txtNama = new JTextField();
    JTextField txtHarga = new JTextField();
    JTextField txtStok = new JTextField();

    JButton btnTambah = new JButton("Tambah");

    JTable tabelBarang;
    DefaultTableModel model;

    public FormBarang() {

        setTitle("Data Barang");
        setSize(700, 500);
        setLayout(null);
        setLocationRelativeTo(null);

        lblNama.setBounds(30, 30, 100, 25);
        txtNama.setBounds(140, 30, 180, 25);

        lblHarga.setBounds(30, 70, 100, 25);
        txtHarga.setBounds(140, 70, 180, 25);

        lblStok.setBounds(30, 110, 100, 25);
        txtStok.setBounds(140, 110, 180, 25);

        btnTambah.setBounds(140, 160, 100, 30);

        add(lblNama);
        add(txtNama);

        add(lblHarga);
        add(txtHarga);

        add(lblStok);
        add(txtStok);

        add(btnTambah);

        model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Nama Barang");
        model.addColumn("Harga");
        model.addColumn("Stok");

        tabelBarang = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(tabelBarang);
        scrollPane.setBounds(30, 220, 620, 200);

        add(scrollPane);

        btnTambah.addActionListener(e -> simpanData());

        tampilData();

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    private void simpanData() {

        try {

            Connection conn = Koneksi.getConnection();

            String sql =
                "INSERT INTO barang(nama_barang,harga,stok) VALUES(?,?,?)";

            PreparedStatement ps =
                conn.prepareStatement(sql);

            ps.setString(1, txtNama.getText());
            ps.setInt(2, Integer.parseInt(txtHarga.getText()));
            ps.setInt(3, Integer.parseInt(txtStok.getText()));

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                this,
                "Data berhasil disimpan!"
            );

            txtNama.setText("");
            txtHarga.setText("");
            txtStok.setText("");

            tampilData();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Error : " + e.getMessage()
            );

        }

    }

    private void tampilData() {

        model.setRowCount(0);

        try {

            Connection conn = Koneksi.getConnection();

            String sql = "SELECT * FROM barang";

            PreparedStatement ps =
                conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                model.addRow(new Object[]{
                    rs.getInt("id_barang"),
                    rs.getString("nama_barang"),
                    rs.getInt("harga"),
                    rs.getInt("stok")
                });

            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                e.getMessage()
            );

        }

    }
}