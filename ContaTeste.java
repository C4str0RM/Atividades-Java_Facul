package segundobimestre.exercicio.excecao.contas;

import java.util.Scanner;

public class ContaTeste {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ContaBancaria conta = new ContaBancaria(300.0, 200.0);
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n══════════════════════════════════════");
            System.out.println("Olá, Bem Vindo(a)! Qual operação deseja fazer hoje?");
            System.out.println();
            System.out.println("╔════════ MENU BANCÁRIO ════════╗");
            System.out.println("║ 1 - Ver saldo                 ║");
            System.out.println("║ 2 - Ver Limite                ║");
            System.out.println("║ 3 - Ver saldo com limite      ║");
            System.out.println("║ 4 - Depositar                 ║");
            System.out.println("║ 5 - Sacar                     ║");
            System.out.println("║ 0 - Sair                      ║");
            System.out.println("╚═══════════════════════════════╝");
            System.out.println();
            System.out.print("Escolha uma opção ➤ ");

            opcao = sc.nextInt();
            System.out.println(); 
            try {
                switch (opcao) {
                    case 1:
                        System.out.println("📌 Saldo atual: R$ " + conta.getSaldo());
                        break;
                        
                    case 2:
                        System.out.println("📌 Limite disponível: R$ " + conta.getLimite());
                        break;

                    case 3:
                        System.out.println("📌 Saldo + Limite: R$ " + conta.getSaldoComLimite());
                        break;
                        
                    case 4:
                        System.out.print("💰 Digite o valor do depósito ➤ R$ ");
                        double valorDep = sc.nextDouble();
                        conta.depositar(valorDep);
                        System.out.println("✅ Depósito realizado com sucesso!");
                        break;
                        
                    case 5:
                        System.out.print("💸 Digite o valor do saque ➤ R$ ");
                        double valorSaq = sc.nextDouble();
                        if (conta.sacar(valorSaq)) {
                            System.out.println("✅ Saque realizado com sucesso!");
                        }
                        break;
                   
                    case 0:
                        System.out.println("👋 Encerrando... Obrigado por usar nosso sistema!");
                        break;
                    default:
                        System.out.println("⚠️ Opção inválida. Tente novamente.");
                }
            } catch (ContaException e) {
                System.out.println("❌ 4" + e.getMessage());
            }
        }

        sc.close();
    }
}
