package trabJonathan;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArvoreLivros arvore = new ArvoreLivros();
        arvore.inserir(new Livro("O Ladrão de Raios", "Rick Riordan", 2005));
        arvore.inserir(new Livro("O Mar de Monstros", "Rick Riordan", 2006));
        arvore.inserir(new Livro("A Maldição do Titã", "Rick Riordan", 2007));
        arvore.inserir(new Livro("A Batalha do Labirinto", "Rick Riordan", 2008));
        arvore.inserir(new Livro("O Último Olimpiano", "Rick Riordan", 2009));
        arvore.inserir(new Livro("O Herói Perdido", "Rick Riordan", 2010));
        arvore.inserir(new Livro("O Filho de Netuno", "Rick Riordan", 2011));
        arvore.inserir(new Livro("A Marca de Atena", "Rick Riordan", 2012));

        int opcao;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Inserir livro");
            System.out.println("2 - Buscar livro");
            System.out.println("3 - Remover livro");
            System.out.println("4 - Exibir em ordem");
            System.out.println("5 - Exibir pré ordem");
            System.out.println("6 - Exibir pós ordem");
            System.out.println("0 - Sair");

            System.out.print("Opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Título: ");
                    String titulo = sc.nextLine();

                    System.out.print("Autor: ");
                    String autor = sc.nextLine();

                    System.out.print("Ano: ");
                    int ano = sc.nextInt();
                    sc.nextLine();

                    arvore.inserir(new Livro(titulo, autor, ano));

                    System.out.println("Livro inserido!");

                    break;

                case 2:

                    System.out.print("Digite o título: ");
                    titulo = sc.nextLine();

                    Livro livro = arvore.buscar(titulo);

                    if (livro != null)
                        System.out.println("\n" + livro);
                    else
                        System.out.println("Livro não encontrado.");

                    break;

                case 3:

                    System.out.print("Título para remover: ");
                    titulo = sc.nextLine();

                    arvore.remover(titulo);

                    System.out.println("Operação concluída.");

                    break;

                case 4:

                    System.out.println("\nLivros em ordem:");
                    arvore.emOrdem();

                    break;

                case 5:

                    System.out.println("\nPré ordem:");
                    arvore.preOrdem();

                    break;

                case 6:

                    System.out.println("\nPós ordem:");
                    arvore.posOrdem();

                    break;

                case 0:

                    System.out.println("Encerrando...");

                    break;

                default:

                    System.out.println("Opção inválida.");

            }

        } while (opcao != 0);

        sc.close();

    }

}