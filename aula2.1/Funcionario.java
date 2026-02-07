package aula;

public abstract class Funcionario extends Pessoa {
    protected double salarioBase;
    protected double comissao;

    public Funcionario(String nome, String cpf, String email, double salarioBase, double comissao) {
        super(nome, cpf, email);
        this.salarioBase = salarioBase;
        this.comissao = comissao;
    }

    public double getSalarioBase() { return salarioBase; }
    public double getComissao() { return comissao; }

    public abstract double calcSalario();
}
