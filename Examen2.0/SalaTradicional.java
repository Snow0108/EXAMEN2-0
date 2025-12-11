public class SalaTradicional extends Reserva {
    private int duracionMin;

    public SalaTradicional(String codigo, String nombrePelicula, double costoBase, int duracionMin) {
        super(codigo, nombrePelicula, costoBase);
        this.duracionMin = duracionMin;
    }

    @Override
    public String obtenerDetalles() {
        return super.obtenerDetalles() + " - Duración: " + duracionMin + " min";
    }
}