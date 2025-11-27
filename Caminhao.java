package trabalhobimestral2025;

public class Caminhao extends Veiculo implements Pagavel {
	private int eixos;

	public Caminhao(String placa, String modelo, int velocidadeAtual, int eixos) throws VelocidadeExcedidaException {
		super(placa, modelo, velocidadeAtual);
		this.eixos = eixos;
	}

	@Override
	public double calcularTarifa() {
		return 7.0 * eixos; 
	}

	@Override
	public void exibirInformacoes() {
		super.exibirInformacoes();
		System.out.println("Eixos: " + eixos);
	}
}
