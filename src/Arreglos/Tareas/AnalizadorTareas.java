package tareas;

public class AnalizadorTareas {

    // ATRIBUTOS
    private Tarea[] tareas;

    // CONSTRUCTOR
    // Recibe el arreglo de tareas ya creado fuera del analizador
    public AnalizadorTareas(Tarea[] tareas) {
        this.tareas = tareas;
    }

    // SET Y GET
    public void setTareas(Tarea[] tareas) {
        this.tareas = tareas;
    }

    public Tarea[] getTareas() {
        return tareas;
    }

    // MÉTODO TODO PÚBLICO
    // Cuenta cuántas tareas ya están completadas
    public int contarCompletadas() {
        int contador = 0;
        for (int i = 0; i < tareas.length; i++) {
            if (tareas[i] != null && tareas[i].isCompletada()) {
                contador++;
            }
        }
        return contador;
    }

    // Suma las horas estimadas de todas las tareas
    public double calcularHorasTotales() {
        double total = 0;
        for (int i = 0; i < tareas.length; i++) {
            if (tareas[i] != null) {
                total += tareas[i].getHorasEstimadas();
            }
        }
        return total;
    }

    // Busca una tarea por su código, si no la encuentra devuelve null
    public Tarea buscarPorCodigo(String codigo) {
        for (int i = 0; i < tareas.length; i++) {
            if (tareas[i] != null && tareas[i].getCodigo().equals(codigo)) {
                return tareas[i];
            }
        }
        return null;
    }

    // Devuelve la tarea que más horas tiene, si no hay tareas devuelve null
    public Tarea obtenerTareaMayorDuracion() {
        Tarea mayor = null;
        for (int i = 0; i < tareas.length; i++) {
            if (tareas[i] != null) {
                if (mayor == null || tareas[i].getHorasEstimadas() > mayor.getHorasEstimadas()) {
                    mayor = tareas[i];
                }
            }
        }
        return mayor;
    }

    // DESAFÍO: calcula qué porcentaje de las tareas está completado
    public double calcularPorcentajeCompletadas() {
        int cantidad = 0;
        for (int i = 0; i < tareas.length; i++) {
            if (tareas[i] != null) {
                cantidad++;
            }
        }
        // Si no hay tareas se devuelve 0 para no dividir para cero
        if (cantidad == 0) {
            return 0;
        }
        return (contarCompletadas() * 100.0) / cantidad;
    }
}
