import java.util.List;

public class BibliotecaController {

    private LivroBO livroBO;
    private EmprestimoBO emprestimoBO;

    public BibliotecaController() {
        LivroDAO livroDAO = new LivroMemoryDAO();
        EmprestimoDAO emprestimoDAO = new EmprestimoMemoryDAO();

        this.livroBO = new LivroBO(livroDAO, emprestimoDAO);
        this.emprestimoBO = new EmprestimoBO(livroDAO, emprestimoDAO);
    }

    public String cadastrarLivro(String titulo, String autor) {
        try {
            livroBO.cadastrarLivro(titulo, autor);
            return "Livro cadastrado com sucesso.";
        } catch (Exception e) {
            return e.getMessage();
        }
    }

    public List<Livro> listarLivros() {
        return livroBO.listarLivros();
    }

    public String realizarEmprestimo(int idLivro, String leitor) {
        try {
            emprestimoBO.realizarEmprestimo(idLivro, leitor);
            return "Emprestimo realizado com sucesso.";
        } catch (Exception e) {
            return e.getMessage();
        }
    }

    public String devolverLivro(int idLivro) {
        try {
            emprestimoBO.devolverLivro(idLivro);
            return "Livro devolvido com sucesso.";
        } catch (Exception e) {
            return e.getMessage();
        }
    }

    public String excluirLivro(int id) {
        try {
            livroBO.excluirLivro(id);
            return "Livro excluido com sucesso.";
        } catch (Exception e) {
            return e.getMessage();
        }
    }

    public List<Emprestimo> listarEmprestimos() {
        return emprestimoBO.listarEmprestimos();
    }
}
