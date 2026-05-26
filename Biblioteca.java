import java.util.ArrayList;
import java.util.Scanner;

public class Biblioteca {

    // - - - Organizando os ArrayLists
    static ArrayList<String> titulos = new ArrayList<>();
    static ArrayList<String> autores = new ArrayList<>();
    static ArrayList<Boolean> emprestados = new ArrayList<>();
    static ArrayList<String> locatarios = new ArrayList<>();
    static ArrayList<Integer> prazos = new ArrayList<>();

    // - - - Formatação das listas.
    public static void imprimirLivro(int i, String statusLivro) {
        System.out.println("[" + i + "] Título: " + titulos.get(i) + " | Autor: " + autores.get(i) + " | Status: " + statusLivro);
    }

// - - - - - ADICIONAR LIVROS
    public static void adicionarLivros() {

        Scanner scanner = new Scanner(System.in);
        String titulo;
        String autor;
        System.out.println("\n- - - -> ADICIONAR NOVO LIVRO: \n");
        System.out.println("Digite o título do livro:");
        titulo = scanner.nextLine();

        System.out.println("Digite o autor do livro:");
        autor = scanner.nextLine();

        // - - - Validação
        if (titulo.isEmpty() || autor.isEmpty()) {
            System.out.println("Erro: preencha todos os campos obrigatórios!");
            return;
        }

        // - - - Guardando nos ArrayLists
        titulos.add(titulo);
        autores.add(autor);
        emprestados.add(false);
        locatarios.add("Ninguém");
        prazos.add(0);

        System.out.println("Livro cadastrado com sucesso!");
    }


// - - - - - PESQUISAR POR TÍTULO
    public static void pesquisarPorTitulo() {

        Scanner scanner = new Scanner(System.in);
        String tituloBusca;
        boolean encontrado;

        System.out.println("\n- - - -> PESQUISAR POR TÍTULO: \n");
        System.out.println("Digite o título do livro:");
        tituloBusca = scanner.nextLine();

        encontrado = false;

        // - - - Percorre os títulos, procurando o solicitado
        for (int i = 0; i < titulos.size(); i++) {

            if (titulos.get(i).equalsIgnoreCase(tituloBusca)) {

                encontrado = true;
                String statusLivro;

                if (emprestados.get(i)) {
                    statusLivro = "Emprestado para: " + locatarios.get(i);
                } else {
                    statusLivro = "Disponível";
                }

                System.out.println("\n-  -  -  - LIVRO ENCONTRADO -  -  -  -");
                System.out.println("ID: " + i);
                System.out.println("Título: " + titulos.get(i));
                System.out.println("Autor: " + autores.get(i));
                System.out.println("Status: " + statusLivro);
            }
        }

        if (!encontrado) {
            System.out.println("Livro não encontrado.");
        }
    }


// - - - - - REALIZAR EMPRÉSTIMO
    public static void realizarEmprestimo() {

        Scanner scanner = new Scanner(System.in);
        String tituloBusca;
        String nomeLocatario;

        System.out.println("\n- - - -> REALIZAR EMPRÉSTIMO: \n");
        System.out.println("Digite o título do livro:");
        tituloBusca = scanner.nextLine();

        System.out.println("Digite o nome do locatário:");
        nomeLocatario = scanner.nextLine();

        // - - - Busca o índice do livro pelo título
        int indiceLivro = -1;

        for (int i = 0; i < titulos.size(); i++) {
            if (titulos.get(i).equalsIgnoreCase(tituloBusca)) {
                indiceLivro = i;
                break;
            }
        }

        // - - - Validando a existência do livro
        if (indiceLivro == -1) {
            System.out.println("Operação falhou: livro não encontrado.");
            return;
        }

        // - - - Validando a disponibilidade do livro
        if (emprestados.get(indiceLivro)) {
            System.out.println("Operação falhou: livro já está emprestado para " + locatarios.get(indiceLivro) + ".");
            return;
        }

        // - - - Validando o limite de 3 livros por locatário
        int contadorEmprestimosUsuario = 0;

        for (int i = 0; i < titulos.size(); i++) {
            if (locatarios.get(i) != null && locatarios.get(i).equalsIgnoreCase(nomeLocatario) && emprestados.get(i)) {
                contadorEmprestimosUsuario++;
            }
        }

        if (contadorEmprestimosUsuario >= 3) {
            System.out.println("Operação falhou: usuário atingiu o limite de 3 livros.");
            return;
        }

        // - - - Efetivação do empréstimo
        emprestados.set(indiceLivro, true);
        locatarios.set(indiceLivro, nomeLocatario);
        prazos.set(indiceLivro, 7);

        System.out.println("Empréstimo realizado com sucesso para " + nomeLocatario + "!");
        System.out.println("Prazo de devolução: " + prazos.get(indiceLivro) + " dias.");
    }


// - - - - - REALIZAR DEVOLUÇÃO
    public static void realizarDevolucao() {

        Scanner scanner = new Scanner(System.in);
        String tituloBusca;

        System.out.println("\n- - - -> REALIZAR DEVOLUÇÃO: \n");
        System.out.println("Digite o título do livro a ser devolvido:");
        tituloBusca = scanner.nextLine();

        // - - - Busca o índice do livro pelo título
        int indiceLivro = -1;

        for (int i = 0; i < titulos.size() && indiceLivro == -1; i++) {
            if (titulos.get(i).equalsIgnoreCase(tituloBusca)) {
                indiceLivro = i;
            }
        }

        if (indiceLivro == -1) {
            System.out.println("Operação falhou: livro não encontrado.");
            return;
        }

        if (!emprestados.get(indiceLivro)) {
            System.out.println("Operação falhou: livro não está emprestado.");
            return;
        }

        // - - - Cálculo de multa
        System.out.println("Quantos dias se passaram desde o empréstimo?");
        int diasInformados = scanner.nextInt();
        scanner.nextLine();

        if (diasInformados > prazos.get(indiceLivro)) {
            double multa = (diasInformados - prazos.get(indiceLivro)) * 2.00;
            System.out.printf("Multa por atraso: R$ %.2f%n", multa);
        }

        // - - - Atualização dos dados
        emprestados.set(indiceLivro, false);
        locatarios.set(indiceLivro, "Ninguém");
        prazos.set(indiceLivro, 0);

        System.out.println("Livro devolvido com sucesso!");
    }


