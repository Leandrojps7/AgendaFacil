package model;

public class Cliente extends Usuario {
    public Cliente(int id, String nome, String email, String telefone) {
        super(id, nome, email, telefone);
    }

    @Override
    public String toString() {
        return "[Cliente] " + super.toString();
    }
}
