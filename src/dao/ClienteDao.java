package dao;
import java.sql.*; 

import java.util.*; 

import model.Cliente; 

 

public class ClienteDao { 

 

    public void adicionar(Cliente cliente) throws SQLException { 

        Connection con = Conexao.conectar(); 

        String sql = "INSERT INTO clientes (nome, cpf, telefone, email) VALUES (?, ?, ?, ?)"; 

        PreparedStatement pst = con.prepareStatement(sql); 

        pst.setString(1, cliente.getNome()); 

        pst.setString(2, cliente.getCpf()); 

        pst.setString(3, cliente.getTelefone()); 

        pst.setString(4, cliente.getEmail()); 

        pst.executeUpdate(); 

        con.close(); 

    } 

 

    public List<Cliente> listarTodos() throws SQLException { 

        List<Cliente> lista = new ArrayList<>(); 

        Connection con = Conexao.conectar(); 

        String sql = "SELECT * FROM clientes"; 

        PreparedStatement pst = con.prepareStatement(sql); 

        ResultSet rs = pst.executeQuery(); 

        while (rs.next()) { 

            Cliente c = new Cliente(); 

            c.setId(rs.getInt("id")); 

            c.setNome(rs.getString("nome")); 

            c.setCpf(rs.getString("cpf")); 

            c.setTelefone(rs.getString("telefone")); 

            c.setEmail(rs.getString("email")); 

            lista.add(c); 

        } 

        con.close(); 

        return lista; 

    } 

 

    public void atualizar(Cliente cliente) throws SQLException { 

        Connection con = Conexao.conectar(); 

        String sql = "UPDATE clientes SET nome=?, cpf=?, telefone=?, email=? WHERE id=?"; 

        PreparedStatement pst = con.prepareStatement(sql); 

        pst.setString(1, cliente.getNome()); 

        pst.setString(2, cliente.getCpf()); 

        pst.setString(3, cliente.getTelefone()); 

        pst.setString(4, cliente.getEmail()); 

        pst.setInt(5, cliente.getId()); 

        pst.executeUpdate(); 

        con.close(); 

    } 

 

    public void excluir(int id) throws SQLException { 

        Connection con = Conexao.conectar(); 

        String sql = "DELETE FROM clientes WHERE id=?"; 

        PreparedStatement pst = con.prepareStatement(sql); 

        pst.setInt(1, id); 

        pst.executeUpdate(); 

        con.close(); 

    } 

} 