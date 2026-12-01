package view;

import model.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class TelaAgendamento extends JDialog {
    private Agenda agenda;
    private JComboBox<Cliente> comboClientes;
    private JComboBox<Prestador> comboPrestadores;
    private JComboBox<Servico> comboServicos;
    private JTextField txtDataHora;

    public TelaAgendamento(JFrame parent, Agenda agenda) {
        super(parent, "Novo Agendamento", true);
        this.agenda = agenda;

        setSize(500, 400);
        setLocationRelativeTo(parent);
        setLayout(new GridLayout(6, 2, 10, 10));
        getContentPane().setBackground(Estilo.FUNDO_ESCURO);
        ((JPanel)getContentPane()).setBorder(new EmptyBorder(20, 20, 20, 20));

        // Carrega as listas do banco
        ClienteDAO clienteDAO = new ClienteDAO();
        PrestadorDAO prestadorDAO = new PrestadorDAO();
        ServicoDAO servicoDAO = new ServicoDAO();

        List<Cliente> clientes = clienteDAO.listarTodos();
        List<Prestador> prestadores = prestadorDAO.listarTodos();
        List<Servico> servicos = servicoDAO.listarTodos();

        // ComboBoxes
        comboClientes = new JComboBox<>(clientes.toArray(new Cliente[0]));
        comboPrestadores = new JComboBox<>(prestadores.toArray(new Prestador[0]));
        comboServicos = new JComboBox<>(servicos.toArray(new Servico[0]));

        // Campo de Data/Hora (formato simples)
        txtDataHora = new JTextField("2026-12-02 14:00");

        add(criarLabel("Cliente:")); add(comboClientes);
        add(criarLabel("Prestador:")); add(comboPrestadores);
        add(criarLabel("Serviço:")); add(comboServicos);
        add(criarLabel("Data e Hora (AAAA-MM-DD HH:MM):")); add(txtDataHora);

        JButton btnSalvar = new JButton("Salvar Agendamento");
        btnSalvar.setBackground(Estilo.VERDE_AGUA);
        btnSalvar.setForeground(Color.WHITE);

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setBackground(Estilo.PAINEL_ESCURO);
        btnCancelar.setForeground(Estilo.TEXTO_CLARO);

        add(btnCancelar); add(btnSalvar);

        btnCancelar.addActionListener(e -> dispose());

        btnSalvar.addActionListener(e -> {
            try {
                Cliente cliente = (Cliente) comboClientes.getSelectedItem();
                Prestador prestador = (Prestador) comboPrestadores.getSelectedItem();
                Servico servico = (Servico) comboServicos.getSelectedItem();

                if (cliente == null || prestador == null || servico == null) {
                    JOptionPane.showMessageDialog(this, "Selecione todos os campos!", "Erro", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Converte a string de data/hora
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
                LocalDateTime dataHora = LocalDateTime.parse(txtDataHora.getText(), formatter);

                // CORREÇÃO AQUI: Forçando o pacote model
                Agendamento agendamento = new Agendamento(0, cliente, prestador, servico, dataHora, model.StatusAgendamento.PENDENTE);

                AgendamentoDAO dao = new AgendamentoDAO();
                dao.salvar(agendamento);

                JOptionPane.showMessageDialog(this, "Agendamento salvo com sucesso!");
                dispose();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    private JLabel criarLabel(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setForeground(Estilo.TEXTO_CINZA);
        return lbl;
    }
}