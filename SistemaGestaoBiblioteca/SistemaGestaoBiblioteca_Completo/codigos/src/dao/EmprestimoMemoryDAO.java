import java.util.ArrayList;
import java.util.List;

public class EmprestimoMemoryDAO implements EmprestimoDAO {

    private static List<Emprestimo> dados = new ArrayList<>();

    @Override
    public void salvar(Emprestimo emprestimo) {
        emprestimo.setId(dados.size() + 1);
        dados.add(emprestimo);
    }

    @Override
    public List<Emprestimo> listar() {
        return dados;
    }

    @Override
    public Emprestimo buscarPorLivro(int idLivro) {
        for (Emprestimo e : dados) {
            if (e.getIdLivro() == idLivro) {
                return e;
            }
        }
        return null;
    }

    @Override
    public boolean removerPorLivro(int idLivro) {
        Emprestimo e = buscarPorLivro(idLivro);
        if (e != null) {
            return dados.remove(e);
        }
        return false;
    }
}
