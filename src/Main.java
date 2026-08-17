import exception.DescricaoInvalidaException;
import exception.TarefaNaoEncontradaException;
import model.Prioridade;
import model.Tarefa;
import repository.TarefaRepository;
import service.TarefaService;
import util.InputReader;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        InputReader inputReader = new InputReader(scanner);
        TarefaRepository tarefaRepository = new TarefaRepository();
        TarefaService tarefaService = new TarefaService(tarefaRepository);

        System.out.println("=== GERENCIADOR DE TAREFAS ===");

        boolean continuar = true;
        while (continuar) {
            exibirMenu();
            int opcao = inputReader.lerOpcaoInt("Escolha uma opção: ", 1, 7);

            switch (opcao) {
                case 1:
                    adicionarTarefa(inputReader, tarefaService);
                    break;
                case 2:
                    listarTarefas(tarefaService.listarTodas(), "TODAS AS TAREFAS");
                    break;
                case 3:
                    listarTarefas(tarefaService.listarPendentes(), "TAREFAS PENDENTES");
                    break;
                case 4:
                    concluirTarefa(inputReader, tarefaService);
                    break;
                case 5:
                    editarTarefa(inputReader, tarefaService);
                    break;
                case 6:
                    excluirTarefa(inputReader, tarefaService);
                    break;
                case 7:
                    continuar = false;
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        }

        System.out.println("Sistema encerrado. Até logo!");
        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("\n--- MENU ---");
        System.out.println("1 - Adicionar tarefa");
        System.out.println("2 - Listar todas as tarefas");
        System.out.println("3 - Listar tarefas pendentes");
        System.out.println("4 - Concluir tarefa");
        System.out.println("5 - Editar tarefa");
        System.out.println("6 - Excluir tarefa");
        System.out.println("7 - Sair");
    }

    private static void adicionarTarefa(InputReader inputReader, TarefaService tarefaService) {
        String descricao = inputReader.lerTexto("Descrição da tarefa: ");
        Prioridade prioridade = inputReader.lerPrioridade();

        try {
            Tarefa tarefa = tarefaService.adicionarTarefa(descricao, prioridade);
            System.out.println("Tarefa adicionada com sucesso! ID: " + tarefa.getId());
        } catch (DescricaoInvalidaException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void listarTarefas(List<Tarefa> tarefas, String titulo) {
        System.out.println("\n===== " + titulo + " =====");

        if (tarefas.isEmpty()) {
            System.out.println("Nenhuma tarefa encontrada.");
            return;
        }

        for (Tarefa tarefa : tarefas) {
            System.out.println(tarefa);
        }
    }

    private static void concluirTarefa(InputReader inputReader, TarefaService tarefaService) {
        int id = inputReader.lerId("ID da tarefa a concluir: ");

        try {
            tarefaService.concluirTarefa(id);
            System.out.println("Tarefa concluída com sucesso!");
        } catch (TarefaNaoEncontradaException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void editarTarefa(InputReader inputReader, TarefaService tarefaService) {
        int id = inputReader.lerId("ID da tarefa a editar: ");
        String novaDescricao = inputReader.lerTexto("Nova descrição (deixe em branco para não alterar): ");
        boolean alterarPrioridade = inputReader.lerTexto("Deseja alterar a prioridade? (S/N): ")
                .trim().equalsIgnoreCase("S");

        try {
            if (!novaDescricao.isBlank()) {
                tarefaService.atualizarDescricao(id, novaDescricao);
            }
            if (alterarPrioridade) {
                Prioridade novaPrioridade = inputReader.lerPrioridade();
                tarefaService.atualizarPrioridade(id, novaPrioridade);
            }
            System.out.println("Tarefa atualizada com sucesso!");
        } catch (TarefaNaoEncontradaException | DescricaoInvalidaException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void excluirTarefa(InputReader inputReader, TarefaService tarefaService) {
        int id = inputReader.lerId("ID da tarefa a excluir: ");

        try {
            tarefaService.excluirTarefa(id);
            System.out.println("Tarefa excluída com sucesso!");
        } catch (TarefaNaoEncontradaException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}