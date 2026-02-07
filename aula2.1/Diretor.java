package aula;

public class Diretor extends Funcionario implements Autenticavel {
    private String senha;

    public Diretor(String nome, String cpf, String email, double salarioBase, double comissao, String senha) {
        super(nome, cpf, email, salarioBase, comissao);
        this.senha = senha;
    }

    @Override
    public double calcSalario() {
        double bonusDiretor = 2000.0;
        return salarioBase + comissao + bonusDiretor;
    }

    @Override
    public boolean login(String senha) {
        return this.senha != null && this.senha.equals(senha);
    }
}
