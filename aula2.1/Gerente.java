package aula;

public class Gerente extends Funcionario implements Autenticavel {
    private String senha;

    public Gerente(String nome, String cpf, String email, double salarioBase, double comissao, String senha) {
        super(nome, cpf, email, salarioBase, comissao);
        this.senha = senha;
    }

    @Override
    public double calcSalario() {
        double bonusGerente = 1000.0;
        return salarioBase + comissao + bonusGerente;
    }

    @Override
    public boolean login(String senha) {
        return this.senha != null && this.senha.equals(senha);
    }
}
