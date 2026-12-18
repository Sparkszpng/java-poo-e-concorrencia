import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno("Ana Clara", "202601");
        Aluno aluno2 = new Aluno("Lucas Mendes", "202602");
        Aluno aluno3 = new Aluno("Mariana Costa", "202603");
        Aluno aluno4 = new Aluno("Rafael Lima", "202604");

        Professor prof1 = new Professor("Carlos Eduardo", "100251");
        Professor prof2 = new Professor("Fernanda Rocha", "100302");

        // Demonstração de polimorfismo via classe abstrata Pessoa
        System.out.println("=== APRESENTAÇÃO DOS INTEGRANTES ===");
        List<Pessoa> pessoas = Arrays.asList(prof1, prof2, aluno1, aluno2);
        for (Pessoa pessoa : pessoas) {
            pessoa.apresentar();
        }

        Turma turma = new Turma("ADS-2026-1");
        turma.adicionarAluno(aluno1);
        turma.adicionarAluno(aluno2);
        turma.adicionarAluno(aluno3);
        turma.adicionarAluno(aluno4);

        System.out.println("\n=== LISTA DE ALUNOS DA TURMA " + turma.getCodigo() + " ===");
        turma.imprimirListaAlunos();

        Disciplina bancoDeDados = new Disciplina("Banco de Dados", "BD-068", "24M12");
        Disciplina progJava = new Disciplina("Programação Orientada a Objetos", "POO-075", "35T34");

        bancoDeDados.adicionarProfessor(prof1);
        bancoDeDados.adicionarAluno(aluno1);
        bancoDeDados.adicionarAluno(aluno4);

        progJava.adicionarProfessor(prof2);
        progJava.adicionarAluno(aluno2);
        progJava.adicionarAluno(aluno3);

        System.out.println("\n=== DISCIPLINAS, HORÁRIOS E MATRÍCULAS ===");
        exibirResumoDisciplina(bancoDeDados);
        System.out.println();
        exibirResumoDisciplina(progJava);
    }

    private static void exibirResumoDisciplina(Disciplina disciplina) {
        System.out.println("--- " + disciplina.getNomeDisciplina()
                + " (Cód: " + disciplina.getCodDisciplina()
                + ") | Horário: " + disciplina.getHorario() + " ---");
        disciplina.imprimirProfessores();
        disciplina.imprimirAlunosMatriculados();
    }
}
