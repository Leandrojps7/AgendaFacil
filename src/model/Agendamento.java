package model;

import java.time.LocalDateTime;

public class Agendamento {
    private int id;
    private Cliente cliente;
    private Prestador prestador;
    private Servico servico;
    private LocalDateTime dataHora;
    private StatusAgendamento status;

    public Agendamento(int id, Cliente cliente, Prestador prestador, Servico servico, LocalDateTime dataHora, StatusAgendamento status) {
        this.id = id;
        setCliente(cliente);
        setPrestador(prestador);
        setServico(servico);
        setDataHora(dataHora);
        this.status = status;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) {
        if (cliente == null) throw new IllegalArgumentException("Cliente obrigatório");
        this.cliente = cliente;
    }

    public Prestador getPrestador() { return prestador; }
    public void setPrestador(Prestador prestador) {
        if (prestador == null) throw new IllegalArgumentException("Prestador obrigatório");
        this.prestador = prestador;
    }

    public Servico getServico() { return servico; }
    public void setServico(Servico servico) {
        if (servico == null) throw new IllegalArgumentException("Serviço obrigatório");
        this.servico = servico;
    }

    public LocalDateTime getDataHora() { return dataHora; }
    public void setDataHora(LocalDateTime dataHora) {
        if (dataHora == null) throw new IllegalArgumentException("Data/hora obrigatória");
        this.dataHora = dataHora;
    }

    public StatusAgendamento getStatus() { return status; }
    public void setStatus(StatusAgendamento status) { this.status = status; }

    @Override
    public String toString() {
        return "Agendamento #" + id + " | " + cliente.getNome() + " -> " + prestador.getNome()
                + " | " + servico.getNome() + " | " + dataHora + " | " + status;
    }
}
