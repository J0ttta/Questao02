public class Main {
    public static void main(String[] args) {
        Funcionario f1 = new Gerente("Maria", "123.456.789-00");
        Funcionario f2 = new Programador("João", "987.654.321-00");

        System.out.println("Salário da Gerente: R$ " + f1.calcularSalario());
        System.out.println("Salário do Programador: R$ " + f2.calcularSalario());
    }
}
