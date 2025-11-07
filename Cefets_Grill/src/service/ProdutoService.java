package service;

import model.entity.Produto;
import model.repository.repositorioProdutos;

import java.math.BigDecimal;

public class ProdutoService {

    private repositorioProdutos repositorio;

    public ProdutoService(repositorioProdutos repositorio) {
        this.repositorio = repositorio;
    }


     ///Método para buscar um produto pelo ID no repositório.
    public Produto buscarProdutoPorId(int id) {
        Produto produto = repositorio.buscarPorId(id);
        if (produto == null) {
            System.out.println("ERRO: Produto com ID " + id + " não encontrado.");
        }
        return produto;
    }

    public void popularProdutos() {
        // Pizzas
        repositorio.adicionar(new Produto("Pizza de Calabresa", 101, BigDecimal.valueOf(62.99)));
        repositorio.adicionar(new Produto("Pizza Portuguesa", 102, BigDecimal.valueOf(67.99)));
        repositorio.adicionar(new Produto("Pizza Havaiana", 103, BigDecimal.valueOf(69.99)));

        // Omeletes
        repositorio.adicionar(new Produto("Omelete de Presunto", 201, BigDecimal.valueOf(16.99)));
        repositorio.adicionar(new Produto("Omelete de Queijo", 202, BigDecimal.valueOf(17.99)));
        repositorio.adicionar(new Produto("Omelete de Presunto e Queijo", 203, BigDecimal.valueOf(19.00)));

        // Hamburgueres
        repositorio.adicionar(new Produto("X-Bacon", 301, BigDecimal.valueOf(32.99)));
        repositorio.adicionar(new Produto("X-Tudo", 302, BigDecimal.valueOf(42.99)));
        repositorio.adicionar(new Produto("X-Egg", 303, BigDecimal.valueOf(30.99)));
    }
}