package view;

import config.Koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FormLaporan extends JFrame {

    JTable tabel;
    DefaultTableModel model;

    public FormLaporan() {

        setTitle("Laporan Penjualan");
        setSize(800, 500);
        setLayout(null);
        setLocationRelativeTo(null);

        model = new DefaultTableModel();

        model.addColumn("ID");
        model.addColumn("Barang");
        model.addColumn("Pelanggan");
        model.addColumn("Jumlah");
        model.addColumn("Total");
        model.addColumn("Tanggal");

        tabel = new JTable(model);

        JScrollPane sp = new JScrollPane(tabel);
        sp.setBounds(20, 20, 740, 400);

        add(sp);

        tampilData();

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    private void tampilData() {

        model.setRowCount(0);

        try {

            Connection conn = Koneksi.getConnection();

            String sql = "SELECT * FROM laporan_penjualan";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                model.addRow(new Object[]{
                    rs.getInt("id_penjualan"),
                    rs.getString("nama_barang"),
                    rs.getString("nama_pelanggan"),
                    rs.getInt("jumlah"),
                    rs.getInt("total_harga"),
                    rs.getDate("tanggal")
                });

            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage());

        }

    }
}