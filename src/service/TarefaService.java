package service;

import exception.DescricaoInvalidaException;
import exception.TarefaNaoEncontradaException;
import model.Prioridade;
import model.Tarefa;
import repository.TarefaRepository;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class TarefaService {

    private final TarefaRepository tarefaRepository;

    public TarefaService(TarefaRepository tarefaRepository) {
        this.tarefaRepository = tarefaRepository;
    }

    public Tarefa adicionarTarefa(String descricao, Prioridade prioridade) throws DescricaoInvalidaException {
        int id = tarefaRepository.gerarProximoId();
        Tarefa tarefa = new Tarefa(id, descricao, prioridade);
        tarefaRepository.salvar(tarefa);
        return tarefa;
    }

    public void concluirTarefa(int id) throws TarefaNaoEncontradaException {
        Tarefa tarefa = tarefaRepository.buscarPorId(id);
        tarefa.concluir();
    }

    public void atualizarDescricao(int id, String novaDescricao)
            throws TarefaNaoEncontradaException, DescricaoInvalidaException {
        Tarefa tarefa = tarefaRepository.buscarPorId(id);
        tarefa.atualizarDescricao(novaDescricao);
    }

    public void atualizarPrioridade(int id, Prioridade novaPrioridade) throws TarefaNaoEncontradaException {
        Tarefa tarefa = tarefaRepository.buscarPorId(id);
        tarefa.atualizarPrioridade(novaPrioridade);
    }

    public void excluirTarefa(int id) throws TarefaNaoEncontradaException {
        tarefaRepository.remover(id);
    }

    public List<Tarefa> listarTodas() {
        return tarefaRepository.listarTodas().values()
                .stream()
                .sorted(Comparator.comparingInt(Tarefa::getId))
                .collect(Collectors.toList());
    }

    public List<Tarefa> listarPendentes() {
        return tarefaRepository.listarTodas().values()
                .stream()
                .filter(Tarefa::isPendente)
                .sorted(Comparator.comparing(Tarefa::getPrioridade).reversed())
                .collect(Collectors.toList());
    }
}