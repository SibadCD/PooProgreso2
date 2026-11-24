package tareas;

public class MainTareas {
    public static void main(String[] args) {

        // CREAR LAS TAREAS
        Tarea[] tareas = new Tarea[6];
        tareas[0] = new Tarea("T01", "Diseñar la base de datos", 8, true);
        tareas[1] = new Tarea("T02", "Crear pantalla de login", 5, true);
        tareas[2] = new Tarea("T03", "Programar el registro de usuarios", 12, false);
        tareas[3] = new Tarea("T04", "Hacer pruebas unitarias", 6.5, false);
        tareas[4] = new Tarea("T05", "Documentar el sistema", 4, false);
        tareas[5] = new Tarea("T06", "Subir el proyecto a GitHub", 1.5, false);

        // MARCAR UNA TAREA COMO COMPLETADA CON SET
        tareas[5].setCompletada(true);

        // ASIGNAR EL ARREGLO AL ANALIZADOR
        AnalizadorTareas analizador = new AnalizadorTareas(tareas);

        // EJECUTAR MÉTODOS
        System.out.println("--- Lista de tareas ---");
        for (int i = 0; i < tareas.length; i++) {
            System.out.println(tareas[i].mostrarInformacion());
        }

        System.out.println("\nTareas completadas: " + analizador.contarCompletadas());
        System.out.println("Horas totales: " + analizador.calcularHorasTotales());

        System.out.println("\n--- Búsqueda de T03 ---");
        Tarea encontrada = analizador.buscarPorCodigo("T03");
        if (encontrada != null) {
            System.out.println(encontrada.mostrarInformacion());
        } else {
            System.out.println("No se encontró la tarea");
        }

        System.out.println("\n--- Búsqueda de T99 ---");
        Tarea noExiste = analizador.buscarPorCodigo("T99");
        if (noExiste != null) {
            System.out.println(noExiste.mostrarInformacion());
        } else {
            System.out.println("No se encontró la tarea");
        }

        System.out.println("\n--- Tarea de mayor duración ---");
        System.out.println(analizador.obtenerTareaMayorDuracion().mostrarInformacion());

        // DESAFÍO
        System.out.println("\nPorcentaje de tareas completadas: "
                + analizador.calcularPorcentajeCompletadas() + "%");

        // MODIFICAR UN SOLO OBJETO
        System.out.println("\n--- Antes de modificar ---");
        System.out.println(tareas[2].mostrarInformacion());
        tareas[2].setCompletada(true);
        System.out.println("--- Después de modificar ---");
        System.out.println(tareas[2].mostrarInformacion());

        // MOSTRAR NUEVAMENTE
        System.out.println("\nTareas completadas ahora: " + analizador.contarCompletadas());
        System.out.println("Porcentaje ahora: " + analizador.calcularPorcentajeCompletadas() + "%");

        // PRUEBA SIN TAREAS
        System.out.println("\n--- Analizador sin tareas ---");
        AnalizadorTareas vacio = new AnalizadorTareas(new Tarea[3]);
        System.out.println("Tarea de mayor duración: " + vacio.obtenerTareaMayorDuracion());
    }
}
