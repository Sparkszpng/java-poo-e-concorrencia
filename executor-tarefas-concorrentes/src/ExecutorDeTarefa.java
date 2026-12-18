import java.util.Objects;

public class ExecutorDeTarefa {
    private final Thread thread;

    public ExecutorDeTarefa(Runnable tarefa, String nomeThread) {
        Objects.requireNonNull(tarefa, "A tarefa não pode ser nula");
        Objects.requireNonNull(nomeThread, "O nome da thread não pode ser nulo");
        this.thread = new Thread(tarefa, nomeThread);
    }

    public void iniciar() {
        thread.start();
    }

    public void aguardarConclusao() throws InterruptedException {
        thread.join();
    }

    public void interromper() {
        thread.interrupt();
    }

    public boolean estaEmExecucao() {
        return thread.isAlive();
    }
}
