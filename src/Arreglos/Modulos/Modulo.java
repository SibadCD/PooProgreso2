package modulos;

public class Modulo {

    // ATRIBUTOS
    private String nombre;
    private String lenguaje;
    private int progreso;
    private boolean terminado;

    // CONSTRUCTOR
    // Crea el módulo y usa los set para que los datos se revisen al momento
    public Modulo(String nombre, String lenguaje, int progreso, boolean terminado) {
        setNombre(nombre);
        setLenguaje(lenguaje);
        setProgreso(progreso);
        setTerminado(terminado);
    }

    // SET Y GET
    public void setNombre(String nombre) {
        // Si el nombre viene vacío se deja un nombre por defecto
        if (nombre == null || nombre.trim().isEmpty()) {
            this.nombre = "Sin nombre";
        } else {
            this.nombre = nombre;
        }
    }

    public String getNombre() {
        return nombre;
    }

    public void setLenguaje(String lenguaje) {
        // Si el lenguaje viene vacío se deja uno por defecto
        if (lenguaje == null || lenguaje.trim().isEmpty()) {
            this.lenguaje = "Sin lenguaje";
        } else {
            this.lenguaje = lenguaje;
        }
    }

    public String getLenguaje() {
        return lenguaje;
    }

    public void setProgreso(int progreso) {
        // El progreso solo puede estar entre 0 y 100, si no, queda en 0
        if (progreso < 0 || progreso > 100) {
            this.progreso = 0;
        } else {
            this.progreso = progreso;
        }
    }

    public int getProgreso() {
        return progreso;
    }

    public void setTerminado(boolean terminado) {
        this.terminado = terminado;
    }

    public boolean isTerminado() {
        return terminado;
    }

    // MÉTODO TODO PÚBLICO
    // Devuelve en un texto todos los datos del módulo
    public String mostrarInformacion() {
        String estado = terminado ? "Sí" : "No";
        return "Módulo: " + nombre + " | Lenguaje: " + lenguaje
                + " | Progreso: " + progreso + "% | Terminado: " + estado;
    }
}
