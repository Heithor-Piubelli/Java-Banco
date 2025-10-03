package view;

import java.util.Scanner;
import models.Dados;
import service.DadosInvalidos;

public class IndexBanco {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Bem vindo ao Banco");

        System.out.println("Qual seu nome: ");
        String nome = input.nextLine();

        System.out.print("Qual o número do cartão: ");
        int numeroCartao = input.nextInt();

        System.out.print("Qual a sua senha: ");
        int senha = input.nextInt();

        System.out.print("Qual o saldo inicial: ");
        double saldo = input.nextDouble();

        // CRIANDO OBJETO Dados
        Dados conta = new Dados(nome, numeroCartao, senha, saldo);
        // CRIANDO OBJETO Dados

        System.out.println("Deseja sacar ou depositar (S/D)");
        input.nextLine(); // consome o enter que sobrou
        String escolha = "";
        while (true) {
            escolha = input.nextLine();

            if (escolha.equalsIgnoreCase("S")) {
                System.out.print("Quanto deseja sacar: ");
                double saque = input.nextDouble();

                try {
                    conta.sacar(saque);
                } catch (DadosInvalidos e) {
                    System.out.println("Erro: " + e.getMessage());
                }
                break; // sai do loop depois de sacar

            } else if (escolha.equalsIgnoreCase("D")) {
                System.out.print("Quanto deseja depositar: ");
                double deposito = input.nextDouble();

                try {
                    conta.depositar(deposito);
                } catch (DadosInvalidos e) {
                    System.out.println("Erro: " + e.getMessage());
                }
                break; // sai do loop depois de depositar

            } else {
                System.out.println("Opção inválida! Digite apenas S ou D:");
            }
        }

        System.out.println(conta.dadosGerais());

    }
}