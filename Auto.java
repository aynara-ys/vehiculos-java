package vehiculos;

public class Auto extends Vehiculo {

    public Auto(String marca, String modelo) {
        super(marca, modelo);
    }
//SIMULA ENCNEDER EL AUTO 
    @Override
    public void encender() {
        System.out.println("El auto " + getMarca() + " " + getModelo() + " está encendido. ¡Listo para conducir!");
    }
}
