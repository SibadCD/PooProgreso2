package desarrolladores;

import java.util.ArrayList;

public class Proyecto {

    // ATRIBUTOS
    private String nombre;
    private ArrayList<Desarrollador> desarrolladores;

    // CONSTRUCTOR
    // Al crear el proyecto la lista de desarrolladores empieza vacía
    public Proyecto(String nombre) {
        setNombre(nombre);
        desarrolladores = new ArrayList<>();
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

    public ArrayList<Desarrollador> getDesarrolladores() {
        return desarrolladores;
    }

    // MÉTODO TODO PÚBLICO
    // Mete en la lista un desarrollador que ya fue creado afuera (no se crea uno nuevo aquí)
    public void agregarDesarrollador(Desarrollador desarrollador) {
        if (desarrollador != null) {
            desarrolladores.add(desarrollador);
        }
    }

    // Busca un desarrollador por su identificación, si no está devuelve null
    public Desarrollador buscarDesarrollador(String identificacion) {
        for (Desarrollador d : desarrolladores) {
            if (d.getIdentificacion().equals(identificacion)) {
                return d;
            }
        }
        return null;
    }

    // Saca del proyecto al desarrollador con esa identificación, devuelve true si lo sacó
    public boolean eliminarDesarrollador(String identificacion) {
        Desarrollador encontrado = buscarDesarrollador(identificacion);
        if (encontrado != null) {
            desarrolladores.remove(encontrado);
            return true;
        }
        return false;
    }

    // Suma las horas de todos los desarrolladores del proyecto
    public double calcularTotalHoras() {
        double total = 0;
        for (Desarrollador d : desarrolladores) {
            total += d.getHorasAsignadas();
        }
        return total;
    }

    // Arma un texto con todos los integrantes del equipo
    public String mostrarEquipo() {
        if (desarrolladores.isEmpty()) {
            return "El equipo está vacío";
        }
        String texto = "";
        for (Desarrollador d : desarrolladores) {
            texto += d.mostrarInformacion() + "\n";
        }
        return texto;
    }

    // DESAFÍO: devuelve el desarrollador con más horas asignadas
    public Desarrollador obtenerMayorCarga() {
        Desarrollador mayor = null;
        for (Desarrollador d : desarrolladores) {
            if (mayor == null || d.getHorasAsignadas() > mayor.getHorasAsignadas()) {
                mayor = d;
            }
        }
        return mayor;
    }
}
