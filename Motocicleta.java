package vehiculos;

public class Motocicleta extends Vehiculo {

    public Motocicleta(String marca, String modelo) {
        super(marca, modelo);
    }
//SIMULA ENCENDER MOTOCICLETA 
    @Override
    public void encender() {
        System.out.println("La motocicleta " + getMarca() + " " + getModelo() + " ruge al encenderse.");
    }
}
