public class GestorReservas {
    private Reserva[] reservas;
    private int contador;

    public GestorReservas(int capacidad) {
        reservas = new Reserva[capacidad];
        contador = 0;
    }

    public void agregarReserva(Reserva r) {
        if (contador < reservas.length) {
            reservas[contador] = r;
            contador++;
        } else {
            System.out.println("No hay más espacio en el gestor de reservas.");
        }
    }

    public void mostrarReservas() {
        double costoTotal = 0;
        for (int i = 0; i < contador; i++) {
            System.out.println(reservas[i].obtenerDetalles());

            if (reservas[i] instanceof Sala3D) {
                Sala3D s3d = (Sala3D) reservas[i];
                costoTotal += s3d.getCostoTotal();
            } else {
                costoTotal += reservas[i].getCostoBase();
            }
        }
        System.out.println("Costo total de todas las reservas: " + costoTotal);
    }
}