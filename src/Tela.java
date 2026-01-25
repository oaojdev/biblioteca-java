import java.util.Scanner;

public class Tela {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String[] livros = new String[10];
        String[] autores = new String[10];

        int opcao;
        do {
            Metodos.menu();
            System.out.println("\nDigite a opçao que deseja acessar: ");
            opcao = scan.nextInt();
            scan.nextLine();
            switch (opcao) {
                case 1:
                    Metodos.adicionarLivro(livros, autores, scan);
                    break;
                case 2:
                    Metodos.pesquisarLivroNome(livros, autores, scan);
                case 3:
                    Metodos.excluirLivro(livros, autores, scan);
                    break;
                case 4:
                    Metodos.listarLivros(livros, autores);
                    break;
            }
        } while(opcao != 5);

    }
}
