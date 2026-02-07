package aula;

public class Cliente extends Pessoa implements Autenticavel {
    private String senha;

    public Cliente(String nome, String cpf, String email, String senha) {
        super(nome, cpf, email);
        this.senha = senha;
    }

    @Override
    public boolean login(String senha) {
        return this.senha != null && this.senha.equals(senha);
    }
}
