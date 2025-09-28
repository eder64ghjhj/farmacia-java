package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import dao.Conexao;
import java.sql.*;

public class TelaLogin extends JFrame {
    private JTextField txtUsuario;
    private JPasswordField txtSenha;

    public TelaLogin() {
        setTitle("Login - Sistema de Farmácia");
        setSize(400, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null); 

        JPanel painel = new JPanel();
        painel.setLayout(null);

        JLabel lblUsuario = new JLabel("Usuário:");
        lblUsuario.setBounds(50, 40, 80, 25);
        painel.add(lblUsuario);

        txtUsuario = new JTextField();
        txtUsuario.setBounds(150, 40, 180, 25);
        painel.add(txtUsuario);

        JLabel lblSenha = new JLabel("Senha:");
        lblSenha.setBounds(50, 80, 80, 25);
        painel.add(lblSenha);

        txtSenha = new JPasswordField();
        txtSenha.setBounds(150, 80, 180, 25);
        painel.add(txtSenha);

        JButton btnLogin = new JButton("Login");
        btnLogin.setBounds(150, 120, 100, 30);
        painel.add(btnLogin);

        JLabel lblCadastro = new JLabel("<html><a href='#'>Cadastre-se</a></html>");
        lblCadastro.setBounds(150, 160, 100, 20);
        lblCadastro.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        painel.add(lblCadastro);
        lblCadastro.addMouseListener(new MouseAdapter() { 

            @Override 

            public void mouseClicked(MouseEvent e) { 

                new TelaDeCadastro(); 

            } 

        }); 

        JLabel lblReset = new JLabel("<html><a href='#'>Esqueci a senha</a></html>");
        lblReset.setBounds(250, 160, 120, 20);
        lblReset.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        painel.add(lblReset);

        btnLogin.addActionListener(e -> fazerLogin());

        getContentPane().add(painel);
        setVisible(true);
    }

    private void fazerLogin() {
        String usuario = txtUsuario.getText();
        String senha = new String(txtSenha.getPassword());

        try {
            Connection con = Conexao.conectar();
            String sql = "SELECT * FROM usuarios WHERE usuario=? AND senha=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, usuario);
            pst.setString(2, senha); 

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                new TelaPrincipal(usuario);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Usuário ou senha incorretos.");
            }

            con.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao logar: " + e.getMessage());
        }
    }
}