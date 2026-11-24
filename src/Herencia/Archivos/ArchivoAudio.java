package archivos;

// DESAFÍO: nueva clase hija que se agrega sin tocar RepositorioArchivos
public class ArchivoAudio extends Archivo {

    // ATRIBUTOS
    private double duracionMinutos;

    // CONSTRUCTOR
    public ArchivoAudio(String nombre, double tamanoMB, double duracionMinutos) {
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
    // El audio se comprime un poco: ocupa el 60% de lo que pesa
    @Override
    public double calcularEspacioProcesado() {
        return getTamanoMB() * 0.6;
    }

    @Override
    public String mostrarInformacion() {
        return "[Audio] " + super.mostrarInformacion() + " | Duración: " + duracionMinutos + " min";
    }
}
