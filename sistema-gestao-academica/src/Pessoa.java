import java.util.Objects;

public abstract class Pessoa {
    private final String nome;
    private final String matricula;

    public Pessoa(String nome, String matricula) {
        this.nome = Objects.requireNonNull(nome, "Nome não pode ser nulo");
        this.matricula = Objects.requireNonNull(matricula, "Matrícula não pode ser nula");
    }

    public String getNome() {
        return nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public abstract void apresentar();
}
