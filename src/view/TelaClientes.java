package view;

import model.Agenda;
import model.Cliente;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TelaClientes extends JDialog {
    private Agenda agenda;
    private DefaultTableModel modeloTabela;

    public TelaClientes(JFrame parent, Agenda agenda) {
        super(parent, "Gerenciar Clientes", true);
        this.agenda = agenda;

        setSize(600, 500);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout(10, 10));
        ((JPanel)getContentPane()).setBorder(new EmptyBorder(10, 10, 10, 10));
        getContentPane().setBackground(Estilo.FUNDO_ESCURO);

        // --- FORMULÁRIO DE CADASTRO (TOPO) ---
        JPanel painelForm = new JPanel(new GridLayout(2, 5, 5, 5));
        painelForm.setBackground(Estilo.FUNDO_ESCURO);

        painelForm.add(criarLabel("ID")); painelForm.add(criarLabel("Nome"));
        painelForm.add(criarLabel("Email")); painelForm.add(criarLabel("Telefone")); painelForm.add(new JLabel(""));

        JTextField txtId = criarTextField();
        JTextField txtNome = criarTextField();
        JTextField txtEmail = criarTextField();
        JTextField txtTelefone = criarTextField();
        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.setBackground(Estilo.VERDE_AGUA);
        btnSalvar.setForeground(Color.WHITE);

        painelForm.add(txtId); painelForm.add(txtNome);
        painelForm.add(txtEmail); painelForm.add(txtTelefone);
        painelForm.add(btnSalvar);

        add(painelForm, BorderLayout.NORTH);

        // --- TABELA DE LISTAGEM (CENTRO) ---
        String[] colunas = {"ID", "Nome", "Email", "Telefone"};
        modeloTabela = new DefaultTableModel(colunas, 0);
        JTable tabela = new JTable(modeloTabela);
        tabela.setBackground(Estilo.PAINEL_ESCURO);
        tabela.setForeground(Estilo.TEXTO_CLARO);
        tabela.setRowHeight(25);

        JScrollPane scroll = new JScrollPane(tabela);
        scroll.getViewport().setBackground(Estilo.FUNDO_ESCURO);
        add(scroll, BorderLayout.CENTER);

        // --- AÇÃO DO BOTÃO SALVAR ---
        btnSalvar.addActionListener(e -> {
            try {
                int id = Integer.parseInt(txtId.getText());
                String nome = txtNome.getText();
                String email = txtEmail.getText();
                String tel = txtTelefone.getText();

                // Cria o cliente (nossas validações da classe vão rodar aqui)
                Cliente c = new Cliente(id, nome, email, tel);
                agenda.adicionarCliente(c);

                // Adiciona na tabela visual
                modeloTabela.addRow(new Object[]{c.getId(), c.getNome(), c.getEmail(), c.getTelefone()});

                // Limpa os campos
                txtId.setText(""); txtNome.setText(""); txtEmail.setText(""); txtTelefone.setText("");
                JOptionPane.showMessageDialog(this, "Cliente cadastrado com sucesso!");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "O ID deve ser um número!", "Erro", JOptionPane.ERROR_MESSAGE);
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro de Validação", JOptionPane.ERROR_MESSAGE);
            }
        });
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