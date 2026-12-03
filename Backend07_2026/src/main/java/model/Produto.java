package model;

import java.math.BigDecimal;

public class Produto {
    private final int id;
    private final String nome;
    private final BigDecimal preco;
    private final int quantidade;
    
	public Produto(int id, String nome, BigDecimal preco, int quantidade) {
		this.id = id;
		this.nome = nome;
		this.preco = preco;
		this.quantidade = quantidade;
	}
	
	public Produto(String nome, BigDecimal preco, int quantidade) {
		id = 0;
		this.nome = nome;
		this.preco = preco;
		this.quantidade = quantidade;
	}

	public int getId() {
		return id;
	}

	public String getNome() {
		return nome;
	}

	public BigDecimal getPreco() {
		return preco;
	}

	public int getQuantidade() {
		return quantidade;
	}
	
}