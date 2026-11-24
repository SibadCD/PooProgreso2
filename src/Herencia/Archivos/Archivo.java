package archivos;

public class Archivo {

    // ATRIBUTOS
    private String nombre;
    private double tamanoMB;

    // CONSTRUCTOR
    public Archivo(String nombre, double tamanoMB) {
        setNombre(nombre);
        setTamanoMB(tamanoMB);
    }

    // SET Y GET
    public void setNombre(String nombre) {
        // Si el nombre viene vacío se deja uno por defecto
        if (nombre == null || nombre.trim().isEmpty()) {
            this.nombre = "Sin nombre";
        } else {
            this.nombre = nombre;
        }
    }

    public String getNombre() {
        return nombre;
    }

    public void setTamanoMB(double tamanoMB) {
        // El tamaño no puede ser negativo, si lo es queda en 0
        if (tamanoMB < 0) {
            this.tamanoMB = 0;
        } else {
            this.tamanoMB = tamanoMB;
        }
    }

    public double getTamanoMB() {
        return tamanoMB;
    }

    // MÉTODO TODO PÚBLICO
    // Espacio que ocupa un archivo general: lo mismo que pesa
    public double calcularEspacioProcesado() {
        return tamanoMB;
    }

    // Devuelve en un texto los datos del archivo
    public String mostrarInformacion() {
        return "Archivo: " + nombre + " | Tamaño: " + tamanoMB + " MB | Espacio procesado: "
                + calcularEspacioProcesado() + " MB";
    }
}
