public class Pessoa {

    // Atributos protegidos (visíveis apenas na classe e subclasses)
    protected String nome;
    protected String cpf;
    protected int idade;

    // Construtor
    public Pessoa(String nome, String cpf, int idade) {
        this.nome = nome;
        this.cpf = cpf;
        this.idade = idade;
    }

    // Método que exibe os dados básicos
    public void exibirDadosBasicos() {
        System.out.println("Nome: " + nome);
        System.out.println("CPF: " + cpf);
        System.out.println("Idade: " + idade);
    }
}
