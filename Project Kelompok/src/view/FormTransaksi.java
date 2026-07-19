package view;

import config.Koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.*;

public class FormTransaksi extends JFrame {

    JLabel lblBarang = new JLabel("Barang");
    JLabel lblPelanggan = new JLabel("Pelanggan");
    JLabel lblJumlah = new JLabel("Jumlah");

    JComboBox<String> cbBarang = new JComboBox<>();
    JComboBox<String> cbPelanggan = new JComboBox<>();

    JTextField txtJumlah = new JTextField();

    JButton btnSimpan = new JButton("Simpan");

    public FormTransaksi() {

        setTitle("Transaksi Penjualan");
        setSize(450, 300);
        setLayout(null);
        setLocationRelativeTo(null);

        lblBarang.setBounds(30, 30, 100, 25);
        cbBarang.setBounds(150, 30, 200, 25);

        lblPelanggan.setBounds(30, 70, 100, 25);
        cbPelanggan.setBounds(150, 70, 200, 25);

        lblJumlah.setBounds(30, 110, 100, 25);
        txtJumlah.setBounds(150, 110, 200, 25);

        btnSimpan.setBounds(150, 170, 100, 30);

        add(lblBarang);
        add(cbBarang);

        add(lblPelanggan);
        add(cbPelanggan);

        add(lblJumlah);
        add(txtJumlah);

        add(btnSimpan);

        loadBarang();
        loadPelanggan();

        btnSimpan.addActionListener(e -> simpanTransaksi());

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    private void loadBarang() {

        try {

            Connection conn = Koneksi.getConnection();

            PreparedStatement ps =
                conn.prepareStatement(
                    "SELECT nama_barang FROM barang"
                );

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                cbBarang.addItem(
                    rs.getString("nama_barang")
                );
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                e.getMessage());
        }
    }

    private void loadPelanggan() {

        try {

            Connection conn = Koneksi.getConnection();

            PreparedStatement ps =
                conn.prepareStatement(
                    "SELECT nama_pelanggan FROM pelanggan"
                );

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                cbPelanggan.addItem(
                    rs.getString("nama_pelanggan")
                );
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                e.getMessage());
        }
    }

    private void simpanTransaksi() {

        try {

            Connection conn = Koneksi.getConnection();

            String barang =
                cbBarang.getSelectedItem().toString();

            int jumlah =
                Integer.parseInt(txtJumlah.getText());

            int harga = 0;
            int idBarang = 0;

            PreparedStatement psBarang =
                conn.prepareStatement(
                    "SELECT * FROM barang WHERE nama_barang=?"
                );

            psBarang.setString(1, barang);

            ResultSet rsBarang =
                psBarang.executeQuery();

            if (rsBarang.next()) {

                idBarang =
                    rsBarang.getInt("id_barang");

                harga =
                    rsBarang.getInt("harga");
            }

            String pelanggan =
                cbPelanggan.getSelectedItem().toString();

            int idPelanggan = 0;

            PreparedStatement psPelanggan =
                conn.prepareStatement(
                    "SELECT * FROM pelanggan WHERE nama_pelanggan=?"
                );

            psPelanggan.setString(1, pelanggan);

            ResultSet rsPelanggan =
                psPelanggan.executeQuery();

            if (rsPelanggan.next()) {

                idPelanggan =
                    rsPelanggan.getInt("id_pelanggan");
            }

            int total = harga * jumlah;

            PreparedStatement ps =
                conn.prepareStatement(
                    "INSERT INTO penjualan(id_barang,id_pelanggan,jumlah,total_harga,tanggal) VALUES(?,?,?,?,CURDATE())"
                );

            ps.setInt(1, idBarang);
            ps.setInt(2, idPelanggan);
            ps.setInt(3, jumlah);
            ps.setInt(4, total);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                this,
                "Transaksi berhasil\nTotal = Rp " + total
            );

            txtJumlah.setText("");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                e.getMessage()
            );

        }
    }
}