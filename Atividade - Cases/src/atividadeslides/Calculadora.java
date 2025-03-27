package atividadeslides;

import java.util.Scanner;

public class Calculadora {
	
	    public static void main(String[] args) {
	        try (Scanner scanner = new Scanner(System.in)) {
	            System.out.println("Calculadora Básica");
	            System.out.println("Selecione a operação:");
	            System.out.println("1. Adição");
	            System.out.println("2. Subtração");
	            System.out.println("3. Multiplicação");
	            System.out.println("4. Divisão");
	            
	            int operacao = scanner.nextInt();
	            
	            System.out.print("Digite o primeiro número: ");
	            double num1 = scanner.nextDouble();
	            
	            System.out.print("Digite o segundo número: ");
	            double num2 = scanner.nextDouble();
	            
	            double resultado = 0;
	            boolean operacaoValida = true;
	            
	            switch (operacao) {
	                case 1 -> resultado = num1 + num2;
	                case 2 -> resultado = num1 - num2;
	                case 3 -> resultado = num1 * num2;
	                case 4 -> {
	                    if (num2 != 0) {
	                        resultado = num1 / num2;
	                    } else {
	                        System.out.println("Erro: Divisão por zero não é permitida.");
	                        operacaoValida = false;
	                    }
	                }
	                default -> {
	                    System.out.println("Operação inválida.");
	                    operacaoValida = false;
	                }
	            }
	            
	            if (operacaoValida) {
	                System.out.println("Resultado: " + resultado);
	            }
	        }
	    }
	}

