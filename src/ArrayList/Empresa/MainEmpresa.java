package empresa;

public class MainEmpresa {
    public static void main(String[] args) {

        // CREAR LOS PROYECTOS (antes de agregarlos a la empresa)
        Proyecto p1 = new Proyecto("P01", "Tienda en línea", 12000);
        Proyecto p2 = new Proyecto("P02", "App de delivery", 18500.50);
        Proyecto p3 = new Proyecto("P03", "Sistema de inventario", 9000);
        Proyecto p4 = new Proyecto("P04", "Página institucional", 4500);

        // CREAR LA EMPRESA
        EmpresaSoftware empresa = new EmpresaSoftware("Soluciones Tech");
        System.out.println("--- Empresa recién creada ---");
        System.out.println(empresa.mostrarProyectos());

        // AGREGAR LOS PROYECTOS
        empresa.agregarProyecto(p1);
        empresa.agregarProyecto(p2);
        empresa.agregarProyecto(p3);
        empresa.agregarProyecto(p4);

        System.out.println("\n--- Proyectos después de agregar ---");
        System.out.print(empresa.mostrarProyectos());
        System.out.println("Cantidad de proyectos: " + empresa.getCantidadProyectos());

        // EJECUTAR MÉTODOS
        System.out.println("\nPresupuesto total: $" + empresa.calcularPresupuestoTotal());

        System.out.println("\n--- Búsqueda de P03 ---");
        Proyecto encontrado = empresa.buscarProyecto("P03");
        if (encontrado != null) {
            System.out.println(encontrado.mostrarInformacion());
        } else {
            System.out.println("No se encontró el proyecto");
        }

        System.out.println("\n--- Búsqueda de P99 ---");
        Proyecto noExiste = empresa.buscarProyecto("P99");
        if (noExiste != null) {
            System.out.println(noExiste.mostrarInformacion());
        } else {
            System.out.println("No se encontró el proyecto");
        }

        // DESAFÍO
        System.out.println("\n--- Proyecto de mayor presupuesto ---");
        System.out.println(empresa.obtenerMayorPresupuesto().mostrarInformacion());

        // MODIFICAR UN SOLO OBJETO
        System.out.println("\n--- Antes de modificar ---");
        System.out.println(p4.mostrarInformacion());
        p4.setPresupuesto(25000);
        System.out.println("--- Después de modificar ---");
        System.out.println(p4.mostrarInformacion());

        // MOSTRAR NUEVAMENTE
        System.out.println("\nPresupuesto total ahora: $" + empresa.calcularPresupuestoTotal());
        System.out.println("Mayor presupuesto ahora: " + empresa.obtenerMayorPresupuesto().getNombre());

        // ELIMINAR UN PROYECTO
        System.out.println("\n--- Eliminar P02 ---");
        System.out.println("¿Se eliminó? " + empresa.eliminarProyecto("P02"));
        System.out.print(empresa.mostrarProyectos());
        System.out.println("Cantidad de proyectos: " + empresa.getCantidadProyectos());
        System.out.println("Presupuesto total: $" + empresa.calcularPresupuestoTotal());

        // EL PROYECTO SIGUE EXISTIENDO AUNQUE SALIÓ DE LA EMPRESA
        System.out.println("\n--- p2 después de salir de la empresa ---");
        System.out.println(p2.mostrarInformacion());
    }
}
