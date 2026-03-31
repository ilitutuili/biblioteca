import java.util.List;
import java.util.Scanner;

public class MenuConsole {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BibliotecaController controller = new BibliotecaController();
        int opcao;

        do {
            System.out.println("\n=== SISTEMA DE GESTAO DE BIBLIOTECA ===");
            System.out.println("1. Cadastrar Livro");
            System.out.println("2. Listar Livros");
            System.out.println("3. Realizar Emprestimo");
            System.out.println("4. Devolver Livro");
            System.out.println("5. Excluir Livro");
            System.out.println("6. Listar Emprestimos");
            System.out.println("0. Sair");
            System.out.print("Escolha: ");
            opcao = Integer.parseInt(scanner.nextLine());

            switch (opcao) {
                case 1:
                    System.out.print("Titulo: ");
                    String titulo = scanner.nextLine();
                    System.out.print("Autor: ");
                    String autor = scanner.nextLine();
                    System.out.println(controller.cadastrarLivro(titulo, autor));
                    break;
                case 2:
                    List<Livro> livros = controller.listarLivros();
                    if (livros.isEmpty()) {
                        System.out.println("Nenhum livro cadastrado.");
                    } else {
                        for (Livro livro : livros) {
                            System.out.println(livro);
                        }
                    }
                    break;
                case 3:
                    System.out.print("ID do livro: ");
                    int idEmp = Integer.parseInt(scanner.nextLine());
                    System.out.print("Nome do leitor: ");
                    String leitor = scanner.nextLine();
                    System.out.println(controller.realizarEmprestimo(idEmp, leitor));
                    break;
                case 4:
                    System.out.print("ID do livro: ");
                    int idDev = Integer.parseInt(scanner.nextLine());
                    System.out.println(controller.devolverLivro(idDev));
                    break;
                case 5:
                    System.out.print("ID do livro: ");
                    int idExc = Integer.parseInt(scanner.nextLine());
                    System.out.println(controller.excluirLivro(idExc));
                    break;
                case 6:
                    List<Emprestimo> emprestimos = controller.listarEmprestimos();
                    if (emprestimos.isEmpty()) {
                        System.out.println("Nenhum emprestimo registrado.");
                    } else {
                        for (Emprestimo e : emprestimos) {
                            System.out.println(e);
                        }
                    }
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opcao invalida.");
            }
        } while (opcao != 0);

        scanner.close();
    }
}
