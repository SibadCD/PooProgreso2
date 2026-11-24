package empleados;

// DESAFÍO: nueva clase hija que se agrega sin tocar EmpresaSoftware
public class ArquitectoSoftware extends Empleado {

    // ATRIBUTOS
    private int sistemasDisenados;

    // CONSTRUCTOR
    public ArquitectoSoftware(String identificacion, String nombre, double salarioBase, int sistemasDisenados) {
        super(identificacion, nombre, salarioBase);
        setSistemasDisenados(sistemasDisenados);
    }

    // SET Y GET
    public void setSistemasDisenados(int sistemasDisenados) {
        // Los sistemas no pueden ser negativos, si lo son quedan en 0
        if (sistemasDisenados < 0) {
            this.sistemasDisenados = 0;
        } else {
            this.sistemasDisenados = sistemasDisenados;
        }
    }

    public int getSistemasDisenados() {
        return sistemasDisenados;
    }

    // MÉTODO TODO PÚBLICO
    // El arquitecto recibe el 25% de su salario base más $100 por cada sistema diseñado
    @Override
    public double calcularBono() {
        return getSalarioBase() * 0.25 + sistemasDisenados * 100;
    }

    @Override
    public String mostrarInformacion() {
        return "[Arquitecto] " + super.mostrarInformacion() + " | Sistemas diseñados: " + sistemasDisenados;
    }
}
