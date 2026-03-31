import java.util.List;

public class LivroBO {

    private LivroDAO livroDAO;
    private EmprestimoDAO emprestimoDAO;

    public LivroBO(LivroDAO livroDAO, EmprestimoDAO emprestimoDAO) {
        this.livroDAO = livroDAO;
        this.emprestimoDAO = emprestimoDAO;
    }

    public void cadastrarLivro(String titulo, String autor) throws Exception {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new Exception("Titulo nao pode ficar vazio.");
        }
        Livro livro = new Livro(titulo, autor);
        livroDAO.salvar(livro);
    }

    public List<Livro> listarLivros() {
        return livroDAO.listar();
    }

    public void excluirLivro(int id) throws Exception {
        Livro livro = livroDAO.buscarPorId(id);
        if (livro == null) {
            throw new Exception("Livro nao encontrado.");
        }
        if (!livro.isDisponivel()) {
            throw new Exception("Nao e permitido excluir um livro emprestado.");
        }
        livroDAO.excluir(id);
    }
}
