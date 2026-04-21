public class Main {
    public static void main(String[] args) {
        Vehiculo vehiculo1 = new Auto ("Toyota","Corolla",4);
        Vehiculo vehiculo2 = new Moto("Honda", "Wave", 110);

        vehiculo1.mostrarDatos();
        System.out.println();

        vehiculo2.mostrarDatos();
    }
}