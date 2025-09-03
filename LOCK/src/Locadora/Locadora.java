package Locadora;

import java.util.ArrayList;

public class Locadora {
    public static void main(String[] args) {
        ArrayList<Veiculo> frota = new ArrayList<>();
        
        Carro c1 = new Carro();
        c1.setAno(2023);
        c1.setModelo("Corolla");
        c1.setMarca("Toyota");
        c1.setPlaca("OTM2X33");
        c1.setQuantidadePortas(4);
        c1.setValorDiaria(50);
        
        
        Moto m1 = new Moto();
        m1.setAno(2025);
        m1.setCilindrada(600);
        m1.setMarca("Honda");
        m1.setModelo("Hornet");
        m1.setPlaca("OIW2W43");
        m1.setValorDiaria(100.0);
        
        Caminhao cm1 = new Caminhao();
        cm1.setAno(2020);
        cm1.setMarca("Volvo");
        cm1.setModelo("FH");
        cm1.setPlaca("JKL-9876");
        cm1.setCapacidadeCarga(20.0);
        cm1.setValorDiaria(200.0);
        
        
        

        // Criando veículos de tipos diferentes
        frota.add(c1);
        frota.add(m1);
        frota.add(cm1);

        int dias = 5;

        // Polimorfismo em ação!
        for (Veiculo v : frota) {
            System.out.println("Modelo: " + v.getModelo() +
                               " | Placa: " + v.getPlaca() +
                               " | Aluguel (" + dias + " dias): R$ " + v.calcularAluguel(dias));
        }
    }
}
