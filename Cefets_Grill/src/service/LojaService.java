
package service;
import model.entity.Carrinho;
import model.entity.Cartao;
import model.entity.Pix;
import model.entity.Produto;
import view.Menu;
import java.util.Scanner;

import model.entity.*;
import model.repository.repositorioProdutos;

import java.util.Scanner;

public class LojaService {

    private Carrinho carrinho;
    private ProdutoService produtoService; // O LojaService USARÁ o ProdutoService

    // Pagamentos
    private Pix pix;
    private Cartao cartao;

    public LojaService(ProdutoService produtoService) {
        this.carrinho = new Carrinho();
        this.produtoService = produtoService; // Recebe o service de produtos
        this.pix = new Pix();
        this.cartao = new Cartao();
    }

    //BUSCA o produto no ProdutoService.
    public void adicionarAoCarrinho(int idProduto, int quantidade) {
        Produto produto = produtoService.buscarProdutoPorId(idProduto);
        if (produto != null) {
            carrinho.adicionarProduto(produto, quantidade);
        } else {
            System.out.println(">>>> Produto não adicionado.");
        }
    }

    //repassa a chamada para o carrinho.

    public void mostrarCarrinho() {
        carrinho.mostrarCarrinho();
    }

    //logica de main foi para service

    public void processarCompra(Scanner scan, Menu menu) {
        if (carrinho.calcularPrecototal().doubleValue() == 0) {
            System.out.println("O carrinho está vazio. Adicione itens antes de comprar.");
            return;
        }

        menu.finalizarCompraSubMenu();
        System.out.print("Digite sua opção: ");
        int opcaoSubMenu = scan.nextInt();
        scan.nextLine(); // Limpar o buffer

        switch (opcaoSubMenu) {
            case 1:
                pix.processarPagamento(carrinho.calcularPrecototal());
                carrinho.limparCarrinho(); // Limpa o carrinho após a compra
                break;
            case 2:
                int parcelas = 0;
                while (parcelas < 1 || parcelas > 12) {
                    System.out.println("Quantas parcelas? (1 a 12, taxa de 5%)");
                    parcelas = scan.nextInt();
                    if (parcelas < 1 || parcelas > 12) {
                        System.out.println("Quantidade de parcelas inválidas!");
                    }
                }
                cartao.processarPagamentoCartao(carrinho.calcularPrecototal(), 1.05, parcelas);
                carrinho.limparCarrinho(); // Limpa o carrinho após a compra
                break;
            default:
                System.out.println("Opção de pagamento inválida.");
                break;
        }
    }
}