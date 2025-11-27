package trabalhobimestral2025;

public class Viatura extends Veiculo {
	private String tipo;

	public Viatura(String placa, String modelo, int velocidadeAtual, String tipo) throws VelocidadeExcedidaException {
		super(placa, modelo, velocidadeAtual);
		this.tipo = tipo;
	}

	@Override
	public void exibirInformacoes() {
		super.exibirInformacoes();
		System.out.println("Tipo: " + tipo + " (Isento de tarifa)");
	}
}
