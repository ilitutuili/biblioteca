import java.util.List;

public interface LivroDAO {
    void salvar(Livro livro);
    List<Livro> listar();
    Livro buscarPorId(int id);
    void atualizar(Livro livro);
    boolean excluir(int id);
}
