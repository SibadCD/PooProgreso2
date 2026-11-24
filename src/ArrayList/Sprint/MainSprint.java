package sprint;

public class MainSprint {
    public static void main(String[] args) {

        // CREAR EL SPRINT
        Sprint sprint = new Sprint("Sprint 1");

        // CREAR LAS TAREAS (las crea el propio sprint)
        sprint.crearTarea("T01", "Diseñar la pantalla principal", 6);
        sprint.crearTarea("T02", "Programar el login", 8);
        sprint.crearTarea("T03", "Conectar la base de datos", 10.5);
        sprint.crearTarea("T04", "Hacer pruebas", 4);
        sprint.crearTarea("T05", "Escribir la documentación", 3);

        System.out.println("--- Tareas creadas ---");
        System.out.print(sprint.mostrarTareas());
        System.out.println("Cantidad de tareas: " + sprint.getCantidadTareas());

        // DESAFÍO: INTENTAR CREAR UN CÓDIGO REPETIDO
        System.out.println("\n--- Intentar crear T03 otra vez ---");
        boolean creada = sprint.crearTarea("T03", "Tarea repetida", 2);
        System.out.println("¿Se creó? " + creada);
        System.out.println("Cantidad de tareas: " + sprint.getCantidadTareas());

        // EJECUTAR MÉTODOS
        System.out.println("\nHoras pendientes al inicio: " + sprint.calcularHorasPendientes());
        System.out.println("Tareas completadas al inicio: " + sprint.contarCompletadas());

        System.out.println("\n--- Búsqueda de T02 ---");
        Tarea encontrada = sprint.buscarTarea("T02");
        if (encontrada != null) {
            System.out.println(encontrada.mostrarInformacion());
        } else {
            System.out.println("No se encontró la tarea");
        }

        System.out.println("\n--- Búsqueda de T99 ---");
        Tarea noExiste = sprint.buscarTarea("T99");
        if (noExiste != null) {
            System.out.println(noExiste.mostrarInformacion());
        } else {
            System.out.println("No se encontró la tarea");
        }

        // MODIFICAR UN SOLO OBJETO (completar una tarea)
        System.out.println("\n--- Antes de modificar ---");
        System.out.println(sprint.buscarTarea("T02").mostrarInformacion());
        sprint.completarTarea("T02");
        sprint.completarTarea("T04");
        System.out.println("--- Después de modificar ---");
        System.out.println(sprint.buscarTarea("T02").mostrarInformacion());

        // MOSTRAR NUEVAMENTE
        System.out.println("\nTareas completadas ahora: " + sprint.contarCompletadas());
        System.out.println("Horas pendientes ahora: " + sprint.calcularHorasPendientes());
        System.out.println("¿Se completó T99 (no existe)? " + sprint.completarTarea("T99"));

        // ELIMINAR UNA TAREA
        System.out.println("\n--- Eliminar T05 ---");
        System.out.println("¿Se eliminó? " + sprint.eliminarTarea("T05"));
        System.out.print(sprint.mostrarTareas());
        System.out.println("Cantidad de tareas: " + sprint.getCantidadTareas());
    }
}
