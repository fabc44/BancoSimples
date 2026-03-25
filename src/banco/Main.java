package banco;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Banco banco = new Banco();
        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n--- Banco Simples ---");
            System.out.println("1 - Criar conta");
            System.out.println("2 - Depositar");
            System.out.println("3 - Sacar");
            System.out.println("4 - Consultar saldo");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();

            switch(opcao) {
                case 1:
                    System.out.print("Nome do titular: ");
                    sc.nextLine(); // limpar buffer
                    String nome = sc.nextLine();
                    System.out.print("Número da conta: ");
                    int numero = sc.nextInt();
                    banco.adicionarConta(new Conta(nome, numero));
                    break;
                case 2:
                    System.out.print("Número da conta: ");
                    int numDep = sc.nextInt();
                    Conta contaDep = banco.buscarConta(numDep);
                    if(contaDep != null) {
                        System.out.print("Valor do depósito: ");
                        double valorDep = sc.nextDouble();
                        contaDep.depositar(valorDep);
                    }
                    break;
                case 3:
                    System.out.print("Número da conta: ");
                    int numSaq = sc.nextInt();
                    Conta contaSaq = banco.buscarConta(numSaq);
                    if(contaSaq != null) {
                        System.out.print("Valor do saque: ");
                        double valorSaq = sc.nextDouble();
                        contaSaq.sacar(valorSaq);
                    }
                    break;
                case 4:
                    System.out.print("Número da conta: ");
                    int numCons = sc.nextInt();
                    Conta contaCons = banco.buscarConta(numCons);
                    if(contaCons != null) {
                        System.out.println("Saldo: R$ " + contaCons.getSaldo());
                    }
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while(opcao != 0);

        sc.close();
    }
}
