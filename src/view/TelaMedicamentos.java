package view;


import dao.MedicamentosDao; 

import model.Medicamentos; 



import javax.swing.*; 

import javax.swing.table.DefaultTableModel; 

import java.awt.*; 

import java.awt.event.*; 

import java.util.List; 



public class TelaMedicamentos extends JFrame { 



   private JTextField txtNome, txtFabricante, txtQuantidade, txtPreco; 

   private JTable tabela; 

   private DefaultTableModel modelo; 

   private int medicamentoSelecionadoId = -1; 



   public TelaMedicamentos() { 

       setTitle("Gerenciar Medicamentos"); 

       setSize(700, 500); 

       setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); 

       setLocationRelativeTo(null); 

       setLayout(new BorderLayout()); 



       // Painel do formulário 

       JPanel painelFormulario = new JPanel(new GridLayout(5, 2, 5, 5)); 

       painelFormulario.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); 



       painelFormulario.add(new JLabel("Nome:")); 

       txtNome = new JTextField(); 

       painelFormulario.add(txtNome); 



       painelFormulario.add(new JLabel("Fabricante:")); 

       txtFabricante = new JTextField(); 

       painelFormulario.add(txtFabricante); 



       painelFormulario.add(new JLabel("Quantidade:")); 

       txtQuantidade = new JTextField(); 

       painelFormulario.add(txtQuantidade); 



       painelFormulario.add(new JLabel("Preço:")); 

       txtPreco = new JTextField(); 

       painelFormulario.add(txtPreco); 



       // Painel de botões 

       JPanel painelBotoes = new JPanel(new FlowLayout()); 

       JButton btnCadastrar = new JButton("Cadastrar"); 

       JButton btnAtualizar = new JButton("Atualizar"); 

       JButton btnExcluir = new JButton("Excluir"); 

       JButton btnLimpar = new JButton("Limpar"); 



       painelBotoes.add(btnCadastrar); 

       painelBotoes.add(btnAtualizar); 

       painelBotoes.add(btnExcluir); 

       painelBotoes.add(btnLimpar); 



       // Tabela 

       modelo = new DefaultTableModel(new String[]{"ID", "Nome", "Fabricante", "Quantidade", "Preço"}, 0); 

       tabela = new JTable(modelo); 

       JScrollPane scrollPane = new JScrollPane(tabela); 



       add(painelFormulario, BorderLayout.NORTH); 

       add(painelBotoes, BorderLayout.CENTER); 

       add(scrollPane, BorderLayout.SOUTH); 



       carregarMedicamentos(); 



       // Eventos 

       btnCadastrar.addActionListener(e -> cadastrarMedicamento()); 

       btnAtualizar.addActionListener(e -> atualizarMedicamento()); 

       btnExcluir.addActionListener(e -> excluirMedicamento()); 

       btnLimpar.addActionListener(e -> limparCampos()); 



       tabela.addMouseListener(new MouseAdapter() { 

           public void mouseClicked(MouseEvent e) { 

               int linha = tabela.getSelectedRow(); 

               medicamentoSelecionadoId = Integer.parseInt(modelo.getValueAt(linha, 0).toString()); 

               txtNome.setText(modelo.getValueAt(linha, 1).toString()); 

               txtFabricante.setText(modelo.getValueAt(linha, 2).toString()); 

               txtQuantidade.setText(modelo.getValueAt(linha, 3).toString()); 

               txtPreco.setText(modelo.getValueAt(linha, 4).toString()); 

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



   private void carregarMedicamentos() { 

       try { 

           modelo.setRowCount(0); 

           MedicamentosDao dao = new MedicamentosDao(); 

           List<Medicamentos> lista = dao.listarTodos(); 

           for (Medicamentos m : lista) { 

               modelo.addRow(new Object[]{ 

                       m.getId(), m.getNome(), m.getFabricante(), m.getQuantidade(), m.getPreco() 

               }); 

           } 

       } catch (Exception e) { 

           JOptionPane.showMessageDialog(this, "Erro ao carregar medicamentos: " + e.getMessage()); 

       } 

   } 



   private void cadastrarMedicamento() { 

       try { 

           Medicamentos m = new Medicamentos(); 

           m.setNome(txtNome.getText()); 

           m.setFabricante(txtFabricante.getText()); 

           m.setQuantidade(Integer.parseInt(txtQuantidade.getText())); 

           m.setPreco(Double.parseDouble(txtPreco.getText())); 



           new MedicamentosDao().adicionar(m); 

           JOptionPane.showMessageDialog(this, "Medicamento cadastrado com sucesso!"); 

           limparCampos(); 

           carregarMedicamentos(); 

       } catch (Exception e) { 

           JOptionPane.showMessageDialog(this, "Erro ao cadastrar: " + e.getMessage()); 

       } 

   } 



   private void atualizarMedicamento() { 

       if (medicamentoSelecionadoId == -1) { 

           JOptionPane.showMessageDialog(this, "Selecione um medicamento."); 

           return; 

       } 

       try { 

           Medicamentos m = new Medicamentos(); 

           m.setId(medicamentoSelecionadoId); 

           m.setNome(txtNome.getText()); 

           m.setFabricante(txtFabricante.getText()); 

           m.setQuantidade(Integer.parseInt(txtQuantidade.getText())); 

           m.setPreco(Double.parseDouble(txtPreco.getText())); 



           new MedicamentosDao().atualizar(m); 

           JOptionPane.showMessageDialog(this, "Medicamento atualizado!"); 

           limparCampos(); 

           carregarMedicamentos(); 

       } catch (Exception e) { 

           JOptionPane.showMessageDialog(this, "Erro ao atualizar: " + e.getMessage()); 

       } 

   } 



   private void excluirMedicamento() { 

       if (medicamentoSelecionadoId == -1) { 

           JOptionPane.showMessageDialog(this, "Selecione um medicamento."); 

           return; 

       } 

       int confirm = JOptionPane.showConfirmDialog(this, "Deseja excluir?", "Confirmação", JOptionPane.YES_NO_OPTION); 

       if (confirm == JOptionPane.YES_OPTION) { 

           try { 

               new MedicamentosDao().excluir(medicamentoSelecionadoId); 

               JOptionPane.showMessageDialog(this, "Excluído com sucesso!"); 

               limparCampos(); 

               carregarMedicamentos(); 

           } catch (Exception e) { 

               JOptionPane.showMessageDialog(this, "Erro ao excluir: " + e.getMessage()); 

           } 

       } 

   } 



   private void limparCampos() { 

       txtNome.setText(""); 

       txtFabricante.setText(""); 

       txtQuantidade.setText(""); 

       txtPreco.setText(""); 

       medicamentoSelecionadoId = -1; 

       tabela.clearSelection(); 

   } 

} 
