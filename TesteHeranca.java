public class TesteHeranca {

    public static void main(String[] args) {

        // 1. Instância de Pessoa
        Pessoa p = new Pessoa("João da Silva", "111.222.333-44", 30);

        // 2. Instância de Funcionario
        Funcionario f = new Funcionario("Marcos Pereira", "555.666.777-88", 40, 3500.00, "Analista");

        // 3. Instância de Gerente
        Gerente g = new Gerente("Ana Souza", "999.888.777-66", 45, 8000.00, "Gerente de TI", "Tecnologia");

        // ----- Exibir Dados -----

        System.out.println("=== Dados da Pessoa ===");
        p.exibirDadosBasicos();

        System.out.println("\n=== Dados do Funcionário ===");
        f.exibirDadosBasicos();
        System.out.println("Salário Anual: " + f.calcularSalarioAnual());

        System.out.println("\n=== Dados do Gerente ===");
        g.exibirDadosBasicos();  // chama a versão sobrescrita
        System.out.println("Salário Anual: " + g.calcularSalarioAnual());
    }
}
