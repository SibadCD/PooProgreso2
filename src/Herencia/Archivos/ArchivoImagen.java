package archivos;

public class ArchivoImagen extends Archivo {

    // ATRIBUTOS
    private String resolucion;

    // CONSTRUCTOR
    public ArchivoImagen(String nombre, double tamanoMB, String resolucion) {
        super(nombre, tamanoMB);
        setResolucion(resolucion);
    }

    // SET Y GET
    public void setResolucion(String resolucion) {
        // Si la resolución viene vacía se deja una por defecto
        if (resolucion == null || resolucion.trim().isEmpty()) {
            this.resolucion = "Sin resolución";
        } else {
            this.resolucion = resolucion;
        }
    }

    public String getResolucion() {
        return resolucion;
    }

    // MÉTODO TODO PÚBLICO
    // La imagen se optimiza, así que ocupa el 80% de lo que pesa
    @Override
    public double calcularEspacioProcesado() {
        return getTamanoMB() * 0.8;
    }

    @Override
    public String mostrarInformacion() {
        return "[Imagen] " + super.mostrarInformacion() + " | Resolución: " + resolucion;
    }
}
