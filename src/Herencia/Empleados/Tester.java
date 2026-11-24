package empleados;

public class Tester extends Empleado {

    // ATRIBUTOS
    private int erroresEncontrados;

    // CONSTRUCTOR
    public Tester(String identificacion, String nombre, double salarioBase, int erroresEncontrados) {
        super(identificacion, nombre, salarioBase);
        setErroresEncontrados(erroresEncontrados);
    }

    // SET Y GET
    public void setErroresEncontrados(int erroresEncontrados) {
        // Los errores no pueden ser negativos, si lo son quedan en 0
        if (erroresEncontrados < 0) {
            this.erroresEncontrados = 0;
        } else {
            this.erroresEncontrados = erroresEncontrados;
        }
    }

    public int getErroresEncontrados() {
        return erroresEncontrados;
    }

    // MÉTODO TODO PÚBLICO
    // El tester recibe $10 por cada error que encontró
    @Override
    public double calcularBono() {
        return erroresEncontrados * 10;
    }

    @Override
    public String mostrarInformacion() {
        return "[Tester] " + super.mostrarInformacion() + " | Errores encontrados: " + erroresEncontrados;
    }
}
