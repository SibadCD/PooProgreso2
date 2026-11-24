package tareas;

public class Tarea {

    // ATRIBUTOS
    private String codigo;
    private String titulo;
    private double horasEstimadas;
    private boolean completada;

    // CONSTRUCTOR
    public Tarea(String codigo, String titulo, double horasEstimadas, boolean completada) {
        setCodigo(codigo);
        setTitulo(titulo);
        setHorasEstimadas(horasEstimadas);
        setCompletada(completada);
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

    public void setTitulo(String titulo) {
        // Si el título viene vacío se deja uno por defecto
        if (titulo == null || titulo.trim().isEmpty()) {
            this.titulo = "Sin título";
        } else {
            this.titulo = titulo;
        }
    }

    public String getTitulo() {
        return titulo;
    }

    public void setHorasEstimadas(double horasEstimadas) {
        // Las horas no pueden ser negativas, si lo son quedan en 0
        if (horasEstimadas < 0) {
            this.horasEstimadas = 0;
        } else {
            this.horasEstimadas = horasEstimadas;
        }
    }

    public double getHorasEstimadas() {
        return horasEstimadas;
    }

    public void setCompletada(boolean completada) {
        this.completada = completada;
    }

    public boolean isCompletada() {
        return completada;
    }

    // MÉTODO TODO PÚBLICO
    // Devuelve en un texto los datos de la tarea
    public String mostrarInformacion() {
        String estado = completada ? "Completada" : "Pendiente";
        return "Código: " + codigo + " | Título: " + titulo
                + " | Horas: " + horasEstimadas + " | Estado: " + estado;
    }
}
