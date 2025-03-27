package atividadeslides;

public class CodigoThree {
public static void main(String [] args) {
	
	double principal = 1000.0;
	double taxadejurosAnual = 0.05;
	int anos = 10;
	String cliente = "Alice";
	String empresa = "MarkServer";
	String conclusão = "Agradecemos por investir em nossa empresa";
	String fim = "Gerente Danilo";
	
    double MontanteFinal = principal * Math.pow(1 + taxadejurosAnual, anos);
    
    System.out.println("Cliente:" + cliente);
    System.out.println("Investimento Inicial:" + principal);
    System.out.println("Taxa de Juros Anual:" + (taxadejurosAnual*100) + "%");
    System.out.println("Período:" + anos + "anos");
    System.out.println("Montante Final:" + MontanteFinal);
    System.out.println("Empresa:" + empresa);
    System.out.println("10/03/25," + conclusão);
    System.out.println("Att." + fim);
    
	
	
	
	
	
	
	
}
}
