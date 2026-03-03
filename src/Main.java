import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // ===== LOGIN =====
        System.out.println("Digite o usuario:");
        String usuario = scanner.nextLine();

        System.out.println("Digite a senha:");
        String senha = scanner.nextLine();

        while (!usuario.equals("adm") || !senha.equals("1234")) {

            System.out.println("==========");
            System.out.println("Usuario ou senha incorretos");
            System.out.println("==========");

            System.out.print("Digite o usuário: ");
            usuario = scanner.nextLine();

            System.out.print("Digite a senha: ");
            senha = scanner.nextLine();
        }

        System.out.println("Login realizado com sucesso!");
        System.out.println("Seja bem vindo: " + usuario);
        System.out.println("================================");

        // ===== SISTEMA =====
        double saldo = 0;
        double precoProduto = 10;
        int quantidadeProdutos = 0;

        int opcao = 0;

        while (opcao != 5) {

            System.out.println("\nSelecione uma opção:");
            System.out.println("1 - Comprar produto");
            System.out.println("2 - Vender produto");
            System.out.println("3 - Depositar");
            System.out.println("4 - Ver saldo");
            System.out.println("5 - Sair");

            opcao = scanner.nextInt();

            switch (opcao) {

                case 1:
                    System.out.println("Quantos produtos deseja comprar?");
                    int quantidadeCompra = scanner.nextInt();

                    double valorTotalCompra = quantidadeCompra * precoProduto;

                    if (saldo >= valorTotalCompra) {
                        saldo -= valorTotalCompra;
                        quantidadeProdutos += quantidadeCompra;
                        System.out.println("Compra realizada com sucesso!");
                    } else {
                        System.out.println("Saldo insuficiente!");
                    }
                    break;

                case 2:
                    System.out.println("Quantos produtos deseja vender?");
                    int quantidadeVenda = scanner.nextInt();

                    if (quantidadeVenda <= quantidadeProdutos) {
                        quantidadeProdutos -= quantidadeVenda;
                        saldo += quantidadeVenda * precoProduto;
                        System.out.println("Venda realizada com sucesso!");
                    } else {
                        System.out.println("Você não tem essa quantidade de produtos.");
                    }
                    break;

                case 3:
                    System.out.println("Digite o valor para depositar:");
                    double valorDeposito = scanner.nextDouble();

                    if (valorDeposito > 0) {
                        saldo += valorDeposito;
                        System.out.println("Depósito realizado!");
                    } else {
                        System.out.println("Valor inválido.");
                    }
                    break;

                case 4:
                    System.out.println("Saldo atual: " + saldo);
                    System.out.println("Produtos em estoque: " + quantidadeProdutos);
                    break;

                case 5:
                    System.out.println("Obrigado por usar o sistema!");
                    break;

                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        }

        scanner.close();
    }
}