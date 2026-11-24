package desarrolladores;

public class Desarrollador {

    // ATRIBUTOS
    private String identificacion;
    private String nombre;
    private String especialidad;
    private double horasAsignadas;

    // CONSTRUCTOR
    // El desarrollador se crea solo, sin necesitar ningún proyecto
    public Desarrollador(String identificacion, String nombre, String especialidad, double horasAsignadas) {
        setIdentificacion(identificacion);
        setNombre(nombre);
        setEspecialidad(especialidad);
        setHorasAsignadas(horasAsignadas);
    }

    // SET Y GET
    public void setIdentificacion(String identificacion) {
        // Si la identificación viene vacía se deja una por defecto
        if (identificacion == null || identificacion.trim().isEmpty()) {
            this.identificacion = "Sin identificación";
        } else {
            this.identificacion = identificacion;
        }
    }

    public String getIdentificacion() {
        return identificacion;
    }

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

    public void setEspecialidad(String especialidad) {
        // Si la especialidad viene vacía se deja una por defecto
        if (especialidad == null || especialidad.trim().isEmpty()) {
            this.especialidad = "Sin especialidad";
        } else {
            this.especialidad = especialidad;
        }
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setHorasAsignadas(double horasAsignadas) {
        // Las horas no pueden ser negativas, si lo son quedan en 0
        if (horasAsignadas < 0) {
            this.horasAsignadas = 0;
        } else {
            this.horasAsignadas = horasAsignadas;
        }
    }

    public double getHorasAsignadas() {
        return horasAsignadas;
    }

    // MÉTODO TODO PÚBLICO
    // Devuelve en un texto los datos del desarrollador
    public String mostrarInformacion() {
        return "ID: " + identificacion + " | Nombre: " + nombre
                + " | Especialidad: " + especialidad + " | Horas: " + horasAsignadas;
    }
}
