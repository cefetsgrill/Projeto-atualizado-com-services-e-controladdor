import model.entity.Cliente;
import model.repository.repositorioClientes;
import model.repository.repositorioProdutos;
import service.ClienteService;
import service.LojaService;
import service.ProdutoService;
import view.Menu;

import java.util.Scanner;

// O Main agora age como o Controlador
public class Main {

    public static void main(String[] args) {

        // --- 1. Camada de Persistência (Repository) ---
        // Instancia os repositórios que vão guardar os dados em memória
        repositorioClientes repoClientes = new repositorioClientes();
        repositorioProdutos repoProdutos = new repositorioProdutos();
        // (Você também tem repoPedidos e repoItemPedido, mas não estão sendo usados ainda)

        // --- 2. Camada de Negócio (Service) ---
        // Instancia os serviços, "injetando" os repositórios neles
        ClienteService clienteService = new ClienteService(repoClientes);
        ProdutoService produtoService = new ProdutoService(repoProdutos);
        LojaService lojaService = new LojaService(produtoService); // O LojaService precisa do ProdutoService

        // --- 3. Camada de Visualização (View) e Utilitários ---
        // Scanner utilizado para entrada do usuário.
        Scanner scan = new Scanner(System.in);
        // Objeto da classe menu para chamar os menus.
        Menu menu = new Menu();

        // --- 4. Inicialização de Dados ---
        // Pede ao ProdutoService para "cadastrar" os produtos iniciais no repositório
        produtoService.popularProdutos();

        // Guardar o cliente novo;
        Cliente clienteAtual = null;
        // Variável opção para o usuário escolher.
        int opcaoPrincipal = -1;

        // Loop principal do Controlador
        // Loop para printar os menus até o usuário desejar sair do cardápio.
        while (opcaoPrincipal != 0) {
            // Chamada do menu para o cardápio.
            menu.menuInicial();

            // Opção que o usuário irá entrar com.
            System.out.print("Escolha sua opção principal: ");
            opcaoPrincipal = scan.nextInt();
            scan.nextLine(); // Limpar buffer

            // O Controlador delega as tarefas para os Serviços
            // Condicional para a navegação entre menus.
            switch (opcaoPrincipal) {
                case 0:
                    System.out.println("Obrigado pelos pedidos, volte sempre.");
                    break;
                case 1:
                    // Deixamos o Main controlar o sub-menu, mas a LÓGICA vai para o Service
                    processarPedidoPizza(scan, menu, lojaService);
                    break;
                case 2:
                    processarPedidoOmeletes(scan, menu, lojaService);
                    break;
                case 3:
                    processarPedidoHamburguer(scan, menu, lojaService);
                    break;
                case 4:
                    // Chama o serviço de loja para mostrar o carrinho
                    lojaService.mostrarCarrinho();
                    break;
                case 5:
                    // Chama o serviço de loja para processar a compra
                    lojaService.processarCompra(scan, menu);
                    break;
                case 6:
                    // Chama o serviço de cliente para criar um novo usuário
                    clienteAtual = clienteService.criarUsuario(scan);
                    break;
                case 7:
                    // Chama o serviço de cliente para mostrar o usuário atual
                    clienteService.mostrarCliente(clienteAtual);
                    break;
                default:
                    System.out.println("Opção Inválida.");
                    break;
            }
        }
        scan.close();
    }

    // Funcionalidades para aprimorar a modularização, separando todos os switchs para evitar o main de ficar gigantesco.
    // (Estes métodos leem a entrada do usuário e chamam o serviço correto)

    public static void processarPedidoPizza(Scanner scan, Menu menu, LojaService lojaService) {
        menu.pizzaSubMenu();
        System.out.print("Digite sua opção: ");
        int opcaoSubMenu = scan.nextInt();
        int quantidade = 0;

        switch (opcaoSubMenu) {
            case 0:
                System.out.println(">>>> Voltando ao menu principal.......");
                break;
            case 1:
                System.out.println("Qual quantidade você deseja? ");
                quantidade = scan.nextInt();
                // O Main não sabe o preço ou nome, só o ID. O Service cuida do resto.
                lojaService.adicionarAoCarrinho(101, quantidade);
                break;
            case 2:
                System.out.println("Qual quantidade você deseja? ");
                quantidade = scan.nextInt();
                lojaService.adicionarAoCarrinho(102, quantidade);
                break;
            case 3:
                System.out.println("Qual quantidade você deseja? ");
                quantidade = scan.nextInt();
                lojaService.adicionarAoCarrinho(103, quantidade);
                break;
            default:
                System.out.println(">>>>>>>>>>>> Sabor de pizza inválido!");
                break;
        }
    }

    public static void processarPedidoOmeletes(Scanner scan, Menu menu, LojaService lojaService) {
        menu.omeleteSubMenu();
        System.out.print("Digite sua opção: "); // Corrigido de IO.print para System.out.print
        int opcaoSubMenu = scan.nextInt();
        int quantidade = 0;
        switch (opcaoSubMenu) {
            case 0:
                System.out.println(">>>> Voltando ao menu principal.......");
                break;
            case 1:
                System.out.println("Qual quantidade você deseja? ");
                quantidade = scan.nextInt();
                lojaService.adicionarAoCarrinho(201, quantidade);
                break;
            case 2:
                System.out.println("Qual quantidade você deseja? ");
                quantidade = scan.nextInt();
                lojaService.adicionarAoCarrinho(202, quantidade);
                break;
            case 3:
                System.out.println("Qual quantidade você deseja? ");
                quantidade = scan.nextInt();
                lojaService.adicionarAoCarrinho(203, quantidade);
                break;
            default:
                System.out.println(">>>>>>>>> Sabor de omelete inválido!");
                break;
        }
    }

    public static void processarPedidoHamburguer(Scanner scan, Menu menu, LojaService lojaService) {
        menu.hamburguerSubMenu();
        System.out.print("Digite sua opção: ");
        int opcaoSubMenu = scan.nextInt();
        int quantidade = 0;
        switch (opcaoSubMenu) {
            case 0:
                System.out.println(">>>> Voltando ao menu principal.......");
                break;
            case 1:
                System.out.println("Qual quantidade você deseja? ");
                quantidade = scan.nextInt();
                lojaService.adicionarAoCarrinho(301, quantidade);
                break;
            case 2:
                System.out.println("Qual quantidade você deseja? ");
                quantidade = scan.nextInt();
                lojaService.adicionarAoCarrinho(302, quantidade);
                break;
            case 3:
                System.out.println("Qual quantidade você deseja? ");
                quantidade = scan.nextInt();
                lojaService.adicionarAoCarrinho(303, quantidade);
                break;
            default:
                System.out.println(">>>>>>>>> Hamburguer inválido!");
                break;
        }
    }
}