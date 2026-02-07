package aula;

public class Main {
    public static void main(String[] args) {
        Secretario s = new Secretario("Ana", "111.111.111-11", "ana@example.com", 3000.0);
        Engenheiro e = new Engenheiro("Bruno", "222.222.222-22", "bruno@example.com", 7000.0, 1500.0);
        Diretor d = new Diretor("Carla", "333.333.333-33", "carla@example.com", 15000.0, 3000.0, "dir123");
        Gerente g = new Gerente("Daniel", "444.444.444-44", "daniel@example.com", 9000.0, 1000.0, "ger123");
        Cliente c = new Cliente("Elias", "555.555.555-55", "elias@example.com", "cli123");

        System.out.println(s.getDados() + " | Salario: " + s.calcSalario());
        System.out.println(e.getDados() + " | Salario: " + e.calcSalario());
        System.out.println(d.getDados() + " | Salario: " + d.calcSalario() + " | Login OK: " + d.login("dir123"));
        System.out.println(g.getDados() + " | Salario: " + g.calcSalario() + " | Login OK: " + g.login("wrong"));
        System.out.println(c.getDados() + " | Login OK: " + c.login("cli123"));
    }
}
