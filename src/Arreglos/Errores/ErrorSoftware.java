package errores;

public class ErrorSoftware {

    // ATRIBUTOS
    private String codigo;
    private String descripcion;
    private String severidad;
    private boolean resuelto;

    // CONSTRUCTOR
    public ErrorSoftware(String codigo, String descripcion, String severidad, boolean resuelto) {
        setCodigo(codigo);
        setDescripcion(descripcion);
        setSeveridad(severidad);
        setResuelto(resuelto);
    }

    // SET Y GET
    public void setCodigo(String codigo) {
        // Si el código viene vacío se deja uno por defecto
        if (codigo == null || codigo.trim().isEmpty()) {
            this.codigo = "Sin código";
        } else {
            this.codigo = codigo;
        }
    }

    public String getCodigo() {
        return codigo;
    }

    public void setDescripcion(String descripcion) {
        // Si la descripción viene vacía se deja una por defecto
        if (descripcion == null || descripcion.trim().isEmpty()) {
            this.descripcion = "Sin descripción";
        } else {
            this.descripcion = descripcion;
        }
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setSeveridad(String severidad) {
        // Solo se aceptan ALTA, MEDIA o BAJA, cualquier otra cosa queda en BAJA
        if (severidad != null && (severidad.equals("ALTA") || severidad.equals("MEDIA")
                || severidad.equals("BAJA"))) {
            this.severidad = severidad;
        } else {
            this.severidad = "BAJA";
        }
    }

    public String getSeveridad() {
        return severidad;
    }

    public void setResuelto(boolean resuelto) {
        this.resuelto = resuelto;
    }

    public boolean isResuelto() {
        return resuelto;
    }

    // MÉTODO TODO PÚBLICO
    // Devuelve en un texto los datos del error
    public String mostrarInformacion() {
        String estado = resuelto ? "Resuelto" : "Pendiente";
        return "Código: " + codigo + " | " + descripcion
                + " | Severidad: " + severidad + " | Estado: " + estado;
    }
}
