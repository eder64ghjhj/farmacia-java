package view;

import javax.swing.*; 

import java.awt.*; 

import java.awt.event.*; 

import dao.Conexao; 

import java.sql.*; 

 

public class TelaDeCadastro extends JFrame { 

    private JTextField txtUsuario; 

    private JPasswordField txtSenha; 

    private JTextField txtEmail; 

 

    public TelaDeCadastro() { 

        setTitle("Cadastro de Usuário"); 

        setSize(400, 300); 

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); 

        setResizable(false); 

        setLocationRelativeTo(null); 

 

        JPanel painel = new JPanel(null); 

 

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

 

        JLabel lblEmail = new JLabel("Email:"); 

        lblEmail.setBounds(50, 120, 80, 25); 

        painel.add(lblEmail); 

 

        txtEmail = new JTextField(); 

        txtEmail.setBounds(150, 120, 180, 25); 

        painel.add(txtEmail); 

 

        JButton btnCadastrar = new JButton("Cadastrar"); 

        btnCadastrar.setBounds(150, 170, 120, 30); 

        painel.add(btnCadastrar); 

 

        btnCadastrar.addActionListener(e -> cadastrarUsuario()); 

 

        getContentPane().add(painel); 

        setVisible(true); 
    }

    

 

    private void cadastrarUsuario() { 

        String usuario = txtUsuario.getText(); 

        String senha = new String(txtSenha.getPassword()); 

        String email = txtEmail.getText(); 

 

        if (usuario.isEmpty() || senha.isEmpty()) { 

            JOptionPane.showMessageDialog(this, "Usuário e senha são obrigatórios!"); 

            return; 

        } 

 

        try { 

            Connection con = Conexao.conectar(); 

            String sql = "INSERT INTO usuarios (usuario, senha, email) VALUES (?, ?, ?)"; 

            PreparedStatement pst = con.prepareStatement(sql); 

            pst.setString(1, usuario); 

            pst.setString(2, senha); 

            pst.setString(3, email); 

 

            pst.executeUpdate(); 

            JOptionPane.showMessageDialog(this, "Usuário cadastrado com sucesso!"); 

 

            con.close(); 

            dispose(); // Fecha a tela de cadastro 

        } catch (SQLIntegrityConstraintViolationException e) { 

            JOptionPane.showMessageDialog(this, "Usuário já existe!"); 

        } catch (Exception e) { 

            JOptionPane.showMessageDialog(this, "Erro: " + e.getMessage()); 
        }
    }
}