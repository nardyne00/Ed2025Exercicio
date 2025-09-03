package Locadora;

public class Moto extends Veiculo {
    private int cilindrada;

    public int getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(int cilindrada) {
        this.cilindrada = cilindrada;
    }

    @Override
    public double calcularAluguel(int dias) {
        double total = getValorDiaria() * dias;
        return total * 0.95; // desconto de 5%
    }
}
