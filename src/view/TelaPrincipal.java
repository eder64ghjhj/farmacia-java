package view;

import javax.swing.*; 

import java.awt.*; 

import java.awt.event.*; 

 

public class TelaPrincipal extends JFrame { 

 

    public TelaPrincipal(String nomeUsuario) { 

        setTitle("Sistema de Farmácia"); 

        setSize(600, 400); 

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 

        setResizable(false); 

        setLocationRelativeTo(null); 

 

        JPanel painel = new JPanel(); 

        painel.setLayout(new BorderLayout()); 

 

        JLabel lblBemVindo = new JLabel("Bem-vindo, " + nomeUsuario + "!", SwingConstants.CENTER); 

        lblBemVindo.setFont(new Font("Arial", Font.BOLD, 20)); 

        painel.add(lblBemVindo, BorderLayout.NORTH); 

 

        JPanel botoesPainel = new JPanel(); 

        botoesPainel.setLayout(new GridLayout(2, 3, 10, 10)); 

        botoesPainel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30)); 

 

        JButton btnClientes = new JButton("Clientes");
        btnClientes.addActionListener(e -> {
            new TelaCliente();
        });
        JButton btnMedicamentos = new JButton("Medicamentos"); 

        JButton btnFuncionarios = new JButton("Funcionários"); 

        JButton btnVendas = new JButton("Vendas"); 

        JButton btnSair = new JButton("Sair"); 

 

        botoesPainel.add(btnClientes); 

        botoesPainel.add(btnMedicamentos); 

        botoesPainel.add(btnFuncionarios); 

        botoesPainel.add(btnVendas); 

        botoesPainel.add(new JLabel()); // espaço vazio 

        botoesPainel.add(btnSair); 

 

        painel.add(botoesPainel, BorderLayout.CENTER); 

 

        getContentPane().add(painel); 

 

        // Ações dos botões 

        btnClientes.addActionListener(e -> JOptionPane.showMessageDialog(this, "Abrir tela de Clientes")); 

        btnMedicamentos.addActionListener(e -> JOptionPane.showMessageDialog(this, "Abrir tela de Medicamentos")); 
        btnMedicamentos.addActionListener(e -> new TelaMedicamentos());
        btnFuncionarios.addActionListener(e -> JOptionPane.showMessageDialog(this, "Abrir tela de Funcionários")); 

        btnVendas.addActionListener(e -> JOptionPane.showMessageDialog(this, "Abrir tela de Vendas")); 

        btnSair.addActionListener(e -> { 

            int opcao = JOptionPane.showConfirmDialog(this, "Deseja realmente sair?", "Sair", JOptionPane.YES_NO_OPTION); 

            if (opcao == JOptionPane.YES_OPTION) { 

                dispose(); 

                System.exit(0); 

            } 

        }); 

 

        setVisible(true); 

    } 

} 