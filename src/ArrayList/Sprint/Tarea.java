package sprint;

public class Tarea {

    // ATRIBUTOS
    private String codigo;
    private String titulo;
    private double horas;
    private boolean completada;

    // CONSTRUCTOR
    // Las tareas nuevas siempre empiezan como pendientes
    public Tarea(String codigo, String titulo, double horas) {
        setCodigo(codigo);
        setTitulo(titulo);
        setHoras(horas);
        this.completada = false;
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

    public void setHoras(double horas) {
        // Las horas no pueden ser negativas, si lo son quedan en 0
        if (horas < 0) {
            this.horas = 0;
        } else {
            this.horas = horas;
        }
    }

    public double getHoras() {
        return horas;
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
                + " | Horas: " + horas + " | Estado: " + estado;
    }
}
