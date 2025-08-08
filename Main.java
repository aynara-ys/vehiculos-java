package vehiculos;
//CLASE PRINCIPAL 
public class Main {
    public static void main(String[] args) {  
// Se crean objetos Auto y Motocicleta 
        Vehiculo miAuto = new Auto("Toyota", "Corolla");
        Vehiculo miMoto = new Motocicleta("Yamaha", "R15");
//SE LLAMA AL METODO ENCENDER
        miAuto.encender(); // Polimorfismo
        miMoto.encender(); // Polimorfismo
    }
}

