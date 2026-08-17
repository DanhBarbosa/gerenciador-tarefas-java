package repository;

import exception.TarefaNaoEncontradaException;
import model.Tarefa;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public class TarefaRepository {

    private final Map<Integer, Tarefa> tarefas = new LinkedHashMap<>();
    private final AtomicInteger proximoId = new AtomicInteger(1);

    public int gerarProximoId() {
        return proximoId.getAndIncrement();
    }

    public void salvar(Tarefa tarefa) {
        tarefas.put(tarefa.getId(), tarefa);
    }

    public Tarefa buscarPorId(int id) throws TarefaNaoEncontradaException {
        Tarefa tarefa = tarefas.get(id);
        if (tarefa == null) {
            throw new TarefaNaoEncontradaException("Tarefa não encontrada com o ID: " + id);
        }
        return tarefa;
    }

    public void remover(int id) throws TarefaNaoEncontradaException {
        if (!tarefas.containsKey(id)) {
            throw new TarefaNaoEncontradaException("Tarefa não encontrada com o ID: " + id);
        }
        tarefas.remove(id);
    }

    public Map<Integer, Tarefa> listarTodas() {
        return tarefas;
    }
}