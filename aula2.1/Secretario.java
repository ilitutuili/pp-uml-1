package aula;

public class Secretario extends Funcionario {
    public Secretario(String nome, String cpf, String email, double salarioBase) {
        super(nome, cpf, email, salarioBase, 0.0);
    }

    @Override
    public double calcSalario() {
        return salarioBase; // sem comissão
    }
}
