package view;

/* DESFIO DA AULA - FINALIZAR O CRUD COM ATUALIZAR E EXCLUIR */

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import DAO.ProdutoDAO;
import model.Produto;

public class Main {

    public static void main(String[] args) {
        ProdutoDAO dao = new ProdutoDAO();

        try (Scanner teclado = new Scanner(System.in)) {
            while (true) {
                System.out.println("\n=== CADASTRO DE PRODUTOS ===");
                System.out.println("1 - Cadastrar");
                System.out.println("2 - Listar");
                System.out.println("0 - Sair");
                System.out.print("Opção: ");

                String opcao = teclado.nextLine().trim();

                try {
                    switch (opcao) {
                        case "1":
                            Produto produto = lerProduto(teclado);
                            dao.cadastrar(produto);
                            System.out.println("Produto cadastrado com sucesso.");
                            break;

                        case "2":
                        	List<Produto> produtos = dao.listar();
                        	
                        	if (produtos.isEmpty()) {
                        		System.out.println("Nenhum Produto cadastrado.");
                        	} else {
                        		for (Produto item : produtos) {
                        			System.out.printf("%d - %s | R$ %s | %d%n", 
                        					item.getId(),
                        					item.getNome(),
                        					item.getPreco(),
                        					item.getQuantidade());
                        		}
                        	}
                        	
                        	break;
                        case "0":
                            return;

                        default:
                            System.out.println("Opção inválida.");
                            break;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Informe um preço e uma quantidade válidos.");
                } catch (SQLException e) {
                    System.out.println("Erro ao cadastrar o produto: " + e.getMessage());
                }
            }
        }
    }

    private static Produto lerProduto(Scanner teclado) {
        System.out.print("Nome: ");
        String nome = teclado.nextLine().trim();

        System.out.print("Preço: ");
        String textoPreco = teclado.nextLine().trim().replace(',', '.');
        BigDecimal preco = new BigDecimal(textoPreco);

        System.out.print("Quantidade: ");
        int quantidade = Integer.parseInt(teclado.nextLine().trim());

        return new Produto(nome, preco, quantidade);
    }
}
