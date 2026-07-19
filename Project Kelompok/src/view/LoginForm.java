package view;

import config.Koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.*;

public class LoginForm extends JFrame {

    JLabel lblUser = new JLabel("Username");
    JLabel lblPass = new JLabel("Password");

    JTextField txtUser = new JTextField();
    JPasswordField txtPass = new JPasswordField();

    JButton btnLogin = new JButton("Login");

    public LoginForm() {

        setTitle("Login");
        setSize(350, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);

        lblUser.setBounds(50, 40, 100, 25);
        txtUser.setBounds(150, 40, 120, 25);

        lblPass.setBounds(50, 80, 100, 25);
        txtPass.setBounds(150, 80, 120, 25);

        btnLogin.setBounds(120, 130, 100, 30);

        add(lblUser);
        add(txtUser);
        add(lblPass);
        add(txtPass);
        add(btnLogin);

        btnLogin.addActionListener(e -> login());
    }

    private void login() {

        try {

            Connection conn = Koneksi.getConnection();

            String sql = "SELECT * FROM user WHERE username=? AND password=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, txtUser.getText());
            ps.setString(2, String.valueOf(txtPass.getPassword()));

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Login Berhasil");

                dispose();

                new MenuUtama().setVisible(true);

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Username atau Password Salah");

            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error : " + e.getMessage());

        }
    }
}