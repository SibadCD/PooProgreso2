package versiones;

public class MainVersiones {
    public static void main(String[] args) {

        // CREAR LAS VERSIONES
        VersionSoftware[] versiones = new VersionSoftware[5];
        versiones[0] = new VersionSoftware("1.0", "2026-01-15", true, 25);
        versiones[1] = new VersionSoftware("1.1", "2026-02-20", false, 12);
        versiones[2] = new VersionSoftware("2.0", "2026-04-10", true, 48);
        versiones[3] = new VersionSoftware("2.1", "2026-06-05", false, 9);
        versiones[4] = new VersionSoftware("3.0", "2026-09-30", true, 36);

        // ASIGNAR EL ARREGLO AL ANALIZADOR
        AnalizadorVersiones analizador = new AnalizadorVersiones(versiones);

        // EJECUTAR MÉTODOS
        System.out.println("--- Historial de versiones ---");
        for (int i = 0; i < versiones.length; i++) {
            System.out.println(versiones[i].mostrarInformacion());
        }

        System.out.println("\nVersiones estables: " + analizador.contarEstables());
        System.out.println("Total de cambios: " + analizador.sumarCambios());

        System.out.println("\n--- Búsqueda de la versión 2.0 ---");
        VersionSoftware encontrada = analizador.buscarVersion("2.0");
        if (encontrada != null) {
            System.out.println(encontrada.mostrarInformacion());
        } else {
            System.out.println("No se encontró la versión");
        }

        System.out.println("\n--- Búsqueda de la versión 9.9 ---");
        VersionSoftware noExiste = analizador.buscarVersion("9.9");
        if (noExiste != null) {
            System.out.println(noExiste.mostrarInformacion());
        } else {
            System.out.println("No se encontró la versión");
        }

        System.out.println("\n--- Versión con más cambios ---");
        System.out.println(analizador.obtenerVersionMasCambios().mostrarInformacion());

        // DESAFÍO
        System.out.println("\nPromedio de cambios por versión: " + analizador.calcularPromedioCambios());

        // MODIFICAR UN SOLO OBJETO
        System.out.println("\n--- Antes de modificar ---");
        System.out.println(versiones[1].mostrarInformacion());
        versiones[1].setEstable(true);
        versiones[1].setCantidadCambios(60);
        System.out.println("--- Después de modificar ---");
        System.out.println(versiones[1].mostrarInformacion());

        // MOSTRAR NUEVAMENTE
        System.out.println("\nVersiones estables ahora: " + analizador.contarEstables());
        System.out.println("Total de cambios ahora: " + analizador.sumarCambios());
        System.out.println("Versión con más cambios ahora: "
                + analizador.obtenerVersionMasCambios().mostrarInformacion());
    }
}
