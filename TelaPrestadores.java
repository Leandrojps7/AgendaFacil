package view;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import model.Agenda;
import model.Prestador;
import model.PrestadorDAO;

public class TelaPrestadores extends JDialog {
    private DefaultTableModel modeloTabela;
    private PrestadorDAO prestadorDAO;

    public TelaPrestadores(JFrame parent, Agenda agenda) {
        super(parent, "Gerenciar Prestadores", true);
        this.prestadorDAO = new PrestadorDAO();

        this.setSize(600, 500);
        this.setLocationRelativeTo(parent);
        this.setLayout(new BorderLayout(10, 10));
        ((JPanel)this.getContentPane()).setBorder(new EmptyBorder(10, 10, 10, 10));
        this.getContentPane().setBackground(Estilo.FUNDO_ESCURO);

        // --- Painel de Botões ---
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.LEFT));
        painelBotoes.setBackground(Estilo.FUNDO_ESCURO);

        JButton btnNovo = new JButton("+ Novo Prestador");
        btnNovo.setBackground(Estilo.VERDE_AGUA);
        btnNovo.setForeground(Color.WHITE);

        JButton btnAtualizar = new JButton("Atualizar Lista");
        btnAtualizar.setBackground(Estilo.PAINEL_ESCURO);
        btnAtualizar.setForeground(Estilo.TEXTO_CLARO);

        painelBotoes.add(btnNovo);
        painelBotoes.add(btnAtualizar);
        this.add(painelBotoes, "North");

        // --- Tabela ---
        String[] colunas = new String[]{"Nome", "Especialidade", "Ativo"};
        this.modeloTabela = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable tabela = new JTable(this.modeloTabela);
        tabela.setBackground(Estilo.PAINEL_ESCURO);
        tabela.setForeground(Estilo.TEXTO_CLARO);
        tabela.setRowHeight(25);

        JScrollPane scroll = new JScrollPane(tabela);
        this.add(scroll, "Center");

        // --- Ações ---
        btnNovo.addActionListener(e -> abrirTelaCadastro());
        btnAtualizar.addActionListener(e -> carregarPrestadoresDoBanco());

        carregarPrestadoresDoBanco();
    }

    private void carregarPrestadoresDoBanco() {
        modeloTabela.setRowCount(0);
        for (Prestador p : prestadorDAO.listarTodos()) {
            modeloTabela.addRow(new Object[]{p.getNome(), p.getEspecialidade(), p.isAtivo() ? "Sim" : "Não"});
        }
    }

    private void abrirTelaCadastro() {
        JDialog dialog = new JDialog(this, "Novo Prestador", true);
        dialog.setSize(400, 220);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new GridLayout(3, 2, 10, 10));
        dialog.getContentPane().setBackground(Estilo.FUNDO_ESCURO);
        ((JPanel)dialog.getContentPane()).setBorder(new EmptyBorder(10, 10, 10, 10));

        JTextField txtNome = criarTextField();
        JTextField txtEspecialidade = criarTextField();

        dialog.add(criarLabel("Nome:")); dialog.add(txtNome);
        dialog.add(criarLabel("Especialidade:")); dialog.add(txtEspecialidade);

        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.setBackground(Estilo.VERDE_AGUA);
        btnSalvar.setForeground(Color.WHITE);

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setBackground(Estilo.PAINEL_ESCURO);
        btnCancelar.setForeground(Estilo.TEXTO_CLARO);

        dialog.add(btnCancelar);
        dialog.add(btnSalvar);

        btnCancelar.addActionListener(e -> dialog.dispose());

        btnSalvar.addActionListener(e -> {
            String nome = txtNome.getText();
            String esp = txtEspecialidade.getText();

            if (nome.trim().isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "O nome não pode ser vazio.", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Prestador p = new Prestador(nome, esp, true); // true = ativo
            prestadorDAO.salvar(p);

            JOptionPane.showMessageDialog(dialog, "Prestador salvo com sucesso!");
            dialog.dispose();
            carregarPrestadoresDoBanco();
        });

        dialog.setVisible(true);
    }

    private JLabel criarLabel(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setForeground(Estilo.TEXTO_CINZA);
        return lbl;
    }

    private JTextField criarTextField() {
        JTextField txt = new JTextField();
        txt.setBackground(Estilo.PAINEL_ESCURO);
        txt.setForeground(Estilo.TEXTO_CLARO);
        txt.setCaretColor(Estilo.TEXTO_CLARO);
        return txt;
    }
}