public class Aluno extends Pessoa {

    public Aluno(String nome, String matricula) {
        super(nome, matricula);
    }

    @Override
    public void apresentar() {
        System.out.println("Olá, sou o(a) aluno(a) " + getNome() + " (Matrícula: " + getMatricula() + ")");
    }
}
