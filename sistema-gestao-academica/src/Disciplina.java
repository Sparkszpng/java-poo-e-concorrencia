import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Disciplina {
    private final String nomeDisciplina;
    private final String codDisciplina;
    private final String horario;
    private final List<Professor> listaProfessores;
    private final List<Aluno> alunosMatriculados;

    public Disciplina(String nomeDisciplina, String codDisciplina, String horario) {
        this.nomeDisciplina = Objects.requireNonNull(nomeDisciplina, "Nome da disciplina não pode ser nulo");
        this.codDisciplina = Objects.requireNonNull(codDisciplina, "Código da disciplina não pode ser nulo");
        this.horario = Objects.requireNonNull(horario, "Horário não pode ser nulo");
        this.listaProfessores = new ArrayList<>();
        this.alunosMatriculados = new ArrayList<>();
    }

    public void adicionarProfessor(Professor professor) {
        listaProfessores.add(Objects.requireNonNull(professor, "Professor não pode ser nulo"));
    }

    public void adicionarAluno(Aluno aluno) {
        alunosMatriculados.add(Objects.requireNonNull(aluno, "Aluno não pode ser nulo"));
    }

    public List<Professor> getProfessores() {
        return Collections.unmodifiableList(listaProfessores);
    }

    public List<Aluno> getAlunosMatriculados() {
        return Collections.unmodifiableList(alunosMatriculados);
    }

    public void imprimirProfessores() {
        System.out.println("Professores:");
        for (Professor professor : listaProfessores) {
            System.out.println("- " + professor.getNome() + " (Matrícula: " + professor.getMatricula() + ")");
        }
    }

    public void imprimirAlunosMatriculados() {
        System.out.println("Alunos matriculados:");
        for (Aluno aluno : alunosMatriculados) {
            System.out.println("- " + aluno.getNome() + " (Matrícula: " + aluno.getMatricula() + ")");
        }
    }

    public String getNomeDisciplina() {
        return nomeDisciplina;
    }

    public String getCodDisciplina() {
        return codDisciplina;
    }

    public String getHorario() {
        return horario;
    }
}
