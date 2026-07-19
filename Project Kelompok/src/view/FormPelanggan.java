package view;

import config.Koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FormPelanggan extends JFrame {

    JLabel lblNama = new JLabel("Nama Pelanggan");
    JLabel lblAlamat = new JLabel("Alamat");
    JLabel lblTelepon = new JLabel("Telepon");

    JTextField txtNama = new JTextField();
    JTextField txtAlamat = new JTextField();
    JTextField txtTelepon = new JTextField();

    JButton btnTambah = new JButton("Tambah");
    JButton btnUpdate = new JButton("Update");
    JButton btnHapus = new JButton("Hapus");

    JTable tabelPelanggan;
    DefaultTableModel model;

    int idPelanggan = -1;

    public FormPelanggan() {

        setTitle("Data Pelanggan");
        setSize(750, 500);
        setLayout(null);
        setLocationRelativeTo(null);

        lblNama.setBounds(30, 30, 120, 25);
        txtNama.setBounds(160, 30, 200, 25);

        lblAlamat.setBounds(30, 70, 120, 25);
        txtAlamat.setBounds(160, 70, 200, 25);

        lblTelepon.setBounds(30, 110, 120, 25);
        txtTelepon.setBounds(160, 110, 200, 25);

        btnTambah.setBounds(30, 160, 100, 30);
        btnUpdate.setBounds(140, 160, 100, 30);
        btnHapus.setBounds(250, 160, 100, 30);

        add(lblNama);
        add(txtNama);

        add(lblAlamat);
        add(txtAlamat);

        add(lblTelepon);
        add(txtTelepon);

        add(btnTambah);
        add(btnUpdate);
        add(btnHapus);

        model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Nama");
        model.addColumn("Alamat");
        model.addColumn("Telepon");

        tabelPelanggan = new JTable(model);

        JScrollPane sp = new JScrollPane(tabelPelanggan);
        sp.setBounds(30, 220, 670, 200);

        add(sp);

        btnTambah.addActionListener(e -> tambahData());
        btnUpdate.addActionListener(e -> updateData());
        btnHapus.addActionListener(e -> hapusData());

        tabelPelanggan.getSelectionModel().addListSelectionListener(e -> {
            isiForm();
        });

        tampilData();

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    private void tambahData() {
        try {

            Connection conn = Koneksi.getConnection();

            String sql =
                    "INSERT INTO pelanggan(nama_pelanggan,alamat,telepon) VALUES(?,?,?)";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, txtNama.getText());
            ps.setString(2, txtAlamat.getText());
            ps.setString(3, txtTelepon.getText());

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "Data berhasil ditambahkan");

            bersih();
            tampilData();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    e.getMessage());
        }
    }

    private void updateData() {

        if (idPelanggan == -1) {
            JOptionPane.showMessageDialog(this,
                    "Pilih data terlebih dahulu");
            return;
        }

        try {

            Connection conn = Koneksi.getConnection();

            String sql =
                    "UPDATE pelanggan SET nama_pelanggan=?, alamat=?, telepon=? WHERE id_pelanggan=?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, txtNama.getText());
            ps.setString(2, txtAlamat.getText());
            ps.setString(3, txtTelepon.getText());
            ps.setInt(4, idPelanggan);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "Data berhasil diupdate");

            bersih();
            tampilData();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    e.getMessage());
        }
    }

    private void hapusData() {

        if (idPelanggan == -1) {
            JOptionPane.showMessageDialog(this,
                    "Pilih data terlebih dahulu");
            return;
        }

        try {

            Connection conn = Koneksi.getConnection();

            String sql =
                    "DELETE FROM pelanggan WHERE id_pelanggan=?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, idPelanggan);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "Data berhasil dihapus");

            bersih();
            tampilData();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    e.getMessage());
        }
    }

    private void tampilData() {

        model.setRowCount(0);

        try {

            Connection conn = Koneksi.getConnection();

            String sql = "SELECT * FROM pelanggan";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                model.addRow(new Object[]{
                    rs.getInt("id_pelanggan"),
                    rs.getString("nama_pelanggan"),
                    rs.getString("alamat"),
                    rs.getString("telepon")
                });

            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    e.getMessage());
        }
    }

    private void isiForm() {

        int row = tabelPelanggan.getSelectedRow();

        if (row != -1) {

            idPelanggan =
                    Integer.parseInt(model.getValueAt(row, 0).toString());

            txtNama.setText(
                    model.getValueAt(row, 1).toString());

            txtAlamat.setText(
                    model.getValueAt(row, 2).toString());

            txtTelepon.setText(
                    model.getValueAt(row, 3).toString());
        }
    }

    private void bersih() {

        txtNama.setText("");
        txtAlamat.setText("");
        txtTelepon.setText("");

        idPelanggan = -1;
    }
}