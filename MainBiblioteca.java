import java.util.Scanner;
import java.util.InputMismatchException;

public class MainBiblioteca {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int opcao;

        System.out.println("\n========================================");
        System.out.println("               BIBLIOTECA               ");
        System.out.println("========================================\n");

        do {
            System.out.println("\n-  -  -  -  -  - MENU  -  -  -  -  -  -");
            System.out.println("1- Adicionar Novo Livro");
            System.out.println("2- Pesquisar Livros por Título");
            System.out.println("3- Realizar Empréstimo ");
            System.out.println("4- Realizar Devolução");
            System.out.println("5- Listar Livros");
            System.out.println("6- Excluir Livro");
            System.out.println("7- Sair do Sistema");
            System.out.println("-  -  -  -  -  -  -  -  -  -  -  -  -  -\n");

            System.out.print("Qual operação deseja fazer? ");

            try {
                opcao = scanner.nextInt();
                scanner.nextLine();

                switch (opcao) {

                    case 1:
                        Biblioteca.adicionarLivros();
                        break;

                    case 2:
                        Biblioteca.pesquisarPorTitulo();
                        break;

                    case 3:
                        Biblioteca.realizarEmprestimo();
                        break;

                    case 4:
                        Biblioteca.realizarDevolucao();
                        break;

                    case 5:
                        Biblioteca.listarLivros();
                        break;

                    case 6:
                        Biblioteca.excluirLivros();
                        break;

                    case 7:
                        System.out.println("Saindo do sistema...");
                        break;

                    default:
                        System.out.println("Escolha somente entre as opções do menu!");
                }

            } catch (InputMismatchException e) {

                System.out.println("Digite uma opção válida!");
                scanner.nextLine();

                opcao = 0;
            }

        } while (opcao != 7);

        scanner.close();
    }
}