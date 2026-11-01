package model;

public class Prestador extends Usuario {
    private String especialidade;

    public Prestador(int id, String nome, String email, String telefone, String especialidade) {
        super(id, nome, email, telefone);
        setEspecialidade(especialidade);
    }

    public String getEspecialidade() { return especialidade; }
    public void setEspecialidade(String especialidade) {
        if (especialidade == null || especialidade.trim().isEmpty()) {
            throw new IllegalArgumentException("Especialidade não pode ser vazia");
        }
        this.especialidade = especialidade;
    }

    @Override
    public String toString() {
        return "[Prestador] " + super.toString() + " | Especialidade: " + especialidade;
    }
}
