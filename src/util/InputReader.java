package util;

import model.Prioridade;

import java.util.Scanner;

public class InputReader {

    private final Scanner scanner;

    public InputReader(Scanner scanner) {
        this.scanner = scanner;
    }

    public String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine().trim();
    }

    public int lerOpcaoInt(String mensagem, int min, int max) {
        while (true) {
            System.out.print(mensagem);
            try {
                int opcao = Integer.parseInt(scanner.nextLine().trim());
                if (opcao < min || opcao > max) {
                    System.out.printf("Digite um número entre %d e %d.%n", min, max);
                    continue;
                }
                return opcao;
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida! Digite apenas números.");
            }
        }
    }

    public int lerId(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("ID inválido! Digite apenas números.");
            }
        }
    }

    public Prioridade lerPrioridade() {
        System.out.println("Prioridade: 1 - Baixa | 2 - Média | 3 - Alta");
        int opcao = lerOpcaoInt("Escolha: ", 1, 3);
        switch (opcao) {
            case 1:
                return Prioridade.BAIXA;
            case 3:
                return Prioridade.ALTA;
            default:
                return Prioridade.MEDIA;
        }
    }
}