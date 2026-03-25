import java.time.LocalDate;

public class Aluno {
    private static int contador = 1;

    private int id;
    private String nome;
    private LocalDate dataNascimento;
    private Turma turma;
    private int idade;

    public Aluno(String nome, int idade, Turma turmaEscolhida) {
        this.id = contador++;
        this.nome = nome;
        this.idade = idade;
        this.turma = turmaEscolhida;
    }

    public int getId() {
        return id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                " | Nome: " + nome +
                " | Idade: " + idade +
                " | " + (turma != null ? turma : "Sem turma");
    }
}