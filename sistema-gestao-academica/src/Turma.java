import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Turma {
    private final String codigo;
    private final List<Aluno> listaAlunos;

    public Turma(String codigo) {
        this.codigo = Objects.requireNonNull(codigo, "Código da turma não pode ser nulo");
        this.listaAlunos = new ArrayList<>();
    }

    public void adicionarAluno(Aluno aluno) {
        listaAlunos.add(Objects.requireNonNull(aluno, "Aluno não pode ser nulo"));
    }

    public List<Aluno> getAlunos() {
        return Collections.unmodifiableList(listaAlunos);
    }

    public void imprimirListaAlunos() {
        for (Aluno aluno : listaAlunos) {
            System.out.println("- " + aluno.getNome() + " (Matrícula: " + aluno.getMatricula() + ")");
        }
    }

    public String getCodigo() {
        return codigo;
    }
}
