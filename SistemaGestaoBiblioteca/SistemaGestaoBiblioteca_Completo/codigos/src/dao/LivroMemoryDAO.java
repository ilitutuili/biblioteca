import java.util.ArrayList;
import java.util.List;

public class LivroMemoryDAO implements LivroDAO {

    private static List<Livro> dados = new ArrayList<>();

    @Override
    public void salvar(Livro livro) {
        livro.setId(dados.size() + 1);
        dados.add(livro);
    }

    @Override
    public List<Livro> listar() {
        return dados;
    }

    @Override
    public Livro buscarPorId(int id) {
        for (Livro livro : dados) {
            if (livro.getId() == id) {
                return livro;
            }
        }
        return null;
    }

    @Override
    public void atualizar(Livro livro) {
        for (int i = 0; i < dados.size(); i++) {
            if (dados.get(i).getId() == livro.getId()) {
                dados.set(i, livro);
                break;
            }
        }
    }

    @Override
    public boolean excluir(int id) {
        Livro livro = buscarPorId(id);
        if (livro != null) {
            return dados.remove(livro);
        }
        return false;
    }
}
