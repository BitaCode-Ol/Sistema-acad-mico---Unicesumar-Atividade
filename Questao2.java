// Questão 2 – Encapsulamento
// Modifica Aluno para atributos privados e adiciona getters/setters.
// Usa setter para alterar o nome e getter para exibir.

class AlunoEncapsulado {
    // Atributos privados
    private String nome;
    private String matricula;

    // Construtor
    public AlunoEncapsulado(String nome, String matricula) {
        this.nome = nome;
        this.matricula = matricula;
    }

    // Getters para acessar
    public String getNome() {
        return nome;
    }

    public String getMatricula() {
        return matricula;
    }

    // Setters para alterar
    public void setNome(String novoNome) {
        this.nome = novoNome;
    }

    // Setter de matrícula (mantido para flexibilidade, embora a matrícula seja constante)
    public void setMatricula(String novaMatricula) {
        this.matricula = novaMatricula;
    }
}

public class Questao2 {
    public static void main(String[] args) {
        // Cria o objeto com seus dados
        AlunoEncapsulado meuAluno = new AlunoEncapsulado("Bárbara Thauanny", "2025001");
        
        // Cria um aluno fictício
        AlunoEncapsulado alunoFicticio = new AlunoEncapsulado("Otávio Magalhães", "2025003");

        System.out.println("=== QUESTÃO 2 - ENCAPSULAMENTO ===");
        System.out.println("Nome Inicial (Getter): " + meuAluno.getNome());

        // Altera o nome do aluno principal usando o setter (requisito)
        meuAluno.setNome("Bárbara T. Oliveira");
        
        // Exibe o nome alterado usando o getter (requisito)
        System.out.println("Nome Alterado (Setter/Getter): " + meuAluno.getNome());
        
        System.out.println("\nTeste no Aluno Fictício:");
        System.out.println("Matrícula Inicial: " + alunoFicticio.getMatricula());
        alunoFicticio.setMatricula("2025999");
        System.out.println("Matrícula Alterada: " + alunoFicticio.getMatricula());
    }
}