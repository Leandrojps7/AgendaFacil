package model;

public class Prestador {
    private String nome;
    private String especialidade;
    private boolean ativo;

    // Construtor vazio (para o DAO)
    public Prestador() {}

    // Construtor sem ID (para cadastro)
    public Prestador(String nome, String especialidade, boolean ativo) {
        this.nome = nome;
        this.especialidade = especialidade;
        this.ativo = ativo;
    }

    // Getters e Setters
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getEspecialidade() { return especialidade; }
    public void setEspecialidade(String especialidade) { this.especialidade = especialidade; }
    public boolean isAtivo() { return ativo; }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }
}
