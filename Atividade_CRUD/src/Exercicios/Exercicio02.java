package Exercicios;

import java.util.*;

public class Exercicio02 {

	public static void main(String[] args) {
	Scanner input = new Scanner(System.in);
	ArrayList<String> produtos = new ArrayList<>();
	int idProduto = 1;
	boolean menu = true;
	
	while (menu) {
		System.out.println("\n\n⁺‧₊˚ ꒰ MINI MARKET ✦ by: milatech ꒱ ♡‧₊˚ᓚᘏᗢmeow\n");
		
		System.out.println("♡ (1) -- Cadastrar produto.‧₊");
		System.out.println("♡ (2) -- Listar produtos.‧₊");
		System.out.println("♡ (3) -- Alterar produto.‧₊");
		System.out.println("♡ (4) -- Deletar produto.‧₊");
		System.out.println("♡ (5) -- Sair.‧₊");
		
		System.out.print("\nSelecione uma opção: ");
		int opc_menu;
		
		try {
			opc_menu = Integer.parseInt(input.nextLine());	
			
		}  catch (Exception e) {		
		    System.out.println("\n⚠️ Opção inválida! Digite apenas números.");  
		    continue;  
		}
		
		switch (opc_menu) {
		
		case 1:
			System.out.println("\n\n︵︵ ⊹ ୨ CADASTRO DE PRODUTOS ୧ ⊹‧₊ ︵︵\n");
			
			System.out.println("| Laticínios |  Higiene  | Limpeza |");
			System.out.println("| Hortifruti | Mercearia | Bebidas |");
			
			System.out.print("\n\n♡ >> Informe a sessão: ");
			String sessao = input.nextLine();
			
			System.out.print("♡ >> Nome: ");
			String nome = input.nextLine();
			
			System.out.print("♡ >> Quantidade: ");
			int quantidade = input.nextInt();
			
			System.out.print("♡ >> Preço unitário: ");
			double preco = input.nextDouble();
			
			// Limpa o Buffer
			input.nextLine();
			
			// Armazenando os dados
            String reg = idProduto + ";" + sessao  + ";" + nome + ";" + quantidade + ";" + preco;
            produtos.add(reg);

            System.out.println("\n✮ >> Produto adicionado com o ID: " + idProduto);
            idProduto++;
            break;
            
		case 2:
		    System.out.println("\n\n︵︵ ⊹ ୨ LISTAGEM DE PRODUTOS ୧ ⊹‧₊ ︵︵\n");

		    System.out.println("♡ (1) -- Listar por ID.‧₊");
		    System.out.println("♡ (2) -- Listar por SESSÃO.‧₊");

		    System.out.print("\nSelecione uma opção: ");
		    int opc_listar;

		    try {
		        opc_listar = Integer.parseInt(input.nextLine());
		    } catch (Exception e) {
		        System.out.println("\n⚠️ Opção inválida! Digite apenas números.");
		        break;   
		    }

		    switch (opc_listar) {

		        case 1:
		            boolean encontrou = false;

		            for (String l : produtos) {
		                String[] partes = l.split(";");

		                System.out.println(
		                    "\nID: " + partes[0] + 
		                    " -- Sessão: " + partes[1] + 
		                    " -- Nome: " + partes[2] +
		                    " -- Quantidade: " + partes[3] + 
		                    " -- Preço: " + partes[4]
		                );

		                encontrou = true;
		            }

		            if (!encontrou) {
		                System.out.println("\n✮ Nenhum produto encontrado.");
		            }
		            break;

		        case 2:
		            System.out.print("\n♡ >> Informe a sessão: ");
		            String sessaoBusca = input.nextLine();

		            boolean encontrou2 = false;

		            for (String l : produtos) {
		                String[] partes = l.split(";");
		                String sessaoProduto = partes[1];

		                if (sessaoProduto.equalsIgnoreCase(sessaoBusca)) {
		                    System.out.println(
		                        "\nID: " + partes[0] +
		                        " | Sessão: " + partes[1] +
		                        " | Nome: " + partes[2] +
		                        " | Quantidade: " + partes[3] +
		                        " | Preço: " + partes[4]
		                    );
		                    encontrou2 = true;
		                }
		            }

		            if (!encontrou2) {
		                System.out.println("\n✮ Nenhum produto encontrado nessa sessão.");
		            }
		            break;

		        default:
		            System.out.println("\n⚠️ • Opção inválida! Tente novamente.");
		            break;
		    }
		    break;
		    
			case 3:
				System.out.println("\n\n︵︵ ⊹ ୨ ALTERAÇÃO DE PRODUTOS ୧ ⊹‧₊ ︵︵\n");
			
				System.out.print("♡ >> Informe o ID: ");
                String idAtual = input.nextLine();
                boolean encontrou = false;

                for (int i = 0; i < produtos.size(); i++) {
                    String[] p = produtos.get(i).split(";");

                    if (p[0].equals(idAtual)) {
                        System.out.print("♡ >> Nova Sessão: ");
                        String novaSessao = input.nextLine();

                        System.out.print("♡ >> Novo Nome: ");
                        String novoNome = input.nextLine();

                        System.out.print("♡ >> Nova Quantidade: ");
                        int novaQuantidade = input.nextInt();

                        System.out.print("♡ >> Novo Preço: ");
                        double novoPreco = input.nextDouble();
                        
            			// Limpa o Buffer
            			input.nextLine();

                        String novoReg = p[0] + ";" + novaSessao + ";" + novoNome + ";" + novaQuantidade+ ";" + novoPreco;
                        produtos.set(i, novoReg);

                        System.out.println("✮ >> Produto atualizado com sucesso! ✧˖°");
                        encontrou = true;
                        break;
                    }
                }

                if (!encontrou) {
                    System.out.println("\n⚠️ • ID não encontrado! Tente novamente.");
                }
                
                break;
			case 4:
				System.out.println("\n\n︵︵ ⊹ ୨ EXCLUSÃO DE PRODUTOS ୧ ⊹‧₊ ︵︵\n");
			
				System.out.print("♡ >> Informe o ID do produto: ");
                String idRem = input.nextLine();
                boolean removido = false;

                for (int i = 0; i < produtos.size(); i++) {
                    String[] p = produtos.get(i).split(";");

                    if (p[0].equals(idRem)) {
                        produtos.remove(i);
                        System.out.println("\n✮ >> Produto removido com sucesso! ✧˖°");
                        removido = true;
                        break;
                    }
                }

                if (!removido) {
                    System.out.println("\n⚠️ • ID não encontrado! Tente novamente.");
                }
                
                break;

            case 5:
                menu = false;
                System.out.println("\n‧₊˚Finalizando o sistema. Até logo! » by: milatech.");
                break;

            default:
                System.out.println("\n⚠️ • Opção inválida! Tente novamente.");
				
		}
	}
	
	input.close();

	}
}