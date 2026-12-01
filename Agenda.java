package model;

import java.util.ArrayList;
import java.util.List;

public class Agenda {
    private List<Cliente> clientes = new ArrayList<>();
    private List<Prestador> prestadores = new ArrayList<>();
    private List<Servico> servicos = new ArrayList<>();
    private List<Agendamento> agendamentos = new ArrayList<>();

    public void adicionarCliente(Cliente c) { clientes.add(c); }
    public List<Cliente> getClientes() { return clientes; }

    public void adicionarPrestador(Prestador p) { prestadores.add(p); }
    public List<Prestador> getPrestadores() { return prestadores; }

    public void adicionarServico(Servico s) { servicos.add(s); }
    public List<Servico> getServicos() { return servicos; }

    public void adicionarAgendamento(Agendamento a) { agendamentos.add(a); }
    public List<Agendamento> getAgendamentos() { return agendamentos; }

    public void listarAgendamentos() {
        if (agendamentos.isEmpty()) {
            System.out.println("Nenhum agendamento cadastrado.");
            return;
        }
        for (Agendamento a : agendamentos) {
            System.out.println(a);
        }
    }
}
