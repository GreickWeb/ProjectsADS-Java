package org.src;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Sistema de Biblioteca ===\n");

        System.out.print("Informe a capacidade máxima da biblioteca: ");
        int capacidade = scanner.nextInt();
        scanner.nextLine(); // limpar buffer

        Biblioteca biblioteca = new Biblioteca(capacidade);

        int opcao = 10;

        do {
            System.out.println("\n========= MENU =========");
            System.out.println("1 - Cadastrar livro");
            System.out.println("2 - Listar livros disponíveis");
            System.out.println("3 - Emprestar livro");
            System.out.println("4 - Devolver livro");
            System.out.println("5 - Exibir informações de um livro");
            System.out.println("0 - Sair");
            System.out.println("=========================");
            System.out.print("Escolha uma opção: ");

            String entrada = scanner.nextLine(); // lê como texto

            try {
                opcao = Integer.parseInt(entrada); // converte para número
            } catch (NumberFormatException e) {
                System.out.println("Opção inválida! Digite apenas números.\n");
                continue;
            }

            System.out.println();

            switch (opcao) {

                case 1:
                    System.out.print("Digite o título do livro: ");
                    String titulo = scanner.nextLine();

                    System.out.print("Digite o autor do livro: ");
                    String autor = scanner.nextLine();

                    biblioteca.cadastrarLivro(titulo, autor);
                    break;

                case 2:
                    biblioteca.listarLivros();
                    break;

                case 3:
                    System.out.print("Digite o título do livro a ser emprestado: ");
                    String tituloEmprestar = scanner.nextLine();
                    biblioteca.emprestarLivro(tituloEmprestar);
                    break;

                case 4:
                    System.out.print("Digite o título do livro a ser devolvido: ");
                    String tituloDevolver = scanner.nextLine();
                    biblioteca.devolverLivro(tituloDevolver);
                    break;

                case 5:
                    System.out.print("Digite o título do livro para ver informações: ");
                    String tituloInfo = scanner.nextLine();
                    biblioteca.exibirInformacoesLivro(tituloInfo);
                    break;

                case 0:
                    System.out.println("Encerrando o sistema... Até logo!");
                    break;

                default:
                    System.out.println("Opção inválida! Escolha uma das opções do menu.");
                    break;
            }

        } while (opcao != 0);

        System.out.println("\nPrograma finalizado.");
        scanner.close();
    }
}
