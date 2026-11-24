package sprint;

import java.util.ArrayList;

public class Sprint {

    // ATRIBUTOS
    private String nombre;
    private ArrayList<Tarea> tareas;

    // CONSTRUCTOR
    // Al crear el sprint la lista de tareas empieza vacía
    public Sprint(String nombre) {
        setNombre(nombre);
        tareas = new ArrayList<>();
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

    public int getCantidadTareas() {
        return tareas.size();
    }

    // MÉTODO TODO PÚBLICO
    // El sprint crea la tarea por dentro (por eso solo recibe datos sueltos, no un objeto Tarea)
    // DESAFÍO: si ya existe una tarea con ese código no la crea y devuelve false
    public boolean crearTarea(String codigo, String titulo, double horas) {
        if (buscarTarea(codigo) != null) {
            return false;
        }
        tareas.add(new Tarea(codigo, titulo, horas));
        return true;
    }

    // Marca como completada la tarea con ese código, devuelve true si la encontró
    public boolean completarTarea(String codigo) {
        Tarea tarea = buscarTarea(codigo);
        if (tarea != null) {
            tarea.setCompletada(true);
            return true;
        }
        return false;
    }

    // Busca una tarea por su código, si no existe devuelve null
    public Tarea buscarTarea(String codigo) {
        for (Tarea t : tareas) {
            if (t.getCodigo().equals(codigo)) {
                return t;
            }
        }
        return null;
    }

    // Cuenta cuántas tareas ya están completadas
    public int contarCompletadas() {
        int contador = 0;
        for (Tarea t : tareas) {
            if (t.isCompletada()) {
                contador++;
            }
        }
        return contador;
    }

    // Suma las horas de las tareas que todavía están pendientes
    public double calcularHorasPendientes() {
        double total = 0;
        for (Tarea t : tareas) {
            if (!t.isCompletada()) {
                total += t.getHoras();
            }
        }
        return total;
    }

    // Quita una tarea del sprint, devuelve true si la quitó
    public boolean eliminarTarea(String codigo) {
        Tarea tarea = buscarTarea(codigo);
        if (tarea != null) {
            tareas.remove(tarea);
            return true;
        }
        return false;
    }

    // Arma un texto con todas las tareas del sprint
    public String mostrarTareas() {
        if (tareas.isEmpty()) {
            return "El sprint no tiene tareas";
        }
        String texto = "";
        for (Tarea t : tareas) {
            texto += t.mostrarInformacion() + "\n";
        }
        return texto;
    }
}
