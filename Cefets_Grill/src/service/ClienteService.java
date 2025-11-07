package service;

import model.entity.Cliente;
import model.repository.repositorioClientes;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class ClienteService {

    private repositorioClientes repositorio;

    public ClienteService(repositorioClientes repositorio) {
        this.repositorio = repositorio;
    }

    public Cliente criarUsuario(Scanner scan) {
        Cliente cliente = new Cliente();

        System.out.println("Digite o seu nome: ");
        String nomeCliente = scan.nextLine();
        cliente.setNome_cliente(nomeCliente);

        try {
            // Data de Nascimento.
            System.out.println("Digite a sua data de nascimento: (dd/MM/yyyy)");
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            String dataNascimentoString = scan.nextLine();
            LocalDate dataNascimentoUsuario = LocalDate.parse(dataNascimentoString, formatter);
            cliente.setData_nascimento(dataNascimentoUsuario);

        } catch (DateTimeParseException e) {
            System.out.println("Erro! Formato de data inválido. Use DD/MM/YYYY.");
            return null;
        }

        System.out.println("Digite o seu cpf: ");
        String cpfCliente = scan.nextLine();
        cliente.setCpf_cliente(cpfCliente);

        System.out.println("Digite o seu endereco: ");
        String enderecoCliente = scan.nextLine();
        cliente.setEndereco_cliente(enderecoCliente);

        this.repositorio.adicionar(cliente);

        System.out.println(">>> Cliente criado com sucesso! <<<");
        mostrarCliente(cliente);
        return cliente;
    }

    public void mostrarCliente(Cliente cliente) {
        if (cliente != null) {
            System.out.println(cliente);
        } else {
            System.out.println(">>>> Nenhum cliente foi criado ou selecionado ainda.");
        }
    }
}