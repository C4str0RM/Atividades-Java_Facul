package trabalhobimestral2025;

public abstract class Veiculo {
    protected String placa;
    protected String modelo;
    protected int velocidadeAtual;

    public Veiculo(String placa, String modelo, int velocidadeAtual) throws VelocidadeExcedidaException {
        if (velocidadeAtual > 100) {
            throw new VelocidadeExcedidaException(
                "Veículo " + placa + " excedeu a velocidade permitida: " + velocidadeAtual + " km/h"
            );
        }
        this.placa = placa;
        this.modelo = modelo;
        this.velocidadeAtual = velocidadeAtual;
    }

    public void exibirInformacoes() {
        System.out.println("Placa: " + placa + " | Modelo: " + modelo + " | Velocidade: " + velocidadeAtual + " km/h");
    }
}
