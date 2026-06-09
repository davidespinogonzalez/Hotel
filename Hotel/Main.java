package Hotel;

public class Main {

    public static void main(String[] args) {

        Habitacion habitacion1 = new Habitacion(
                "Doble",
                204,
                85.50);

        operativa_habitacion(habitacion1, 1);

        System.out.println("Precio estancia: "
                + habitacion1.calcularPrecioEstancia(3));

        habitacion1.liberar();
    }

    private static void operativa_habitacion(Habitacion habitacion1, int cantidad) {
        habitacion1.mostrarDatos();
        habitacion1.reservar();
    }
}