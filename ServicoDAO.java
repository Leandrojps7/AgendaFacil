package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ServicoDAO {

    public void salvar(Servico servico) {
        // O banco gera o UUID, então não passamos o ID.
        String sql = "INSERT INTO services (name, duration_minutes, price) VALUES (?, ?, ?)";

        try (Connection conn = ConexaoBanco.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, servico.getNome());
            stmt.setInt(2, servico.getDuracaoMinutos());
            stmt.setDouble(3, servico.getPreco());

            stmt.executeUpdate();
            System.out.println("Serviço salvo: " + servico.getNome());

        } catch (SQLException e) {
            System.out.println("Erro ao salvar serviço: " + e.getMessage());
        }
    }

    public List<Servico> listarTodos() {
        List<Servico> lista = new ArrayList<>();
        String sql = "SELECT * FROM services";

        try (Connection conn = ConexaoBanco.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                // Como a sua classe Servico ainda usa int para o ID,
                // passamos um 0 no ID (ou qualquer número) e o banco ignora.
                // O importante é pegar nome, duração e preço.
                Servico s = new Servico(
                        0, // ID provisório, já que a tabela visual não usa o UUID
                        rs.getString("name"),
                        "", // descricao (não temos na tabela)
                        rs.getDouble("price"),
                        rs.getInt("duration_minutes")
                );
                lista.add(s);
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar serviços: " + e.getMessage());
        }
        return lista;
    }
}
