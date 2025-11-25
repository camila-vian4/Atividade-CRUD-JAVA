package Exercicios;

import java.util.ArrayList;
import java.util.Scanner;

public class Exercicio01 {

    public static void main(String[] args) {
        ArrayList<String> livros = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int proximoId = 1;
        boolean executando = true;
    	System.out.println("ATIVIDADE DE EXEMPLO PASSADA PELO PROFESSOR!");
        
        while (executando) {
            System.out.println("\n=== SISTEMA DE CADASTRO DE LIVROS ===");
            System.out.println("1 - Adicionar livro");
            System.out.println("2 - Listar livros");
            System.out.println("3 - Atualizar livro");
            System.out.println("4 - Remover livro");
            System.out.println("5 - Sair");
            System.out.print("Escolha uma opção: ");

            int opc = Integer.parseInt(scanner.nextLine());

            switch (opc) {

                case 1:
                    System.out.print("Título: ");
                    String titulo = scanner.nextLine();

                    System.out.print("Autor: ");
                    String autor = scanner.nextLine();

                    // Armazenamos como "id;titulo;autor"
                    String reg = proximoId + ";" + titulo + ";" + autor;
                    livros.add(reg);

                    System.out.println("Livro adicionado com ID " + proximoId);
                    proximoId++;
                    break;

                case 2:
                    System.out.println("\nLista de livros:");
                    for (String l : livros) {

                        // cada registro é "id;titulo;autor"
                        String[] partes = l.split(";");

                        System.out.println(
                            "ID: " + partes[0] + 
                            " | Título: " + partes[1] + 
                            " | Autor: " + partes[2]
                        );
                    }
                    break;

                case 3:
                    System.out.print("Informe o ID do livro a atualizar: ");
                    String idAtual = scanner.nextLine();
                    boolean encontrou = false;

                    for (int i = 0; i < livros.size(); i++) {
                        String[] p = livros.get(i).split(";");

                        if (p[0].equals(idAtual)) {
                            System.out.print("Novo título: ");
                            String novoTitulo = scanner.nextLine();

                            System.out.print("Novo autor: ");
                            String novoAutor = scanner.nextLine();

                            String novoReg = p[0] + ";" + novoTitulo + ";" + novoAutor;
                            livros.set(i, novoReg);

                            System.out.println("Livro atualizado.");
                            encontrou = true;
                            break;
                        }
                    }

                    if (!encontrou) {
                        System.out.println("ID não encontrado.");
                    }
                    break;

                case 4:
                    System.out.print("Informe o ID do livro a remover: ");
                    String idRem = scanner.nextLine();
                    boolean removido = false;

                    for (int i = 0; i < livros.size(); i++) {
                        String[] p = livros.get(i).split(";");

                        if (p[0].equals(idRem)) {
                            livros.remove(i);
                            System.out.println("Livro removido.");
                            removido = true;
                            break;
                        }
                    }

                    if (!removido) {
                        System.out.println("ID não encontrado.");
                    }
                    break;

                case 5:
                    executando = false;
                    System.out.println("Finalizando o sistema. Até logo!");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }
        }

        scanner.close();
    }
}
