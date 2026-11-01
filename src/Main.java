import com.formdev.flatlaf.FlatDarkLaf;
import model.Agenda;
import model.Cliente;
import view.TelaLogin;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {
        // Configura o tema escuro do FlatLaf
        try {
            UIManager.setLookAndFeel(new FlatDarkLaf());
        } catch (Exception ex) {
            System.err.println("Falha ao inicializar o tema.");
        }

        // Cria a Agenda geral do sistema
        Agenda agenda = new Agenda();

        // --- SIMULANDO O BANCO DE DADOS ---
        // Já cadastramos o admin de teste logo que o sistema abre
        Cliente admin = new Cliente(1, "Leandro (Admin)", "admin@agendafacil.com", "51999999999");
        agenda.adicionarCliente(admin);

        // Roda a interface
        SwingUtilities.invokeLater(() -> {
            // Passa a agenda já com o admin pro login
            TelaLogin tela = new TelaLogin(agenda);
            tela.setVisible(true);
        });
    }
}