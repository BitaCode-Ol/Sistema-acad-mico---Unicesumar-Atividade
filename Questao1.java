// Questão 1 – Classe e Objeto
// Cria a classe Aluno com atributos nome e matrícula.
// Cria um objeto Aluno e exibe os dados.

class Aluno {
    // Atributos públicos, conforme o requisito da Questão 1.
    String nome;
    String matricula;

    // Construtor para inicializar os objetos.
    public Aluno(String nome, String matricula) {
        this.nome = nome;
        this.matricula = matricula;
    }
}

public class Questao1 {
    public static void main(String[] args) {
        // Crie o objeto Aluno com seus próprios dados (requisito obrigatório)
        Aluno meuAluno = new Aluno("Bárbara Thauanny", "2025001");
        
        // Aluno adicional para demonstração
        Aluno alunoFicticio = new Aluno("Thainara Oliveira", "2025002");

        System.out.println("=== QUESTÃO 1 - CLASSE E OBJETO ===");
        System.out.println("DADOS DO ALUNO PRINCIPAL:");
        System.out.println("Nome: " + meuAluno.nome);
        System.out.println("Matrícula: " + meuAluno.matricula);

        System.out.println("\nDADOS DO ALUNO FICTÍCIO:");
        System.out.println("Nome: " + alunoFicticio.nome);
        System.out.println("Matrícula: " + alunoFicticio.matricula);
    }
}