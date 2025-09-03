package Locadora;


public class Carro extends Veiculo {
	
	private int quantidadePortas;

	public int getQuantidadePortas() {
		return quantidadePortas;
	}

	public void setQuantidadePortas(int quantidadePortas) {
		this.quantidadePortas = quantidadePortas;
	}

	@Override
	public double calcularAluguel(int dias) {
		double aluguel = getValorDiaria() * dias + 50.00; // Taxa fixa de limpeza
		return aluguel;
	}
}