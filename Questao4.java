// Questão 4 – Polimorfismo
// Cria o método apresentar() em Pessoa e o sobrescreve em Aluno e Professor.
// Demonstra o polimorfismo ao chamar o mesmo método em diferentes tipos de objetos.

class PessoaPolimorfismo {
    protected String nome;

    public PessoaPolimorfismo(String nome) {
        this.nome = nome;
    }

    // Método a ser sobrescrito
    public String apresentar() {
        return "Olá, meu nome é " + nome + ".";
    }
}

class AlunoPolimorfismo extends PessoaPolimorfismo {
    private String curso;
    private String matricula; 

    public AlunoPolimorfismo(String nome, String matricula, String curso) {
        super(nome);
        this.matricula = matricula;
        this.curso = curso;
    }
    
    // Sobrescrita (@Override)
    @Override
    public String apresentar() {
        return String.format("Olá! Sou o aluno %s, curso %s e minha matrícula é %s.", nome, curso, matricula);
    }
}

class ProfessorPolimorfismo extends PessoaPolimorfismo {
    private String disciplina;

    public ProfessorPolimorfismo(String nome, String disciplina) {
        super(nome);
        this.disciplina = disciplina;
    }

    // Sobrescrita (@Override)
    @Override
    public String apresentar() {
        return String.format("Olá! Sou o professor %s e leciono a disciplina de %s.", nome, disciplina);
    }
}

public class Questao4 {
    public static void main(String[] args) {
        // Instanciação dos objetos
        // Note que o tipo de referência é PessoaPolimorfismo, mas o objeto é Aluno/Professor.
        PessoaPolimorfismo alunoPrincipal = new AlunoPolimorfismo("Bárbara T. Oliveira", "2025001", "Desenvolvimento de Sistemas");
        PessoaPolimorfismo professorPrincipal = new ProfessorPolimorfismo("Edmar Senee", "Programação Orientada a Objetos");
        PessoaPolimorfismo aluno2 = new AlunoPolimorfismo("Thainara Oliveira", "2025002", "Análise de Sistemas");

        System.out.println("=== QUESTÃO 4 - POLIMORFISMO ===");
        
        // Chamada do método apresentar() para diferentes objetos
        // O método correto é invocado em tempo de execução.
        System.out.println("Apresentação do Aluno Principal:");
        System.out.println(alunoPrincipal.apresentar());

        System.out.println("\nApresentação do Aluno Adicional:");
        System.out.println(aluno2.apresentar());
        
        System.out.println("\nApresentação do Professor Principal:");
        System.out.println(professorPrincipal.apresentar());
    }
}