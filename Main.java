package attComand;

public class Main {
	public static void main(String[] args) {

		GerenciadorTarefas gerenciador = new GerenciadorTarefas();
		PainelControle painel = new PainelControle();

		// Etapa 1 — execução imediata

		painel.executarComando(new AdicionarTarefaCommand(gerenciador, "Estudar Command"));
		painel.executarComando(new AdicionarTarefaCommand(gerenciador, "Implementar exercício"));
		painel.executarComando(new ConcluirTarefaCommand(gerenciador, "Estudar Command"));

		// Etapa 2 — desfazer

		painel.desfazerUltimoComando();

		// Etapa 3 — fila

		painel.adicionarNaFila(new AdicionarTarefaCommand(gerenciador, "Revisar Observer"));
		painel.adicionarNaFila(new AdicionarTarefaCommand(gerenciador, "Estudar Chain of Responsibility"));
		painel.adicionarNaFila(new ConcluirTarefaCommand(gerenciador, "Implementar exercício"));

		painel.processarFila();

		// Etapa 4 — exibição final

		gerenciador.listarTarefas();
	}
}
