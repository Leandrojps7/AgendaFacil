package view;

import model.Agenda;
import model.Cliente;
import model.ClienteDAO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TelaClientes extends JDialog {
    private Agenda agenda;
    private DefaultTableModel modeloTabela;
    private ClienteDAO clienteDAO;

    public TelaClientes(JFrame parent, Agenda agenda) {
        super(parent, "Meus Clientes", true);
        this.agenda = agenda;
        this.clienteDAO = new ClienteDAO();

        this.setSize(700, 500);
        this.setLocationRelativeTo(parent);
        this.setLayout(new BorderLayout(10, 10));
        ((JPanel)this.getContentPane()).setBorder(new EmptyBorder(10, 10, 10, 10));
        this.getContentPane().setBackground(Estilo.FUNDO_ESCURO);

        // --- Painel Superior (Botões de Ação) ---
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.LEFT));
        painelBotoes.setBackground(Estilo.FUNDO_ESCURO);

        JButton btnNovo = new JButton("+ Novo Cliente");
        btnNovo.setBackground(Estilo.VERDE_AGUA);
        btnNovo.setForeground(Color.WHITE);

        JButton btnAtualizar = new JButton("Atualizar Lista");
        btnAtualizar.setBackground(Estilo.PAINEL_ESCURO);
        btnAtualizar.setForeground(Estilo.TEXTO_CLARO);

        painelBotoes.add(btnNovo);
        painelBotoes.add(btnAtualizar);
        this.add(painelBotoes, "North");

        // --- Tabela ---
        String[] colunas = new String[]{"Nome", "Email", "Telefone"};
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
        scroll.getViewport().setBackground(Estilo.FUNDO_ESCURO);
        this.add(scroll, "Center");

        // --- Ações dos Botões ---
        btnNovo.addActionListener(e -> abrirTelaCadastro());
        btnAtualizar.addActionListener(e -> carregarClientesDoBanco());

        carregarClientesDoBanco();
    }

    private void carregarClientesDoBanco() {
        modeloTabela.setRowCount(0);
        for (Cliente c : clienteDAO.listarTodos()) {
            modeloTabela.addRow(new Object[]{c.getNome(), c.getEmail(), c.getTelefone()});
        }
    }

    private void abrirTelaCadastro() {
        JDialog dialogCadastro = new JDialog(this, "Cadastrar Novo Cliente", true);
        dialogCadastro.setSize(400, 250);
        dialogCadastro.setLocationRelativeTo(this);
        dialogCadastro.setLayout(new GridLayout(4, 2, 10, 10));
        dialogCadastro.getContentPane().setBackground(Estilo.FUNDO_ESCURO);
        ((JPanel)dialogCadastro.getContentPane()).setBorder(new EmptyBorder(10, 10, 10, 10));

        JTextField txtNome = criarTextField();
        JTextField txtEmail = criarTextField();
        JTextField txtTelefone = criarTextField();

        dialogCadastro.add(criarLabel("Nome:")); dialogCadastro.add(txtNome);
        dialogCadastro.add(criarLabel("Email:")); dialogCadastro.add(txtEmail);
        dialogCadastro.add(criarLabel("Telefone:")); dialogCadastro.add(txtTelefone);

        JButton btnSalvar = new JButton("Salvar no Banco");
        btnSalvar.setBackground(Estilo.VERDE_AGUA);
        btnSalvar.setForeground(Color.WHITE);

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setBackground(Estilo.PAINEL_ESCURO);
        btnCancelar.setForeground(Estilo.TEXTO_CLARO);

        dialogCadastro.add(btnCancelar);
        dialogCadastro.add(btnSalvar);

        btnCancelar.addActionListener(e -> dialogCadastro.dispose());

        btnSalvar.addActionListener(e -> {
            try {
                String nome = txtNome.getText();
                String email = txtEmail.getText();
                String tel = txtTelefone.getText();

                Cliente c = new Cliente(nome, email, tel);
                clienteDAO.salvar(c);
                agenda.adicionarCliente(c);

                JOptionPane.showMessageDialog(dialogCadastro, "Cliente salvo com sucesso!");
                dialogCadastro.dispose();
                carregarClientesDoBanco();

            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(dialogCadastro, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });

        dialogCadastro.setVisible(true);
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