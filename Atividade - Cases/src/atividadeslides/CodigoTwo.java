package atividadeslides;

public class CodigoTwo {
public static void main(String [] args) {
	
	double peso = 70.5;
	double altura = 1.75;
	String aluno = "João";
	double imc = peso/(altura*altura);
	String status = (imc >=18.5 && imc<=24.9)? "Peso normal":"Fora do peso normal";
	String feedback = (imc >=18.5 && imc<=24.9)? "Parabéns, mantenha seu peso!":"Consulte um nutricionista.";
	String personal = "Marcelo";
	String academia = "Masterfit";
	System.out.println("Nome do aluno:" + aluno);
	System.out.println("Peso:" + peso + "kg");
	System.out.println("Altura:" + altura + "m");
	System.out.println("IMC:" + imc);
	System.out.println("Status:" + status);
	System.out.println("Feedback:" + feedback);
	System.out.println("Personal:" + personal);
	System.out.println("Academia:" + academia);
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
}
