package view;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import model.Agenda;
import model.Servico;
import model.ServicoDAO;

public class TelaServicos extends JDialog {
    private DefaultTableModel modeloTabela;
    private ServicoDAO servicoDAO;

    public TelaServicos(JFrame parent, Agenda agenda) {
        super(parent, "Gerenciar Serviços", true);
        this.servicoDAO = new ServicoDAO();

        this.setSize(600, 500);
        this.setLocationRelativeTo(parent);
        this.setLayout(new BorderLayout(10, 10));
        ((JPanel)this.getContentPane()).setBorder(new EmptyBorder(10, 10, 10, 10));
        this.getContentPane().setBackground(Estilo.FUNDO_ESCURO);

        // --- Painel de Botões ---
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.LEFT));
        painelBotoes.setBackground(Estilo.FUNDO_ESCURO);

        JButton btnNovo = new JButton("+ Novo Serviço");
        btnNovo.setBackground(Estilo.VERDE_AGUA);
        btnNovo.setForeground(Color.WHITE);

        JButton btnAtualizar = new JButton("Atualizar Lista");
        btnAtualizar.setBackground(Estilo.PAINEL_ESCURO);
        btnAtualizar.setForeground(Estilo.TEXTO_CLARO);

        painelBotoes.add(btnNovo);
        painelBotoes.add(btnAtualizar);
        this.add(painelBotoes, "North");

        // --- Tabela ---
        String[] colunas = new String[]{"Nome", "Duração (min)", "Preço (R$)"};
        this.modeloTabela = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        JTable tabela = new JTable(this.modeloTabela);
        tabela.setBackground(Estilo.PAINEL_ESCURO);
        tabela.setForeground(Estilo.TEXTO_CLARO);
        tabela.setRowHeight(25);

        JScrollPane scroll = new JScrollPane(tabela);
        this.add(scroll, "Center");

        // --- Ações ---
        btnNovo.addActionListener(e -> abrirTelaCadastro());
        btnAtualizar.addActionListener(e -> carregarServicosDoBanco());

        carregarServicosDoBanco();
    }

    private void carregarServicosDoBanco() {
        modeloTabela.setRowCount(0);
        for (Servico s : servicoDAO.listarTodos()) {
            modeloTabela.addRow(new Object[]{s.getNome(), s.getDuracaoMinutos(), String.format("%.2f", s.getPreco())});
        }
    }

    private void abrirTelaCadastro() {
        JDialog dialog = new JDialog(this, "Novo Serviço", true);
        dialog.setSize(400, 250);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new GridLayout(4, 2, 10, 10));
        dialog.getContentPane().setBackground(Estilo.FUNDO_ESCURO);
        ((JPanel)dialog.getContentPane()).setBorder(new EmptyBorder(10, 10, 10, 10));

        JTextField txtNome = criarTextField();
        JTextField txtDuracao = criarTextField();
        JTextField txtPreco = criarTextField();

        dialog.add(criarLabel("Nome:")); dialog.add(txtNome);
        dialog.add(criarLabel("Duração (min):")); dialog.add(txtDuracao);
        dialog.add(criarLabel("Preço (R$):")); dialog.add(txtPreco);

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
            try {
                String nome = txtNome.getText();
                int duracao = Integer.parseInt(txtDuracao.getText());
                double preco = Double.parseDouble(txtPreco.getText().replace(",", "."));

                Servico s = new Servico(0, nome, "", preco, duracao);
                servicoDAO.salvar(s);

                JOptionPane.showMessageDialog(dialog, "Serviço salvo!");
                dialog.dispose();
                carregarServicosDoBanco();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Duração e Preço devem ser números!", "Erro", JOptionPane.ERROR_MESSAGE);
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(dialog, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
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
