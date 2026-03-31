import java.util.List;

public class EmprestimoBO {

    private LivroDAO livroDAO;
    private EmprestimoDAO emprestimoDAO;

    public EmprestimoBO(LivroDAO livroDAO, EmprestimoDAO emprestimoDAO) {
        this.livroDAO = livroDAO;
        this.emprestimoDAO = emprestimoDAO;
    }

    public void realizarEmprestimo(int idLivro, String leitor) throws Exception {
        Livro livro = livroDAO.buscarPorId(idLivro);

        if (livro == null) {
            throw new Exception("Livro nao encontrado.");
        }

        if (!livro.isDisponivel()) {
            throw new Exception("Este livro ja esta emprestado.");
        }

        livro.setDisponivel(false);
        livroDAO.atualizar(livro);

        Emprestimo emprestimo = new Emprestimo(idLivro, leitor);
        emprestimoDAO.salvar(emprestimo);
    }

    public void devolverLivro(int idLivro) throws Exception {
        Livro livro = livroDAO.buscarPorId(idLivro);

        if (livro == null) {
            throw new Exception("Livro nao encontrado.");
        }

        Emprestimo emprestimo = emprestimoDAO.buscarPorLivro(idLivro);
        if (emprestimo == null) {
            throw new Exception("Esse livro nao esta emprestado.");
        }

        livro.setDisponivel(true);
        livroDAO.atualizar(livro);
        emprestimoDAO.removerPorLivro(idLivro);
    }

    public List<Emprestimo> listarEmprestimos() {
        return emprestimoDAO.listar();
    }
}
