import java.util.List;

public interface EmprestimoDAO {
    void salvar(Emprestimo emprestimo);
    List<Emprestimo> listar();
    Emprestimo buscarPorLivro(int idLivro);
    boolean removerPorLivro(int idLivro);
}
