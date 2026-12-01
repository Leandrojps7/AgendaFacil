package model;

public class Cliente extends Usuario {

    // Construtor vazio (necessário para o DAO buscar do banco)
    public Cliente() {
        super();
    }

    // Construtor que já existia (para a simulação em memória)
    public Cliente(int id, String nome, String email, String telefone) {
        super(id, nome, email, telefone);
    }

    // NOVO: Construtor sem ID (para quando o banco for gerar o UUID)
    public Cliente(String nome, String email, String telefone) {
        super(nome, email, telefone);
    }

    @Override
    public String toString() {
        return "[Cliente] " + super.toString();
    }
}