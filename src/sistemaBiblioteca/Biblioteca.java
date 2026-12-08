package sistemaBiblioteca;

public class Biblioteca {
    private Livros[] livros;
    private int qtd;
    private final int TAMANHO_MAXIMO = 100;
    private int quantidade = 0;

    public Biblioteca() {
        this.livros = new Livros[TAMANHO_MAXIMO];
        this.qtd = 0;
    }

    //Busca de livros disponiveis
    private Livros buscar(String titulo) {
        for (int i = 0; i < qtd; i++) {
            if (livros[i].getTitulo().equalsIgnoreCase(titulo)) {
                return livros[i];
            }
        }
        return null;
    }

    //Cadastro de livros no sistema
    public void cadastrarLivro(Livros livro) {
        if (livro == null) {
            System.out.println("Não foi possivel cadastrar esse livro");
            return;
        }
        if (qtd >= TAMANHO_MAXIMO) {
            System.out.println("Biblioteca cheia");
            return;
        }
        livros[qtd++] = livro;
        quantidade++;
        System.out.println("Livro cadastrado com sucesso");
    }

    //Listagem de livros disponiveis
    public void listarLivros() {
        for (int i = 0; i < qtd; i++) {
            System.out.println(livros[i]);
        }
        System.out.println("\n------------------Estante Virtual------------------");
        System.out.println("\nTotal de Livros: " + qtd);
        System.out.println("Livros Disponiveis: " + quantidade);
    }

    //Emprestimo de livros
    public void emprestarLivro(String titulo) {
        Livros livro = buscar(titulo);
        if (livro == null) {
            System.out.println("Livro não encontrado!");
        } else if (!livro.isDisponivel() || quantidade <= 0) {
            System.out.println("Livro indisponível na estante!");
        } else {
            livro.emprestar();
            quantidade--;
            System.out.println("Empréstimo feito com sucesso!");
        }
    }

    //Devolução de livros
    public void devolverLivro(String titulo) {
        Livros livro = buscar(titulo);

        if (livro == null) {
            System.out.println("Livro não encontrado!");
        } else if (livro.isDisponivel()) {
            System.out.println("Esse livro não está emprestado!");
        } else {
            livro.devolver();
            quantidade++;
            System.out.println("Devolução feita com sucesso!");
        }
    }

    public Livros[] getLivros() {
        return livros;
    }

    public void setLivros(Livros[] livros) {
        this.livros = livros;
    }

    public int getQtd() {
        return qtd;
    }

    public void setQtd(int qtd) {
        this.qtd = qtd;
    }
}