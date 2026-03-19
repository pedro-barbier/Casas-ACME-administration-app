// Aplicacao

import java.util.ArrayList;
import java.util.Scanner;

public class ACMEImobilliaria {
    private Clientela clientela;
    private Condominio condominio;
    private Scanner entrada;

    public ACMEImobilliaria() {
        clientela = new Clientela();
        condominio = new Condominio();
        entrada = new Scanner(System.in);
    }

    /**
     * Execucao da aplicacao
     */
    public void executar() {
        System.out.println("Aplicacao ACMEImobiliaria!");
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("========================");
            menu();
            System.out.print("Digite a opcao desejada: ");
            opcao = entrada.nextInt();
            entrada.nextLine();
            System.out.println("========================");
            switch (opcao) {
                case 0:
                    break;
                case 1:
                    cadastrarCasa();
                    break;
                case 2:
                    consultarCasaPorEndereco();
                    break;
                case 3:
                    listarTodasCasas();
                    break;
                case 4:
                    removerAbaixoDeValor();
                    break;
                case 5:
                    cadastrarCliente();
                    break;
                case 6:
                    cadastrarCasaCliente();
                    break;
                case 7:
                    listarCasasCliente();
                    break;
                case 99:
                    easterEgg();
                    break;
                default:
                    System.out.println("Opcao invalida!");
            }
        }

    }

    /**
     * Menu de opcoes para o usuario
     */
    private void menu() {
        System.out.println("Menu de opcoes");
        System.out.println("[0] Sair");
        System.out.println("[1] Cadastrar uma casa");
        System.out.println("[2] Consultar uma casa");
        System.out.println("[3] Listar todas as casas");
        System.out.println("[4] Remover casas abaixo de um valor determinado");
        System.out.println("[5] Cadastrar um novo cliente");
        System.out.println("[6] Cadastrar uma compra de casa por um cliente");
        System.out.println("[7] Listar as casas compradas por um cliente");
    }

    /**
     * Cadastramento de uma casa
     */
    private void cadastrarCasa() {
        System.out.println("Cadastrar uma casa");
        System.out.println("------------------");
        System.out.print("Digite o tamanho: ");
        int tamanho = entrada.nextInt();
        System.out.print("Digite o valor: ");
        double valor = entrada.nextDouble();
        entrada.nextLine();
        System.out.print("Digite o endereco: ");
        String endereco = entrada.nextLine();
        Casa casa = new Casa(tamanho, valor, endereco);
        boolean resultado = condominio.cadastrarCasa(casa);
        if (resultado)
            System.out.println("Casa cadastrada!");
        else
            System.out.println("Erro no cadastramento!");
    }

    /**
     * Consulta uma casa por endereco
     */
    private void consultarCasaPorEndereco() {
        System.out.println("Consultar uma casa por endereco");
        System.out.println("------------------------------");
        System.out.print("Digite o endereco: ");
        String endereco = entrada.nextLine();
        Casa casa = condominio.consultarCasaEndereco(endereco);
        if (casa == null)
            System.out.println("Casa nao encontrada.");
        else {
            System.out.println("Tamanho: " + casa.getTamanho());
            System.out.println("Valor: " + casa.getValor());
            System.out.println("Endereco: " + casa.getEndereco());
        }
    }

    /**
     * Lista todos as casas cadastrados
     */
    private void listarTodasCasas() {
        System.out.println("Listar todas as casas");
        System.out.println("----------------------");
        ArrayList<Casa> listaCasas = condominio.consultarTodasCasas();
        if (listaCasas.isEmpty())
            System.out.println("Nenhuma casa cadastrada.");
        else {
            for (int i = 0; i < listaCasas.size(); i++) {
                Casa casa = listaCasas.get(i);
                System.out.println("Tamanho: " + casa.getTamanho());
                System.out.println("Valor: " + casa.getValor());
                System.out.println("Endereco: " + casa.getEndereco());
                System.out.println("--------------------------");
            }
        }
    }

    private void removerAbaixoDeValor() {
        System.out.println("Digite o valor desejado para remoção de casas abaixo dele");
        System.out.println("----------------------");

        String valor = entrada.nextLine(); // valor determinado por usuário
        double valor_double = Double.parseDouble(valor);

        System.out.println("----------------------");

        ArrayList<Casa> listaCasas = condominio.consultarTodasCasas();
        if (listaCasas.isEmpty())
            System.out.println("Nenhuma casa cadastrada.");
        else {
            for (int i = 0; i < listaCasas.size(); i++) {
                Casa aux = listaCasas.get(i);
                if (aux.getValor() < valor_double) {
                    if (condominio.removerCasa(aux)) {
                        System.out.println("Casa " + aux.getEndereco() + " removida");
                    }
                }
            }
        }

        System.out.println("----------------------");
        System.out.println("Ação realizada!");

    }

    private void cadastrarCliente(){
        System.out.println("Qual o nome do cliente o qual você deseja cadastrar?");
        System.out.println("----------------------");
        String valor = entrada.nextLine();

        Cliente c = new Cliente(valor);

        clientela.cadastrarCliente(c);

        System.out.println("----------------------");
        System.out.println("Ação realizada!");
    }

    private void cadastrarCasaCliente(){
        System.out.println("Cadastrar uma compra de casa por um cliente");
        System.out.println("----------------------");

        System.out.println("Qual seria o cliente?");
        System.out.println("----------------------");
        String nome = entrada.nextLine();

        System.out.println("Qual o endereço da casa?");
        System.out.println("----------------------");
        String endereco = entrada.nextLine();

        Casa casa = condominio.consultarCasaEndereco(endereco);
        Cliente cliente = clientela.consultarClientePorNome(nome);
        if (casa == null || cliente == null)
            System.out.println("Cliente ou casa nao encontrado/a.");
        else {
            cliente.comprarCasa(casa);
            System.out.println("Casa cadastrada no nome do cliente!");
        }
    }

    public void listarCasasCliente(){
        System.out.println("Listar as casas compradas por um cliente");
        System.out.println("----------------------");

        System.out.println("Qual seria o cliente?");
        System.out.println("----------------------");
        String nome = entrada.nextLine();
        System.out.println("----------------------");

        Cliente cliente = clientela.consultarClientePorNome(nome);
        if (cliente == null) {
            System.out.println("Cliente não encontrado");
        } else {
            ArrayList<Casa> casas = cliente.consultarCasasCompradas();
            if (casas.isEmpty()) {
                System.out.println("O cliente não possui casas registradas");
            } else {
                System.out.println("Casas em nome de " + nome +":");

                for (int i = 0; i < casas.size(); i++) {
                    Casa casa = casas.get(i);
                    System.out.println("Tamanho: " + casa.getTamanho());
                    System.out.println("Valor: " + casa.getValor());
                    System.out.println("Endereco: " + casa.getEndereco());
                    System.out.println("--------------------------");
                }
            }
        }
    }
    

    /**
     * Opcao oculta
     * Pre-cadastra algumas casas
     */
    private void easterEgg() {
        System.out.println("Easter egg!!!");
        Casa casa;
        casa = new Casa(111, 111.11, "Rua Um");
        condominio.cadastrarCasa(casa);
        casa = new Casa(222, 222.22, "Rua Dois");
        condominio.cadastrarCasa(casa);
        casa = new Casa(333, 333.33, "Rua Tres");
        condominio.cadastrarCasa(casa);
        casa = new Casa(444, 444.44, "Rua Quatro");
        condominio.cadastrarCasa(casa);
    }

}
