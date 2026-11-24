package empleados;

public class Programador extends Empleado {

    // ATRIBUTOS
    private String lenguaje;

    // CONSTRUCTOR
    // Con super se le pasan al padre los datos que comparten todos los empleados
    public Programador(String identificacion, String nombre, double salarioBase, String lenguaje) {
        super(identificacion, nombre, salarioBase);
        setLenguaje(lenguaje);
    }

    // SET Y GET
    public void setLenguaje(String lenguaje) {
        // Si el lenguaje viene vacío se deja uno por defecto
        if (lenguaje == null || lenguaje.trim().isEmpty()) {
            this.lenguaje = "Sin lenguaje";
        } else {
            this.lenguaje = lenguaje;
        }
    }

    public String getLenguaje() {
        return lenguaje;
    }

    // MÉTODO TODO PÚBLICO
    // El programador recibe el 15% de su salario base como bono
    @Override
    public double calcularBono() {
        return getSalarioBase() * 0.15;
    }

    @Override
    public String mostrarInformacion() {
        return "[Programador] " + super.mostrarInformacion() + " | Lenguaje: " + lenguaje;
    }
}
