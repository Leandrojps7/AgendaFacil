package model;

public abstract class Usuario {
    private int id;
    private String nome;
    private String email;
    private String telefone;

    // 1. Construtor VAZIO (Necessário para o DAO)
    public Usuario() {
    }

    // 2. Construtor SEM ID (Para criar novos clientes antes de salvar no banco)
    public Usuario(String nome, String email, String telefone) {
        setNome(nome);
        setEmail(email);
        setTelefone(telefone);
    }

    // 3. Construtor ORIGINAL (Mantido para não quebrar o resto do seu código)
    public Usuario(int id, String nome, String email, String telefone) {
        this.id = id;
        setNome(nome);
        setEmail(email);
        setTelefone(telefone);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome não pode ser vazio");
        }
        this.nome = nome;
    }

    public String getEmail() { return email; }
    public void setEmail(String email) {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Email inválido");
        }
        this.email = email;
    }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) {
        if (telefone == null || telefone.trim().isEmpty()) {
            throw new IllegalArgumentException("Telefone não pode ser vazio");
        }
        this.telefone = telefone;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Nome: " + nome + " | Email: " + email + " | Tel: " + telefone;
    }
}