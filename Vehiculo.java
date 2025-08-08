package vehiculos;
//CLASE BASE
public class Vehiculo {
    private String marca;
    private String modelo;

    public Vehiculo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }
//METODO GETTERS
    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }
//SOBREESCRITO EN CLASES HIJAS
    public void encender() {
        System.out.println("El vehículo se está encendiendo.");
    }
}
