package model;

public class Servico {
    private int id;
    private String nome;
    private String descricao;
    private double preco;
    private int duracaoMinutos;

    public Servico(int id, String nome, String descricao, double preco, int duracaoMinutos) {
        this.id = id;
        setNome(nome);
        this.descricao = descricao;
        setPreco(preco);
        setDuracaoMinutos(duracaoMinutos);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do serviço não pode ser vazio");
        }
        this.nome = nome;
    }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public double getPreco() { return preco; }
    public void setPreco(double preco) {
        if (preco < 0) throw new IllegalArgumentException("Preço não pode ser negativo");
        this.preco = preco;
    }

    public int getDuracaoMinutos() { return duracaoMinutos; }
    public void setDuracaoMinutos(int duracaoMinutos) {
        if (duracaoMinutos <= 0) throw new IllegalArgumentException("Duração deve ser maior que zero");
        this.duracaoMinutos = duracaoMinutos;
    }

    @Override
    public String toString() {
        return "[Serviço] " + nome + " | R$ " + String.format("%.2f", preco) + " | " + duracaoMinutos + " min";
    }
}
