package archivos;

public class ArchivoVideo extends Archivo {

    // ATRIBUTOS
    private double duracionMinutos;

    // CONSTRUCTOR
    public ArchivoVideo(String nombre, double tamanoMB, double duracionMinutos) {
        super(nombre, tamanoMB);
        setDuracionMinutos(duracionMinutos);
    }

    // SET Y GET
    public void setDuracionMinutos(double duracionMinutos) {
        // La duración no puede ser negativa, si lo es queda en 0
        if (duracionMinutos < 0) {
            this.duracionMinutos = 0;
        } else {
            this.duracionMinutos = duracionMinutos;
        }
    }

    public double getDuracionMinutos() {
        return duracionMinutos;
    }

    // MÉTODO TODO PÚBLICO
    // El video necesita espacio extra para procesarse: el 120% de lo que pesa
    @Override
    public double calcularEspacioProcesado() {
        return getTamanoMB() * 1.2;
    }

    @Override
    public String mostrarInformacion() {
        return "[Video] " + super.mostrarInformacion() + " | Duración: " + duracionMinutos + " min";
    }
}
