public class Main {
    public static void main(String[] args) throws InterruptedException {
        ExecutorDeTarefa exec1 = new ExecutorDeTarefa(new TarefaDownload("relatorio.pdf", 1200), "worker-1");
        ExecutorDeTarefa exec2 = new ExecutorDeTarefa(new TarefaDownload("dados.csv", 800), "worker-2");
        ExecutorDeTarefa exec3 = new ExecutorDeTarefa(new TarefaDownload("backup.zip", 1500), "worker-3");

        exec1.iniciar();
        exec2.iniciar();
        exec3.iniciar();

        exec1.aguardarConclusao();
        exec2.aguardarConclusao();
        exec3.aguardarConclusao();

        System.out.println("Todas as tarefas finalizaram.");
    }
}
