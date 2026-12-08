package sistemaBiblioteca;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner leitura = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();
        int escolha;

        do {
            System.out.print("----------BIBLIOTECA----------" +
                    "\n1 - Cadastrar Livro" +
                    "\n2 - Listar Livros" +
                    "\n3 - Realizar Emprestimo" +
                    "\n4 - Realizar Devolução" +
                    "\n0 - Sair" +
                    "\nEscolha: ");
            escolha = leitura.nextInt();
            leitura.nextLine();
            switch (escolha) {
                case 0:
                    System.out.println("Saindo...");
                    break;
                case 1:
                    System.out.print("Titulo: ");
                    String nome = leitura.nextLine();
                    System.out.print("Autor: ");
                    String autor = leitura.nextLine();
                    System.out.print("Ano: ");
                    int ano = leitura.nextInt();
                    leitura.nextLine();
                    biblioteca.cadastrarLivro(new Livros(nome, autor, ano));
                    break;
                case 2:
                    biblioteca.listarLivros();
                    break;
                case 3:
                    System.out.println("Digite o nome do livro que deseja pegar emprestado");
                    biblioteca.emprestarLivro(leitura.nextLine());
                    break;
                case 4:
                    System.out.println("Digite o nome do livro que deseja devolver");
                    biblioteca.devolverLivro(leitura.nextLine());
                    break;
                default:
                    System.out.println("Opção Invalida!!");
                    break;
            }
        } while (escolha != 0);
    }
}