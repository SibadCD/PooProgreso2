package desarrolladores;

public class MainDesarrolladores {
    public static void main(String[] args) {

        // CREAR LOS DESARROLLADORES (antes de crear el proyecto)
        Desarrollador d1 = new Desarrollador("D01", "Ana", "Backend", 20);
        Desarrollador d2 = new Desarrollador("D02", "Luis", "Frontend", 15);
        Desarrollador d3 = new Desarrollador("D03", "Marta", "Base de datos", 25.5);

        // CREAR EL PROYECTO
        Proyecto proyecto = new Proyecto("Sistema de ventas");

        // PROYECTO INICIALMENTE VACÍO
        System.out.println("--- Proyecto recién creado ---");
        System.out.println(proyecto.mostrarEquipo());
        System.out.println("Cantidad de desarrolladores: " + proyecto.getDesarrolladores().size());

        // AGREGAR LOS DESARROLLADORES
        proyecto.agregarDesarrollador(d1);
        proyecto.agregarDesarrollador(d2);
        proyecto.agregarDesarrollador(d3);

        System.out.println("\n--- Equipo después de agregar ---");
        System.out.print(proyecto.mostrarEquipo());
        System.out.println("Cantidad de desarrolladores: " + proyecto.getDesarrolladores().size());

        // EJECUTAR MÉTODOS
        System.out.println("\n--- Búsqueda de D02 ---");
        Desarrollador encontrado = proyecto.buscarDesarrollador("D02");
        if (encontrado != null) {
            System.out.println(encontrado.mostrarInformacion());
        } else {
            System.out.println("No se encontró el desarrollador");
        }

        System.out.println("\n--- Búsqueda de D99 ---");
        Desarrollador noExiste = proyecto.buscarDesarrollador("D99");
        if (noExiste != null) {
            System.out.println(noExiste.mostrarInformacion());
        } else {
            System.out.println("No se encontró el desarrollador");
        }

        System.out.println("\nTotal de horas: " + proyecto.calcularTotalHoras());

        // DESAFÍO
        System.out.println("\n--- Desarrollador con mayor carga ---");
        System.out.println(proyecto.obtenerMayorCarga().mostrarInformacion());

        // MODIFICAR UN SOLO OBJETO
        System.out.println("\n--- Antes de modificar ---");
        System.out.println(d1.mostrarInformacion());
        d1.setHorasAsignadas(40);
        System.out.println("--- Después de modificar ---");
        System.out.println(d1.mostrarInformacion());

        // MOSTRAR NUEVAMENTE
        System.out.println("\nTotal de horas ahora: " + proyecto.calcularTotalHoras());
        System.out.println("Mayor carga ahora: " + proyecto.obtenerMayorCarga().getNombre());

        // ELIMINAR UN DESARROLLADOR
        System.out.println("\n--- Eliminar a D02 ---");
        boolean eliminado = proyecto.eliminarDesarrollador("D02");
        System.out.println("¿Se eliminó? " + eliminado);
        System.out.println("Cantidad de desarrolladores: " + proyecto.getDesarrolladores().size());
        System.out.print(proyecto.mostrarEquipo());
        System.out.println("Total de horas: " + proyecto.calcularTotalHoras());

        // EL DESARROLLADOR SIGUE EXISTIENDO AUNQUE SALIÓ DEL PROYECTO
        System.out.println("\n--- d2 después de salir del proyecto ---");
        System.out.println(d2.mostrarInformacion());

        System.out.println("\n¿Se eliminó D99 (no existe)? " + proyecto.eliminarDesarrollador("D99"));
    }
}
