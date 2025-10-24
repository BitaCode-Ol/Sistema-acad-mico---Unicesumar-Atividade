// Questão 5 – Interface
// Cria a interface Avaliado com avaliarDesempenho().
// Aluno implementa a interface e o método é invocado.

// 1. Criação da Interface Avaliado
interface Avaliado {
    String avaliarDesempenho();
}

// Classe base (necessária para Aluno)
class PessoaInterface {
    protected String nome;
    public PessoaInterface(String nome) {
        this.nome = nome;
    }
    public String getNome() {
        return nome;
    }
}

// 2. Aluno herda de Pessoa e implementa a Interface Avaliado
class AlunoInterface extends PessoaInterface implements Avaliado {
    private String matricula;
    private String curso;

    public AlunoInterface(String nome, String matricula, String curso) {
        super(nome);
        this.matricula = matricula;
        this.curso = curso;
    }

    // 3. Implementação do método da interface (requisito obrigatório)
    @Override
    public String avaliarDesempenho() {
        // Mensagem personalizada conforme o requisito
        return "Aluno " + nome + " obteve ótimo desempenho!";
    }
}

public class Questao5 {
    public static void main(String[] args) {
        // Objeto Aluno principal
        AlunoInterface meuAluno = new AlunoInterface("Bárbara T. Oliveira", "2025001", "Desenvolvimento de Sistemas");
        
        // Objeto Aluno adicional
        AlunoInterface aluno2 = new AlunoInterface("Otávio Magalhães", "2025003", "Gestão de TI");

        System.out.println("=== QUESTÃO 5 - INTERFACE ===");
        
        // Invocação do método da interface para o aluno principal
        System.out.println("Avaliação do Aluno Principal:");
        System.out.println(meuAluno.avaliarDesempenho());
        
        // Invocação do método para o aluno adicional
        System.out.println("\nAvaliação do Aluno Adicional:");
        System.out.println(aluno2.avaliarDesempenho());
    }
}