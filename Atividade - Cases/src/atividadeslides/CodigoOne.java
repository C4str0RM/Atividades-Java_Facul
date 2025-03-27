package atividadeslides;


public class CodigoOne {
 public static void main (String [] args) {
	int nota1 = 8;
	int nota2 = 7;
	int nota3 = 9;
	
	double nota4 = 6.5;
	double nota5 = 2.5;
	double nota6 = 9.5;
	
	String aluno1 = "Maria";
	String aluno2 = "João";
	
	int soma1 = nota1 + nota2 + nota3;
	double soma2 = nota4 + nota5 + nota6;
	
	double media1 = soma1/3.0;
	double media2 = soma2/3.0;
	
	String status1 = (media1>=7)?"Aprovado(a)":"Reprovado(a)";
	String status2 = (media2>=7)?"Aprovado(a)":"Reprovado(a)";
	
	String feedback1 = (media1>=7)?"Parabéns, continue assim":"Precisa melhorar para passar";
	String feedback2 = (media2>=7)?"Parabéns, continue assim":"Precisa melhorar para passar";
	
	System.out.println("Nome do aluno:" + aluno1);
	System.out.println("Notas:" + nota1 +"," + nota2 +"," + nota3);
	System.out.println("Soma das notas:" + soma1);
	System.out.println("Média das notas:" + media1);
	System.out.println("Statu do aluno(a):" + status1);
	System.out.println("Feedback:" + feedback1);
	
	
	System.out.println("Nome do aluno:" + aluno2);
	System.out.println("Notas:" + nota4 +"," + nota5 +"," + nota6);
	System.out.println("Soma das notas:" + soma2);
	System.out.println("Média das notas:" + media2);
	System.out.println("Statu do aluno(a):" + status2);
	System.out.println("Feedback:" + feedback2);
	
	
	
	
	
	
}
}
