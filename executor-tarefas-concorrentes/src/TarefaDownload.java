import java.util.Objects;

public class TarefaDownload implements Runnable {
    private final String arquivo;
    private final long duracaoMs;

    public TarefaDownload(String arquivo) {
        this(arquivo, 1000L);
    }

    public TarefaDownload(String arquivo, long duracaoMs) {
        this.arquivo = Objects.requireNonNull(arquivo, "O nome do arquivo não pode ser nulo");
        if (duracaoMs < 0) {
            throw new IllegalArgumentException("A duração não pode ser negativa.");
        }
        this.duracaoMs = duracaoMs;
    }

    @Override
    public void run() {
        String nomeThread = Thread.currentThread().getName();
        System.out.println("Iniciando download de " + arquivo + " [" + nomeThread + "]");
        try {
            Thread.sleep(duracaoMs);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Download cancelado: " + arquivo + " [" + nomeThread + "]");
            return;
        }
        System.out.println("Concluído: " + arquivo + " [" + nomeThread + "]");
    }
}
