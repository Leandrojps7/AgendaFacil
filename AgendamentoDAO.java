package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDateTime;

public class AgendamentoDAO {

    public void salvar(Agendamento agendamento) {
        // A tabela appointments precisa dos IDs de cliente, prestador e serviço.
        // Como o nosso modelo em memória ainda não guarda o UUID do banco,
        // precisamos buscar esses IDs pelo nome (ou email) na hora de salvar.
        // Para simplificar agora, vamos buscar o ID pelo e-mail do cliente e nome do prestador/serviço.

        String sql = "INSERT INTO appointments (client_id, provider_id, service_id, start_time, end_time, status) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexaoBanco.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            // Busca os IDs (UUIDs) consultando as tabelas pelo nome/email
            String clientId = buscarId("clients", "email", agendamento.getCliente().getEmail());
            String providerId = buscarId("providers", "name", agendamento.getPrestador().getNome());
            String serviceId = buscarId("services", "name", agendamento.getServico().getNome());

            if (clientId == null || providerId == null || serviceId == null) {
                System.out.println("❌ Erro: Cliente, Prestador ou Serviço não encontrado no banco.");
                return;
            }

            stmt.setObject(1, java.util.UUID.fromString(clientId));
            stmt.setObject(2, java.util.UUID.fromString(providerId));
            stmt.setObject(3, java.util.UUID.fromString(serviceId));

            // Converte LocalDateTime para Timestamp do SQL
            stmt.setTimestamp(4, java.sql.Timestamp.valueOf(agendamento.getDataHora()));

            // Calcula o fim com base na duração do serviço
            LocalDateTime fim = agendamento.getDataHora().plusMinutes(agendamento.getServico().getDuracaoMinutos());
            stmt.setTimestamp(5, java.sql.Timestamp.valueOf(fim));

            stmt.setString(6, "scheduled");

            stmt.executeUpdate();
            System.out.println("✅ Agendamento salvo com sucesso!");

        } catch (SQLException e) {
            System.out.println("❌ Erro ao salvar agendamento: " + e.getMessage());
        }
    }

    // Método auxiliar para buscar o UUID de uma tabela pelo nome/email
    private String buscarId(String tabela, String coluna, String valor) {
        String sql = "SELECT id FROM " + tabela + " WHERE " + coluna + " = ?";
        try (Connection conn = ConexaoBanco.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, valor);
            try (java.sql.ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("id");
                }
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar ID: " + e.getMessage());
        }
        return null;
    }
}