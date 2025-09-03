package Locadora;

public abstract class Veiculo {

	private String marca;
	private String modelo;
	private double valorDiaria;
	private String placa;
	private int ano;

	public String getMarca() {

		return marca;
	}

	public void setMarca(String marca) {

		this.marca = marca;
	}

	public String getModelo() {

		return modelo;
	}

	public void setModelo(String modelo) {

		this.modelo = modelo;
	}

	public double getValorDiaria() {

		return valorDiaria;
	}

	public void setvalordiaria(double valorDiaria) {

		this.valorDiaria = valorDiaria;
	}

	public int getAno() {

		return ano;
	}

	public void setValorDiaria(double valorDiaria) {
		this.valorDiaria = valorDiaria;
	}

	public void setAno(int ano) {

		this.ano = ano;
	}

	public String getPlaca() {

		return placa;
	}

	public void setPlaca(String placa) {

		this.placa = placa;
	}

	public abstract double calcularAluguel(int dias);
}