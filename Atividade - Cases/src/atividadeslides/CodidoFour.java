package atividadeslides;

public class CodidoFour {
public static void main(String [] args) {
	
	int a = 300;
	int b = 50;
	int c = 20;
	int d = 5;
	int e = 2;
	int f = 1;
	
	String nome = "Lucas";
	
	int resultado = (a - b + c)* d /e + f;
	
	System.out.println("Meu nome é:" + nome);
	System.out.println("O resultado da operação é:" + resultado);
	System.out.println("A operação é: (" + a + " - " + b + " + " + c + ") * " + d +" / " + e + " +" + f);
	System.out.println("A operação completa é:" + resultado);
	System.out.println("O tamanho do resultado é:" + String.valueOf(resultado).length());
	System.out.println("A primeira letra do nome é:" + nome.charAt(0));
	System.out.println("O nome em maiúsculas é:" + nome.toUpperCase());
	
}
}
