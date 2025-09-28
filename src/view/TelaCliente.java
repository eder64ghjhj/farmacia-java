package view;
import dao.ClienteDao; 

import model.Cliente; 

 

import javax.swing.*; 

import javax.swing.table.DefaultTableModel; 

import java.awt.*; 

import java.awt.event.*; 

import java.util.List; 

 

public class TelaCliente extends JFrame { 

 

    private JTextField txtNome, txtCPF, txtTelefone, txtEmail; 

    private JTable tabelaClientes; 

    private DefaultTableModel modelo; 

    private int clienteSelecionadoId = -1; 

 

    public TelaCliente() { 

        setTitle("Gerenciar Clientes"); 

        setSize(700, 500); 

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); 

        setLocationRelativeTo(null); 

        setLayout(new BorderLayout()); 

 

        // Painel de Formulário 

        JPanel painelFormulario = new JPanel(new GridLayout(5, 2, 5, 5)); 

        painelFormulario.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); 

 

        painelFormulario.add(new JLabel("Nome:")); 

        txtNome = new JTextField(); 

        painelFormulario.add(txtNome); 

 

        painelFormulario.add(new JLabel("CPF:")); 

        txtCPF = new JTextField(); 

        painelFormulario.add(txtCPF); 

 

        painelFormulario.add(new JLabel("Telefone:")); 

        txtTelefone = new JTextField(); 

        painelFormulario.add(txtTelefone); 

 

        painelFormulario.add(new JLabel("Email:")); 

        txtEmail = new JTextField(); 

        painelFormulario.add(txtEmail); 

 

        // Painel de Botões 

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER)); 

        JButton btnCadastrar = new JButton("Cadastrar"); 

        JButton btnAtualizar = new JButton("Atualizar"); 

        JButton btnExcluir = new JButton("Excluir"); 

        JButton btnLimpar = new JButton("Limpar"); 

 

        painelBotoes.add(btnCadastrar); 

        painelBotoes.add(btnAtualizar); 

        painelBotoes.add(btnExcluir); 

        painelBotoes.add(btnLimpar); 

 

        // Tabela de Clientes 

        modelo = new DefaultTableModel(new String[]{"ID", "Nome", "CPF", "Telefone", "Email"}, 0); 

        tabelaClientes = new JTable(modelo); 

        JScrollPane scrollPane = new JScrollPane(tabelaClientes); 

 

        add(painelFormulario, BorderLayout.NORTH); 

        add(painelBotoes, BorderLayout.CENTER); 

        add(scrollPane, BorderLayout.SOUTH); 

 

        carregarClientes(); 

 

        // Ações dos botões 

        btnCadastrar.addActionListener(e -> cadastrarCliente()); 

        btnAtualizar.addActionListener(e -> atualizarCliente()); 

        btnExcluir.addActionListener(e -> excluirCliente()); 

        btnLimpar.addActionListener(e -> limparCampos()); 

 

        tabelaClientes.addMouseListener(new MouseAdapter() { 

            public void mouseClicked(MouseEvent e) { 

                int linha = tabelaClientes.getSelectedRow(); 

                clienteSelecionadoId = Integer.parseInt(modelo.getValueAt(linha, 0).toString()); 

                txtNome.setText(modelo.getValueAt(linha, 1).toString()); 

                txtCPF.setText(modelo.getValueAt(linha, 2).toString()); 

                txtTelefone.setText(modelo.getValueAt(linha, 3).toString()); 

                txtEmail.setText(modelo.getValueAt(linha, 4).toString()); 

            } 

        }); 
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setMinimumSize(new Dimension(800, 600));
        addWindowStateListener(new WindowStateListener() {
            @Override
            public void windowStateChanged(WindowEvent e) {
                if (e.getOldState() == Frame.MAXIMIZED_BOTH && e.getNewState() == Frame.NORMAL) {
                    setLocationRelativeTo(null);
                }
            }
        });
 

        setVisible(true); 

    } 

 

    private void carregarClientes() { 

        try { 

            modelo.setRowCount(0); // Limpa a tabela 

            ClienteDao dao = new ClienteDao(); 

            List<Cliente> lista = dao.listarTodos(); 

            for (Cliente c : lista) { 

                modelo.addRow(new Object[]{ 

                        c.getId(), c.getNome(), c.getCpf(), c.getTelefone(), c.getEmail() 

                }); 

            } 

        } catch (Exception ex) { 

            JOptionPane.showMessageDialog(this, "Erro ao carregar clientes: " + ex.getMessage()); 

        } 

    } 

 

    private void cadastrarCliente() { 

        try { 

            Cliente c = new Cliente(); 

            c.setNome(txtNome.getText()); 

            c.setCpf(txtCPF.getText()); 

            c.setTelefone(txtTelefone.getText()); 

            c.setEmail(txtEmail.getText()); 

 

            ClienteDao dao = new ClienteDao(); 

            dao.adicionar(c); 

 

            JOptionPane.showMessageDialog(this, "Cliente cadastrado com sucesso!"); 

            limparCampos(); 

            carregarClientes(); 

        } catch (Exception ex) { 

            JOptionPane.showMessageDialog(this, "Erro ao cadastrar cliente: " + ex.getMessage()); 

        } 

    } 

 

    private void atualizarCliente() { 

        if (clienteSelecionadoId == -1) { 

            JOptionPane.showMessageDialog(this, "Selecione um cliente para atualizar."); 

            return; 

        } 

        try { 

            Cliente c = new Cliente(); 

            c.setId(clienteSelecionadoId); 

            c.setNome(txtNome.getText()); 

            c.setCpf(txtCPF.getText()); 

            c.setTelefone(txtTelefone.getText()); 

            c.setEmail(txtEmail.getText()); 

 

            ClienteDao dao = new ClienteDao(); 

            dao.atualizar(c); 

 

            JOptionPane.showMessageDialog(this, "Cliente atualizado com sucesso!"); 

            limparCampos(); 

            carregarClientes(); 

        } catch (Exception ex) { 

            JOptionPane.showMessageDialog(this, "Erro ao atualizar cliente: " + ex.getMessage()); 

        } 

    } 

 

    private void excluirCliente() { 

        if (clienteSelecionadoId == -1) { 

            JOptionPane.showMessageDialog(this, "Selecione um cliente para excluir."); 

            return; 

        } 

        int confirm = JOptionPane.showConfirmDialog(this, "Tem certeza que deseja excluir este cliente?", "Confirmar exclusão", JOptionPane.YES_NO_OPTION); 

        if (confirm == JOptionPane.YES_OPTION) { 

            try { 

                ClienteDao dao = new ClienteDao(); 

                dao.excluir(clienteSelecionadoId); 

                JOptionPane.showMessageDialog(this, "Cliente excluído com sucesso!"); 

                limparCampos(); 

                carregarClientes(); 

            } catch (Exception ex) { 

                JOptionPane.showMessageDialog(this, "Erro ao excluir cliente: " + ex.getMessage()); 

            } 

        } 

    } 

 

    private void limparCampos() { 

        txtNome.setText(""); 

        txtCPF.setText(""); 

        txtTelefone.setText(""); 

        txtEmail.setText(""); 

        clienteSelecionadoId = -1; 

        tabelaClientes.clearSelection(); 

    } 

} 