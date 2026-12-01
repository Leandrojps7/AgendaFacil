package view;

import model.Agenda;
import model.Cliente;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class TelaPrincipal extends JFrame {
    private Agenda agenda;
    private Cliente usuarioLogado; // Guarda quem logou

    public TelaPrincipal(Agenda agenda, Cliente usuarioLogado) {
        this.agenda = agenda;
        this.usuarioLogado = usuarioLogado;

        setTitle("AgendaFácil - Painel Principal");
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // --- MENU LATERAL ---
        JPanel painelLateral = new JPanel();
        painelLateral.setBackground(Estilo.PAINEL_ESCURO);
        painelLateral.setPreferredSize(new Dimension(250, 700));
        painelLateral.setLayout(new BoxLayout(painelLateral, BoxLayout.Y_AXIS));
        painelLateral.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel lblLogo = new JLabel("📅 AgendaFácil");
        lblLogo.setFont(Estilo.FONTE_TITULO);
        lblLogo.setForeground(Estilo.TEXTO_CLARO);
        lblLogo.setAlignmentX(Component.LEFT_ALIGNMENT);
        painelLateral.add(lblLogo);
        painelLateral.add(Box.createRigidArea(new Dimension(0, 40)));

        JButton btnVisaoGeral = criarBotaoMenu("Visão geral");
        JButton btnClientes = criarBotaoMenu("Meus Clientes");
        JButton btnPrestadores = criarBotaoMenu("Prestadores");
        JButton btnServicos = criarBotaoMenu("Serviços");
        JButton btnAgendamentos = criarBotaoMenu("Novo Agendamento");

        painelLateral.add(btnVisaoGeral);
        painelLateral.add(Box.createRigidArea(new Dimension(0, 10)));
        painelLateral.add(btnClientes);
        painelLateral.add(Box.createRigidArea(new Dimension(0, 10)));
        painelLateral.add(btnPrestadores);
        painelLateral.add(Box.createRigidArea(new Dimension(0, 10)));
        painelLateral.add(btnServicos);
        painelLateral.add(Box.createRigidArea(new Dimension(0, 10)));
        painelLateral.add(btnAgendamentos);

        painelLateral.add(Box.createVerticalGlue());

        JButton btnSair = criarBotaoMenu("Sair");
        btnSair.setForeground(new Color(255, 100, 100));
        btnSair.addActionListener(e -> System.exit(0));
        painelLateral.add(btnSair);

        // --- CONTEÚDO PRINCIPAL ---
        JPanel painelPrincipal = new JPanel();
        painelPrincipal.setBackground(Estilo.FUNDO_ESCURO);
        painelPrincipal.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.anchor = GridBagConstraints.NORTHWEST;

        // AQUI A MÁGICA ACONTECE: Pega o nome de quem logou!
        JLabel lblOla = new JLabel("Olá, " + usuarioLogado.getNome() + "!");
        lblOla.setFont(Estilo.FONTE_TITULO);
        lblOla.setForeground(Estilo.TEXTO_CLARO);
        painelPrincipal.add(lblOla, gbc);

        gbc.gridy = 1;
        JLabel lblSub = new JLabel("Acompanhe seus próximos horários e mantenha sua agenda organizada.");
        lblSub.setFont(Estilo.FONTE_NORMAL);
        lblSub.setForeground(Estilo.TEXTO_CINZA);
        painelPrincipal.add(lblSub, gbc);

        // --- AÇÕES ---
        btnClientes.addActionListener(e -> {
            new TelaClientes(this, agenda).setVisible(true);
        });

        // Conectando a tela de Prestadores
        btnPrestadores.addActionListener(e -> {
            new view.TelaPrestadores(this, agenda).setVisible(true);
        });

        // Conectando a tela de Serviços
        btnServicos.addActionListener(e -> {
            new view.TelaServicos(this, agenda).setVisible(true);
        });

        // NOVO: Conectando a tela de Agendamentos
        btnAgendamentos.addActionListener(e -> {
            new view.TelaAgendamento(this, agenda).setVisible(true);
        });

        btnVisaoGeral.addActionListener(e -> JOptionPane.showMessageDialog(this, "Você já está na Visão Geral!"));

        add(painelLateral, BorderLayout.WEST);
        add(painelPrincipal, BorderLayout.CENTER);
    }

    private JButton criarBotaoMenu(String texto) {
        JButton btn = new JButton(texto);
        btn.setFont(Estilo.FONTE_NORMAL);
        btn.setForeground(Estilo.TEXTO_CLARO);
        btn.setBackground(Estilo.PAINEL_ESCURO);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setMaximumSize(new Dimension(200, 40));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }
}