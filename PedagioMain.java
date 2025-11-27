package trabalhobimestral2025;

import java.util.*;

public class PedagioMain {
	public static void main(String[] args) {
		List<Veiculo> fila = new ArrayList<>();
		double totalArrecadado = 0.0;

		try {
			fila.add(new Carro("JKL3456", "Chevrolet Onix", 70));
			fila.add(new Viatura("XPT4821", "Toyota Hilux SW4", 95, "Polícia"));
			fila.add(new Caminhao("MNO7890", "Scania R450", 85, 6));
			fila.add(new Carro("BBB2222", "Volkswagen Gol", 95));
			fila.add(new Caminhao("NNN3456", "Iveco Stralis", 70, 3));
			fila.add(new Viatura("LMN6734", "Renault Duster", 80, "Polícia Rodoviária"));
			fila.add(new Viatura("QWE7456", "Mercedes-Benz Sprinter", 90, "Ambulância"));
			fila.add(new Carro("III9999", "Ford Ka", 65));
			fila.add(new Carro("ABC1234", "Fiat Argo", 80));
			fila.add(new Carro("AAA1111", "Toyota Corolla", 85));
			fila.add(new Viatura("PQR2345", "Renault Master", 60, "Bombeiro"));
			fila.add(new Carro("CCC3333", "Fiat Uno", 70));
			fila.add(new Caminhao("DEF5678", "Volvo FH", 90, 4));
			fila.add(new Viatura("BVC1298", "Fiat Ducato", 65, "Ambulância"));
			fila.add(new Carro("FGH5632", "Chevrolet Onix", 96));
			fila.add(new Caminhao("LLL5678", "Mercedes-Benz Actros", 95, 5));
			fila.add(new Carro("EEE5555", "Renault Kwid", 60));
			fila.add(new Viatura("ZTR9087", "Chevrolet S10", 75, "Bombeiros"));
			fila.add(new Carro("FFF6666", "Hyundai HB20", 90));
			fila.add(new Viatura("GHI9012", "Hilux SW4", 95, "Polícia"));
			fila.add(new Carro("GGG7777", "Peugeot 208", 80));
			fila.add(new Caminhao("PLQ6523", "Scania R450", 85, 6)); 
			fila.add(new Carro("FSV8944", "Nissan Versa", 99));
			fila.add(new Caminhao("MMM9012", "Volvo FH 540", 90, 4));
			fila.add(new Carro("JKP4721", "Citroën C3", 97));
			fila.add(new Carro("STU6789", "Honda Civic", 99));
			fila.add(new Caminhao("RTY8345", "MAN TGX", 101, 6)); 


		} catch (VelocidadeExcedidaException e) {
			System.out.println("⚠️ ALERTA: " + e.getMessage());
		}

		System.out.println("\n=== SIMULAÇÃO PEDÁGIO ===");
		System.out.println("\n-----------------------------------------------------------------------------------------");
		for (Veiculo v : fila) {
			v.exibirInformacoes();
			if (v instanceof Pagavel) {
				double tarifa = ((Pagavel) v).calcularTarifa();
				System.out.println("→ Tarifa: R$ " + tarifa);
				totalArrecadado += tarifa;
			} else {
				System.out.println("→ Isento de tarifa.");
			}
			System.out.println("-----------------------------------------------------------------------------------------");
		}

		System.out.println("💰 Total arrecadado: R$ " + totalArrecadado);
		System.out.println("🚦 Total de veículos que passaram: " + fila.size());
	}
}
