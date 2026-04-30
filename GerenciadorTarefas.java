package attComand;

import java.util.ArrayList;
import java.util.List;

public class GerenciadorTarefas {
    private List<Tarefa> tarefas = new ArrayList<>();

    public void adicionarTarefa(String descricao) {
        tarefas.add(new Tarefa(descricao));
        System.out.println("Tarefa adicionada: " + descricao);
    }

    public Tarefa removerUltimaTarefa() {
        if (tarefas.isEmpty()) return null;
        Tarefa removida = tarefas.remove(tarefas.size() - 1);
        System.out.println("Tarefa removida: " + removida.getDescricao());
        return removida;
    }

    public void restaurarTarefa(Tarefa tarefa) {
        if (tarefa != null) {
            tarefas.add(tarefa);
            System.out.println("Tarefa restaurada: " + tarefa.getDescricao());
        }
    }

    public Tarefa buscarPorDescricao(String descricao) {
        for (Tarefa t : tarefas) {
            if (t.getDescricao().equals(descricao)) {
                return t;
            }
        }
        return null;
    }

    public void concluirTarefa(String descricao) {
        Tarefa t = buscarPorDescricao(descricao);
        if (t != null) {
            t.setConcluida(true);
            System.out.println("Tarefa concluída: " + descricao);
        }
    }

    public void desfazerConclusao(Tarefa tarefa) {
        if (tarefa != null) {
            tarefa.setConcluida(false);
            System.out.println("Tarefa voltou para pendente: " + tarefa.getDescricao());
        }
    }

    public void listarTarefas() {
        System.out.println("\nLista de tarefas:");
        for (Tarefa t : tarefas) {
            System.out.println("- " + t);
        }
    }
}
