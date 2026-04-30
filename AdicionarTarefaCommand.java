package attComand;

public class AdicionarTarefaCommand implements Command {
    private GerenciadorTarefas gerenciador;
    private String descricao;

    public AdicionarTarefaCommand(GerenciadorTarefas gerenciador, String descricao) {
        this.gerenciador = gerenciador;
        this.descricao = descricao;
    }

    @Override
    public void execute() {
        gerenciador.adicionarTarefa(descricao);
    }

    @Override
    public void undo() {
        gerenciador.removerUltimaTarefa();
    }
}
