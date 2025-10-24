// Questão 3 – Herança
// Cria Pessoa (classe base), Aluno herda de Pessoa, Professor herda de Pessoa.
// Cria objetos e exibe todos os atributos.

class Pessoa {
    // Atributo nome, protegido para acesso nas classes filhas
    protected String nome; 

    public Pessoa(String nome) {
        this.nome = nome;
    }

    // Getter para nome
    public String getNome() {
        return nome;
    }
}

// Classe Aluno herda de Pessoa e adiciona 'curso'
class AlunoHeranca extends Pessoa {
    private String curso;
    private String matricula; // Mantido para objeto de Aluno

    public AlunoHeranca(String nome, String matricula, String curso) {
        super(nome); // Chama o construtor da classe Pessoa
        this.matricula = matricula;
        this.curso = curso;
    }

    // Getters específicos de Aluno
    public String getMatricula() {
        return matricula;
    }

    public String getCurso() {
        return curso;
    }
}

// Classe Professor herda de Pessoa e adiciona 'disciplina'
class Professor extends Pessoa {
    private String disciplina;

    public Professor(String nome, String disciplina) {
        super(nome); // Chama o construtor da classe Pessoa
        this.disciplina = disciplina;
    }

    // Getter específico de Professor
    public String getDisciplina() {
        return disciplina;
    }
}

public class Questao3 {
    public static void main(String[] args) {
        // Objeto Aluno principal (requisito)
        AlunoHeranca meuAluno = new AlunoHeranca("Bárbara T. Oliveira", "2025001", "Desenvolvimento de Sistemas");
        
        // Objeto Professor (requisito)
        Professor meuProfessor = new Professor("Edmar Senee", "Programação Orientada a Objetos");
        
        // Alunos adicionais
        AlunoHeranca aluno2 = new AlunoHeranca("Thainara Oliveira", "2025002", "Análise e Desenvolvimento de Sistemas");
        AlunoHeranca aluno3 = new AlunoHeranca("Otávio Magalhães", "2025003", "Gestão de TI");

        System.out.println("=== QUESTÃO 3 - HERANÇA ===");
        
        // Exibição do Aluno principal
        System.out.println("ALUNO PRINCIPAL:");
        System.out.printf("Nome: %s | Matrícula: %s | Curso: %s%n", 
                          meuAluno.getNome(), meuAluno.getMatricula(), meuAluno.getCurso());
        
        // Exibição de Alunos adicionais
        System.out.println("\nOUTROS ALUNOS:");
        System.out.printf("Nome: %s | Curso: %s%n", aluno2.getNome(), aluno2.getCurso());
        System.out.printf("Nome: %s | Curso: %s%n", aluno3.getNome(), aluno3.getCurso());
        
        // Exibição do Professor
        System.out.println("\nPROFESSOR:");
        System.out.printf("Nome: %s | Disciplina: %s%n", 
                          meuProfessor.getNome(), meuProfessor.getDisciplina());
    }
}