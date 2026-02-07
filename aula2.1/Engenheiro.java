package aula;

public class Engenheiro extends Funcionario {
    public Engenheiro(String nome, String cpf, String email, double salarioBase, double comissao) {
        super(nome, cpf, email, salarioBase, comissao);
    }

    @Override
    public double calcSalario() {
        return salarioBase + comissao;
    }
}
