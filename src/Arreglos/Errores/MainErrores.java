package errores;

public class MainErrores {
    public static void main(String[] args) {

        // CREAR LOS ERRORES
        ErrorSoftware[] errores = new ErrorSoftware[7];
        errores[0] = new ErrorSoftware("E01", "El login no valida la contraseña", "ALTA", false);
        errores[1] = new ErrorSoftware("E02", "El botón guardar no responde", "ALTA", true);
        errores[2] = new ErrorSoftware("E03", "Texto cortado en la pantalla de inicio", "BAJA", false);
        errores[3] = new ErrorSoftware("E04", "El reporte tarda mucho en cargar", "MEDIA", false);
        errores[4] = new ErrorSoftware("E05", "Error de ortografía en el menú", "BAJA", true);
        errores[5] = new ErrorSoftware("E06", "Se cierra la app al subir una foto", "ALTA", false);
        errores[6] = new ErrorSoftware("E07", "El filtro de fechas muestra datos repetidos", "MEDIA", true);

        // ASIGNAR EL ARREGLO AL ANALIZADOR
        AnalizadorErrores analizador = new AnalizadorErrores(errores);

        // EJECUTAR MÉTODOS
        System.out.println("Errores pendientes: " + analizador.contarPendientes());

        System.out.println("\n--- Conteo por severidad ---");
        System.out.println("ALTA: " + analizador.contarPorSeveridad("ALTA"));
        System.out.println("MEDIA: " + analizador.contarPorSeveridad("MEDIA"));
        System.out.println("BAJA: " + analizador.contarPorSeveridad("BAJA"));

        System.out.println("\n--- Listado de severidad ALTA ---");
        System.out.print(analizador.listarPorSeveridad("ALTA"));

        System.out.println("\n--- Listado de severidad MEDIA ---");
        System.out.print(analizador.listarPorSeveridad("MEDIA"));

        System.out.println("\n--- Búsqueda de E04 ---");
        ErrorSoftware encontrado = analizador.buscarPorCodigo("E04");
        if (encontrado != null) {
            System.out.println(encontrado.mostrarInformacion());
        } else {
            System.out.println("No se encontró el error");
        }

        System.out.println("\n--- Búsqueda de E99 ---");
        ErrorSoftware noExiste = analizador.buscarPorCodigo("E99");
        if (noExiste != null) {
            System.out.println(noExiste.mostrarInformacion());
        } else {
            System.out.println("No se encontró el error");
        }

        // DESAFÍO
        System.out.println("\n--- Primer error pendiente de severidad ALTA ---");
        System.out.println(analizador.obtenerPrimerPendienteAlta().mostrarInformacion());

        // MODIFICAR UN SOLO OBJETO
        System.out.println("\n--- Antes de modificar ---");
        System.out.println(errores[0].mostrarInformacion());
        errores[0].setResuelto(true);
        System.out.println("--- Después de modificar ---");
        System.out.println(errores[0].mostrarInformacion());

        // MOSTRAR NUEVAMENTE
        System.out.println("\nErrores pendientes ahora: " + analizador.contarPendientes());
        System.out.println("Primer pendiente de severidad ALTA ahora: "
                + analizador.obtenerPrimerPendienteAlta().mostrarInformacion());

        // PRUEBA CON POSICIONES VACÍAS (null)
        System.out.println("\n--- Arreglo con posiciones vacías ---");
        ErrorSoftware[] parcial = new ErrorSoftware[4];
        parcial[0] = new ErrorSoftware("P01", "Error de prueba", "ALTA", false);
        parcial[2] = new ErrorSoftware("P02", "Otro error de prueba", "MEDIA", true);
        AnalizadorErrores analizadorParcial = new AnalizadorErrores(parcial);
        System.out.println("Pendientes: " + analizadorParcial.contarPendientes());
        System.out.println("Cantidad de severidad ALTA: " + analizadorParcial.contarPorSeveridad("ALTA"));
    }
}
