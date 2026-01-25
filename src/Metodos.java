import java.util.Scanner;

public class Metodos {
    static int contador = 0;

    public static void menu() {
        System.out.println("_________________________");
        System.out.println("1- Adicionar Novo Livro");
        System.out.println("2- Pesquisar Livro por Título");
        System.out.println("3- Excluir Livro pelo Título");
        System.out.println("4- Listar Todos os Livros");
        System.out.println("5- Sair do sistema");
        System.out.println("_________________________");
    }

    public static void adicionarLivro(String[] nomeDoLivro, String[] nomeDoAutor, Scanner scan) {
        System.out.println("Digite o nome do livro: ");
        String nome = scan.nextLine();
        System.out.println("Digite o autor do livro: ");
        String autor = scan.nextLine();
        nomeDoLivro[contador] = nome;
        nomeDoAutor[contador] = autor;
        ++contador;
        System.out.println("Livro adicionado com sucesso!");
    }

    public static void pesquisarLivroNome(String[] nomeDoLivro, String[] nomeDoAutor, Scanner scan) {
        if (contador == 0) {
            System.out.println("Nenhum livro cadastrado!");
        } else {
            System.out.println("Digite o nome do livro que deseja encontrar: ");
            String livroProcurado = scan.nextLine();

            for(int i = 0; i < contador; ++i) {
                if (nomeDoLivro[i].equalsIgnoreCase(livroProcurado)) {
                    System.out.println("Livro encontrado: " + nomeDoLivro[i] + "\nAutor: " + nomeDoAutor[i]);
                }
            }
        }

    }

    public static void listarLivros(String[] nomeDoLivro, String[] nomeDoAutor) {
        if (contador == 0) {
            System.out.println("Nenhum livro cadastrado");
        } else {
            for(int i = 0; i < contador; ++i) {
                System.out.println(i + 1 + "-Nome do livro: " + nomeDoLivro[i]);
                System.out.println(i + 1 + "-Autor: " + nomeDoAutor[i]);
                System.out.println("_________________________");
            }
        }

    }

    public static void excluirLivro(String[] nomeDoLivro,String[] nomeDoAutor, Scanner scan){

        if (contador == 0){
            System.out.println("Nenhum livro cadastrado!");
        } else {
            System.out.println("Digite o nome do livro que deseja excluir: ");
            String livroQueDesejaExcluir = scan.nextLine();

            for(int i = 0; i < contador; ++i){
                if (nomeDoLivro[i].equalsIgnoreCase(livroQueDesejaExcluir)) {
                    nomeDoLivro[contador] = livroQueDesejaExcluir;
                    --contador;
                    System.out.println("Livro excluido: " + nomeDoLivro[i] + "\nAutor do Livro:" + nomeDoAutor[i]);
                }
            }
        }
    }
}
