public class Gerente extends Funcionario {

    private String departamento;

    // Construtor usando super()
    public Gerente(String nome, String cpf, int idade, double salario, String cargo, String departamento) {
        super(nome, cpf, idade, salario, cargo); // chama o construtor de Funcionario
        this.departamento = departamento;
    }

    // Sobrescrita do método exibirDadosBasicos()
    @Override
    public void exibirDadosBasicos() {
        super.exibirDadosBasicos(); // chama método da classe Pessoa
        System.out.println("Cargo: " + getCargo());
        System.out.println("Departamento: " + departamento);
    }
}
