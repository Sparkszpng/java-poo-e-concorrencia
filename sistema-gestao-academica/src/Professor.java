public class Professor extends Pessoa {

    public Professor(String nome, String matricula) {
        super(nome, matricula);
    }

    @Override
    public void apresentar() {
        System.out.println("Olá, sou o(a) professor(a) " + getNome() + " (Matrícula: " + getMatricula() + ")");
    }
}
