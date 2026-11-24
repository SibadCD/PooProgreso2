package modulos;

public class MainModulos {
    public static void main(String[] args) {

        // CREAR LOS MÓDULOS
        Modulo[] modulos = new Modulo[5];
        modulos[0] = new Modulo("Autenticación", "Java", 100, true);
        modulos[1] = new Modulo("Inventario", "Java", 75, false);
        modulos[2] = new Modulo("Facturación", "Python", 100, true);
        modulos[3] = new Modulo("Reportes", "JavaScript", 40, false);
        modulos[4] = new Modulo("Notificaciones", "C#", 10, false);

        // ASIGNAR EL ARREGLO AL ANALIZADOR
        AnalizadorProyecto analizador = new AnalizadorProyecto(modulos);

        // EJECUTAR MÉTODOS
        System.out.println("--- Lista de módulos ---");
        System.out.println(analizador.listarModulos());

        System.out.println("Módulos terminados: " + analizador.contarTerminados());
        System.out.println("Progreso promedio: " + analizador.calcularProgresoPromedio() + "%");

        System.out.println("\n--- Búsqueda de Autenticación ---");
        Modulo encontrado = analizador.buscarModulo("Autenticación");
        if (encontrado != null) {
            System.out.println(encontrado.mostrarInformacion());
        } else {
            System.out.println("No se encontró el módulo");
        }

        System.out.println("\n--- Búsqueda de un módulo que no existe ---");
        Modulo noExiste = analizador.buscarModulo("Chat");
        if (noExiste != null) {
            System.out.println(noExiste.mostrarInformacion());
        } else {
            System.out.println("No se encontró el módulo");
        }

        // DESAFÍO
        System.out.println("\n--- Módulo con menor progreso ---");
        System.out.println(analizador.obtenerMenorProgreso().mostrarInformacion());

        // MODIFICAR UN SOLO OBJETO
        System.out.println("\n--- Antes de modificar ---");
        System.out.println(modulos[1].mostrarInformacion());
        modulos[1].setProgreso(100);
        modulos[1].setTerminado(true);
        System.out.println("--- Después de modificar ---");
        System.out.println(modulos[1].mostrarInformacion());

        // MOSTRAR NUEVAMENTE
        System.out.println("\nMódulos terminados ahora: " + analizador.contarTerminados());
        System.out.println("Progreso promedio ahora: " + analizador.calcularProgresoPromedio() + "%");

        // PRUEBA CON POSICIONES VACÍAS (null)
        System.out.println("\n--- Arreglo con posiciones vacías ---");
        Modulo[] parcial = new Modulo[6];
        parcial[0] = new Modulo("Login", "Java", 60, false);
        parcial[3] = new Modulo("Ayuda", "Java", 100, true);
        AnalizadorProyecto analizadorParcial = new AnalizadorProyecto(parcial);
        System.out.print(analizadorParcial.listarModulos());
        System.out.println("Progreso promedio: " + analizadorParcial.calcularProgresoPromedio() + "%");
    }
}
