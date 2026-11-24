package empleados;

public class MainEmpleados {
    public static void main(String[] args) {

        // CREAR LOS EMPLEADOS (la variable es Empleado pero el objeto es de cada hijo)
        Empleado e1 = new Programador("E01", "Carlos", 1200, "Java");
        Empleado e2 = new Programador("E02", "Sofía", 1500, "Python");
        Empleado e3 = new Tester("E03", "Andrea", 1000, 25);
        Empleado e4 = new Disenador("E04", "Pablo", 1100, 4);

        // CREAR LA EMPRESA Y AGREGAR LOS EMPLEADOS
        EmpresaSoftware empresa = new EmpresaSoftware();
        empresa.agregarEmpleado(e1);
        empresa.agregarEmpleado(e2);
        empresa.agregarEmpleado(e3);
        empresa.agregarEmpleado(e4);

        // LISTADO POLIMÓRFICO
        System.out.println("--- Empleados de la empresa ---");
        System.out.print(empresa.mostrarEmpleados());

        // BONOS DIFERENTES
        System.out.println("\n--- Bono de cada empleado ---");
        System.out.println(e1.getNombre() + " (Programador): $" + e1.calcularBono());
        System.out.println(e2.getNombre() + " (Programador): $" + e2.calcularBono());
        System.out.println(e3.getNombre() + " (Tester): $" + e3.calcularBono());
        System.out.println(e4.getNombre() + " (Diseñador): $" + e4.calcularBono());

        // TOTAL DE BONOS
        System.out.println("\nTotal de bonos: $" + empresa.calcularTotalBonos());

        // MODIFICAR UN SOLO OBJETO
        System.out.println("\n--- Antes de modificar ---");
        System.out.println(e3.mostrarInformacion());
        ((Tester) e3).setErroresEncontrados(40);
        System.out.println("--- Después de modificar ---");
        System.out.println(e3.mostrarInformacion());

        // MOSTRAR NUEVAMENTE
        System.out.println("\nTotal de bonos ahora: $" + empresa.calcularTotalBonos());

        // DESAFÍO: AGREGAR UN NUEVO TIPO SIN TOCAR EmpresaSoftware
        System.out.println("\n--- Agregar un arquitecto ---");
        Empleado e5 = new ArquitectoSoftware("E05", "Valeria", 2000, 3);
        empresa.agregarEmpleado(e5);
        System.out.print(empresa.mostrarEmpleados());
        System.out.println("Bono de " + e5.getNombre() + ": $" + e5.calcularBono());
        System.out.println("Total de bonos con el arquitecto: $" + empresa.calcularTotalBonos());
        System.out.println("Cantidad de empleados: " + empresa.getCantidadEmpleados());
    }
}
