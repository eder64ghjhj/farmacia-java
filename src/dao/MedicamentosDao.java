package dao;
import model.Medicamentos; 

import java.sql.*; 

import java.util.*; 

 

public class MedicamentosDao { 

 

    public void adicionar(Medicamentos m) throws Exception { 

        Connection conn = Conexao.conectar(); 

        String sql = "INSERT INTO medicamentos (nome, fabricante, quantidade, preco) VALUES (?, ?, ?, ?)"; 

        PreparedStatement stmt = conn.prepareStatement(sql); 

        stmt.setString(1, m.getNome()); 

        stmt.setString(2, m.getFabricante()); 

        stmt.setInt(3, m.getQuantidade()); 

        stmt.setDouble(4, m.getPreco()); 

        stmt.executeUpdate(); 

        stmt.close(); 

        conn.close(); 

    } 

 

    public void atualizar(Medicamentos m) throws Exception { 

        Connection conn = Conexao.conectar(); 

        String sql = "UPDATE medicamentos SET nome=?, fabricante=?, quantidade=?, preco=? WHERE id=?"; 

        PreparedStatement stmt = conn.prepareStatement(sql); 

        stmt.setString(1, m.getNome()); 

        stmt.setString(2, m.getFabricante()); 

        stmt.setInt(3, m.getQuantidade()); 

        stmt.setDouble(4, m.getPreco()); 

        stmt.setInt(5, m.getId()); 

        stmt.executeUpdate(); 

        stmt.close(); 

        conn.close(); 

    } 

 

    public void excluir(int id) throws Exception { 

        Connection conn = Conexao.conectar(); 

        String sql = "DELETE FROM medicamentos WHERE id=?"; 

        PreparedStatement stmt = conn.prepareStatement(sql); 

        stmt.setInt(1, id); 

        stmt.executeUpdate(); 

        stmt.close(); 

        conn.close(); 

    } 

 

    public List<Medicamentos> listarTodos() throws Exception { 

        List<Medicamentos> lista = new ArrayList<>(); 

        Connection conn = Conexao.conectar(); 

        String sql = "SELECT * FROM medicamentos"; 

        PreparedStatement stmt = conn.prepareStatement(sql); 

        ResultSet rs = stmt.executeQuery(); 

 

        while (rs.next()) { 

            Medicamentos m = new Medicamentos(); 

            m.setId(rs.getInt("id")); 

            m.setNome(rs.getString("nome")); 

            m.setFabricante(rs.getString("fabricante")); 

            m.setQuantidade(rs.getInt("quantidade")); 

            m.setPreco(rs.getDouble("preco")); 

            lista.add(m); 

        } 

 

        rs.close(); 

        stmt.close(); 

        conn.close(); 

 

        return lista; 

    } 

} 