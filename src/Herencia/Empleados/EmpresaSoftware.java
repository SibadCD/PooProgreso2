package empleados;

import java.util.ArrayList;

public class EmpresaSoftware {

    // ATRIBUTOS
    // La lista es de tipo Empleado, por eso acepta cualquier hijo
    private ArrayList<Empleado> empleados;

    // CONSTRUCTOR
    public EmpresaSoftware() {
        empleados = new ArrayList<>();
    }

    // SET Y GET
    public int getCantidadEmpleados() {
        return empleados.size();
    }

    // MÉTODO TODO PÚBLICO
    // Mete en la lista un empleado que ya fue creado afuera, de cualquier tipo
    public void agregarEmpleado(Empleado empleado) {
        if (empleado != null) {
            empleados.add(empleado);
        }
    }

    // Busca un empleado por su identificación, si no existe devuelve null
    public Empleado buscarEmpleado(String identificacion) {
        for (Empleado e : empleados) {
            if (e.getIdentificacion().equals(identificacion)) {
                return e;
            }
        }
        return null;
    }

    // Suma los bonos de todos; cada empleado calcula el suyo según su tipo real
    public double calcularTotalBonos() {
        double total = 0;
        for (Empleado e : empleados) {
            total += e.calcularBono();
        }
        return total;
    }

    // Arma un texto con todos los empleados
    public String mostrarEmpleados() {
        if (empleados.isEmpty()) {
            return "La empresa no tiene empleados";
        }
        String texto = "";
        for (Empleado e : empleados) {
            texto += e.mostrarInformacion() + "\n";
        }
        return texto;
    }
}