    // - - - - - LISTAR LIVROS
    public static void listarLivros() {

        Scanner scanner = new Scanner(System.in);

        // - - - Se não houver livros cadastrados, encerra o método
        if (titulos.isEmpty()) {
            System.out.println("Nenhum livro cadastrado!");
            return;
        }

        // - - - Exibe o sub-menu de opções de listagem
        System.out.println("\n-  -  -  - LISTAGEM DE LIVROS -  -  -  -");
        System.out.println("1- Todos");
        System.out.println("2- Disponíveis");
        System.out.println("3- Por Autor");
        System.out.println("-  -  -  -  -  -  -  -  -  -  -  -  -  -\n");

        System.out.print("Escolha uma opção: ");
        int opcao = scanner.nextInt();
        scanner.nextLine();

        // - - - Valida se a opção é correspondente
        if (opcao < 1 || opcao > 3) {
            System.out.println("Opção inválida!");
            return;
        }

        String autorBusca = "";
        boolean autorEncontrado = false;

        // - - - Se a opção for "Por Autor", pede o nome e verifica se existe
        if (opcao == 3) {
            System.out.println("Digite o nome do autor:");
            autorBusca = scanner.nextLine();

            // - - - Percorre os autores procurando o nome digitado
            for (int i = 0; i < titulos.size(); i++) {
                if (autores.get(i).equalsIgnoreCase(autorBusca)) {
                    autorEncontrado = true;
                    break;
                }
            }

            if (!autorEncontrado) {
                System.out.println("Autor não encontrado.");
                return;
            }
        }

        System.out.println("\n                        LISTAGEM DE LIVROS");
        System.out.println("===================================================================");

        // - - - Percorre todos os livros cadastrados
        for (int i = 0; i < titulos.size(); i++) {

            // - - - Define o status do livro
            String statusLivro;
            if (emprestados.get(i)) {
                statusLivro = "Emprestado para: " + locatarios.get(i);
            } else {
                statusLivro = "Disponível";
            }

            // - - - Para Todos os Livros
            if (opcao == 1) {
                imprimirLivro(i, statusLivro);

                // - - - Para os Disponíveis
            } else if (opcao == 2) {
                if (!emprestados.get(i)) {
                    imprimirLivro(i, statusLivro);
                }

                // - - - Para a pesquisa por Autor
            } else {
                if (autores.get(i).equalsIgnoreCase(autorBusca)) {
                    imprimirLivro(i, statusLivro);
                }
            }
        }
    }


// - - - - - EXCLUIR POR TÍTULO
    public static void excluirLivros() {

        Scanner scanner = new Scanner(System.in);
        String tituloBusca;

        System.out.println("\n- - - -> EXCLUIR LIVRO: \n");
        System.out.println("Digite o título do livro que deseja excluir:");
        tituloBusca = scanner.nextLine();

        // - - - Confere se o livro está esprestado antes de excluí-lo
        for (int i = 0; i < titulos.size(); i++) {

            if (titulos.get(i).equalsIgnoreCase(tituloBusca)) {

                if (emprestados.get(i)) {
                    System.out.println("Operação falhou: livro emprestado.");
                    return;
                }

                // - - - Remove o índice em todos os ArrayLists
                titulos.remove(i);
                autores.remove(i);
                emprestados.remove(i);
                locatarios.remove(i);
                prazos.remove(i);

                System.out.println("Livro excluído com sucesso!");
                return;
            }
        }

        System.out.println("Operação falhou: título não encontrado.");
    }
}