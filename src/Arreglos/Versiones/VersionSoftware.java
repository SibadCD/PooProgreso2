package versiones;

public class VersionSoftware {

    // ATRIBUTOS
    private String numero;
    private String fecha;
    private boolean estable;
    private int cantidadCambios;

    // CONSTRUCTOR
    public VersionSoftware(String numero, String fecha, boolean estable, int cantidadCambios) {
        setNumero(numero);
        setFecha(fecha);
        setEstable(estable);
        setCantidadCambios(cantidadCambios);
    }

    // SET Y GET
    public void setNumero(String numero) {
        // Si el número viene vacío se deja uno por defecto
        if (numero == null || numero.trim().isEmpty()) {
            this.numero = "Sin número";
        } else {
            this.numero = numero;
        }
    }

    public String getNumero() {
        return numero;
    }

    public void setFecha(String fecha) {
        // Si la fecha viene vacía se deja una por defecto
        if (fecha == null || fecha.trim().isEmpty()) {
            this.fecha = "Sin fecha";
        } else {
            this.fecha = fecha;
        }
    }

    public String getFecha() {
        return fecha;
    }

    public void setEstable(boolean estable) {
        this.estable = estable;
    }

    public boolean isEstable() {
        return estable;
    }

    public void setCantidadCambios(int cantidadCambios) {
        // Los cambios no pueden ser negativos, si lo son quedan en 0
        if (cantidadCambios < 0) {
            this.cantidadCambios = 0;
        } else {
            this.cantidadCambios = cantidadCambios;
        }
    }

    public int getCantidadCambios() {
        return cantidadCambios;
    }

    // MÉTODO TODO PÚBLICO
    // Devuelve en un texto los datos de la versión
    public String mostrarInformacion() {
        String estado = estable ? "Estable" : "No estable";
        return "Versión: " + numero + " | Fecha: " + fecha
                + " | " + estado + " | Cambios: " + cantidadCambios;
    }
}
