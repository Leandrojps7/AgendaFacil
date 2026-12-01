package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PrestadorDAO {

    public void salvar(Prestador prestador) {
        String sql = "INSERT INTO providers (name, specialty, active) VALUES (?, ?, ?)";

        // Abre a conexão, executa e o try-with-resources fecha automaticamente
        try (Connection conn = ConexaoBanco.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, prestador.getNome());
            stmt.setString(2, prestador.getEspecialidade());
            stmt.setBoolean(3, prestador.isAtivo());

            stmt.executeUpdate();
            System.out.println("Prestador salvo: " + prestador.getNome());

        } catch (SQLException e) {
            System.out.println("Erro ao salvar prestador: " + e.getMessage());
        }
    }

    public List<Prestador> listarTodos() {
        List<Prestador> lista = new ArrayList<>();
        String sql = "SELECT * FROM providers";

        // Abre a conexão, executa e o try-with-resources fecha automaticamente
        try (Connection conn = ConexaoBanco.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(new Prestador(
                        rs.getString("name"),
                        rs.getString("specialty"),
                        rs.getBoolean("active")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar prestadores: " + e.getMessage());
        }
        return lista;
    }
}