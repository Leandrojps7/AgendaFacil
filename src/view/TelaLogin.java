package view;

import model.Agenda;
import model.Cliente;

import javax.swing.*;
import java.awt.*;

public class TelaLogin extends JFrame {
    private Agenda agenda; // Guarda a agenda recebida

    public TelaLogin(Agenda agenda) {
        this.agenda = agenda; // Salva a agenda

        setTitle("AgendaFácil - Login");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(1, 2));

        // --- LADO ESQUERDO (Branding) ---
        JPanel painelEsquerdo = new JPanel();
        painelEsquerdo.setBackground(Estilo.PAINEL_ESCURO);
        painelEsquerdo.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel lblLogo = new JLabel("📅 AgendaFácil");
        lblLogo.setFont(Estilo.FONTE_TITULO);
        lblLogo.setForeground(Estilo.AZUL_BOTAO);
        painelEsquerdo.add(lblLogo, gbc);

        gbc.gridy = 1;
        JLabel lblSlogan = new JLabel("Seu tempo, bem organizado.");
        lblSlogan.setFont(Estilo.FONTE_NORMAL);
        lblSlogan.setForeground(Estilo.TEXTO_CLARO);
        painelEsquerdo.add(lblSlogan, gbc);

        // --- LADO DIREITO (Formulário) ---
        JPanel painelDireito = new JPanel();
        painelDireito.setBackground(Estilo.FUNDO_ESCURO);
        painelDireito.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0; c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(5, 40, 5, 40);

        JLabel lblAcesso = new JLabel("Acesse sua conta");
        lblAcesso.setFont(Estilo.FONTE_TITULO);
        lblAcesso.setForeground(Estilo.TEXTO_CLARO);
        c.gridy = 0; c.insets = new Insets(0, 40, 20, 40);
        painelDireito.add(lblAcesso, c);

        c.gridy = 1; c.insets = new Insets(5, 40, 5, 40);
        JLabel lblEmail = new JLabel("Usuário ou e-mail");
        lblEmail.setFont(Estilo.FONTE_PEQUENA);
        lblEmail.setForeground(Estilo.TEXTO_CINZA);
        painelDireito.add(lblEmail, c);

        c.gridy = 2;
        JTextField txtUsuario = new JTextField("admin@agendafacil.com"); // Já preenchido pro teste
        txtUsuario.setPreferredSize(new Dimension(300, 35));
        txtUsuario.setBackground(Estilo.PAINEL_ESCURO);
        txtUsuario.setForeground(Estilo.TEXTO_CLARO);
        txtUsuario.setCaretColor(Estilo.TEXTO_CLARO);
        txtUsuario.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        painelDireito.add(txtUsuario, c);

        c.gridy = 3; c.insets = new Insets(15, 40, 5, 40);
        JLabel lblSenha = new JLabel("Senha");
        lblSenha.setFont(Estilo.FONTE_PEQUENA);
        lblSenha.setForeground(Estilo.TEXTO_CINZA);
        painelDireito.add(lblSenha, c);

        c.gridy = 4; c.insets = new Insets(5, 40, 5, 40);
        JPasswordField txtSenha = new JPasswordField("1234"); // Já preenchido
        txtSenha.setPreferredSize(new Dimension(300, 35));
        txtSenha.setBackground(Estilo.PAINEL_ESCURO);
        txtSenha.setForeground(Estilo.TEXTO_CLARO);
        txtSenha.setCaretColor(Estilo.TEXTO_CLARO);
        txtSenha.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        painelDireito.add(txtSenha, c);

        c.gridy = 5; c.insets = new Insets(25, 40, 5, 40);
        JButton btnEntrar = new JButton("Entrar");
        btnEntrar.setPreferredSize(new Dimension(300, 40));
        btnEntrar.setBackground(Estilo.VERDE_AGUA);
        btnEntrar.setForeground(Color.WHITE);
        btnEntrar.setFont(Estilo.FONTE_NORMAL);
        btnEntrar.setFocusPainted(false);
        btnEntrar.setBorderPainted(false);
        painelDireito.add(btnEntrar, c);

        // Ação do Botão Entrar (Buscando na Agenda)
        btnEntrar.addActionListener(e -> {
            String usuarioDigitado = txtUsuario.getText();
            String senhaDigitada = new String(txtSenha.getPassword());

            // Procura na agenda um cliente cujo email seja igual ao que foi digitado
            Cliente clienteLogado = agenda.getClientes().stream()
                    .filter(c1 -> c1.getEmail().equals(usuarioDigitado))
                    .findFirst()
                    .orElse(null);

            // Valida se achou o usuário e se a senha é 1234
            if (clienteLogado != null && senhaDigitada.equals("1234")) {
                dispose();
                // Passa a agenda E o cliente logado pra tela principal
                new TelaPrincipal(agenda, clienteLogado).setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "Usuário não encontrado ou senha incorreta!", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });

        add(painelEsquerdo);
        add(painelDireito);
    }
}