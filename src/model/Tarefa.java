package model;

import exception.DescricaoInvalidaException;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Tarefa {

    private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final int id;
    private String descricao;
    private Prioridade prioridade;
    private StatusTarefa status;
    private final LocalDateTime dataCriacao;
    private LocalDateTime dataConclusao;

    public Tarefa(int id, String descricao, Prioridade prioridade) throws DescricaoInvalidaException {
        validarDescricao(descricao);
        this.id = id;
        this.descricao = descricao.trim();
        this.prioridade = prioridade != null ? prioridade : Prioridade.MEDIA;
        this.status = StatusTarefa.PENDENTE;
        this.dataCriacao = LocalDateTime.now();
        this.dataConclusao = null;
    }

    public void concluir() {
        this.status = StatusTarefa.CONCLUIDA;
        this.dataConclusao = LocalDateTime.now();
    }

    public void atualizarDescricao(String novaDescricao) throws DescricaoInvalidaException {
        validarDescricao(novaDescricao);
        this.descricao = novaDescricao.trim();
    }

    public void atualizarPrioridade(Prioridade novaPrioridade) {
        this.prioridade = novaPrioridade != null ? novaPrioridade : this.prioridade;
    }

    private void validarDescricao(String descricao) throws DescricaoInvalidaException {
        if (descricao == null || descricao.isBlank()) {
            throw new DescricaoInvalidaException("A descrição da tarefa não pode ser vazia.");
        }
    }

    public int getId() {
        return id;
    }

    public String getDescricao() {
        return descricao;
    }

    public Prioridade getPrioridade() {
        return prioridade;
    }

    public StatusTarefa getStatus() {
        return status;
    }

    public boolean isPendente() {
        return status == StatusTarefa.PENDENTE;
    }

    @Override
    public String toString() {
        String base = String.format("[%d] %-8s | %-6s | %s",
                id, status.getDescricao(), prioridade.getDescricao(), descricao);

        String rodape = status == StatusTarefa.CONCLUIDA
                ? String.format(" | Criada: %s | Concluída: %s", dataCriacao.format(FORMATO_DATA), dataConclusao.format(FORMATO_DATA))
                : String.format(" | Criada: %s", dataCriacao.format(FORMATO_DATA));

        return base + rodape;
    }
}