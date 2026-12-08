package sistemaBiblioteca;

public class Livros {
    private String titulo;
    private String autor;
    private int ano;
    private boolean disponivel;

    public Livros(String titulo, String autor, int ano) {
        this.titulo = titulo;
        this.autor = autor;
        this.ano = ano;
        this.disponivel = true;
    }

    //Controle de emprestimo
    public boolean emprestar() {
        if (!disponivel) return false;
        disponivel = false;
        return true;
    }

    //Controle de devolução
    public boolean devolver() {
        if (disponivel) return false;
        disponivel = true;
        return true;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    @Override
    public String toString() {
        return "----------Dados dos Livros----------" +
                "\nTitulo: " + getTitulo() +
                "\nAutor: " + getAutor() +
                "\nAno: " + getAno() +
                "\nStatus: " + (disponivel ? "Disponivel" : "Emprestado");
    }
}