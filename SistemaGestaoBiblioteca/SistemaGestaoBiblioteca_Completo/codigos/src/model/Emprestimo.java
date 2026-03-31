import java.time.LocalDate;

public class Emprestimo {

    private int id;
    private int idLivro;
    private String nomeLeitor;
    private LocalDate dataEmprestimo;

    public Emprestimo() {
        this.dataEmprestimo = LocalDate.now();
    }

    public Emprestimo(int idLivro, String nomeLeitor) {
        this.idLivro = idLivro;
        this.nomeLeitor = nomeLeitor;
        this.dataEmprestimo = LocalDate.now();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdLivro() {
        return idLivro;
    }

    public void setIdLivro(int idLivro) {
        this.idLivro = idLivro;
    }

    public String getNomeLeitor() {
        return nomeLeitor;
    }

    public void setNomeLeitor(String nomeLeitor) {
        this.nomeLeitor = nomeLeitor;
    }

    public java.time.LocalDate getDataEmprestimo() {
        return dataEmprestimo;
    }

    public void setDataEmprestimo(java.time.LocalDate dataEmprestimo) {
        this.dataEmprestimo = dataEmprestimo;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                " | ID Livro: " + idLivro +
                " | Leitor: " + nomeLeitor +
                " | Data: " + dataEmprestimo;
    }
}
