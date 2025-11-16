public class Funcionario extends Pessoa {

    private double salario;
    private String cargo;

    // Construtor usando super()
    public Funcionario(String nome, String cpf, int idade, double salario, String cargo) {
        super(nome, cpf, idade);  // chama o construtor da classe Pessoa
        this.salario = salario;
        this.cargo = cargo;
    }

    // Método que calcula o salário anual
    public double calcularSalarioAnual() {
        return salario * 12;
    }

    public String getCargo() {
        return cargo;
    }
}

