package attComand;

import java.util.*;

public class PainelControle {
    private Stack<Command> historico = new Stack<>();
    private Queue<Command> fila = new LinkedList<>();

    public void executarComando(Command command) {
        command.execute();
        historico.push(command);
    }

    public void desfazerUltimoComando() {
        if (!historico.isEmpty()) {
            Command command = historico.pop();
            System.out.println("\nDesfazendo último comando...");
            command.undo();
        }
    }

    public void adicionarNaFila(Command command) {
        fila.add(command);
        System.out.println("Comando adicionado na fila.");
    }

    public void processarFila() {
        System.out.println("\nProcessando fila...");
        while (!fila.isEmpty()) {
            Command command = fila.poll();
            command.execute();
            historico.push(command);
        }
    }
}
