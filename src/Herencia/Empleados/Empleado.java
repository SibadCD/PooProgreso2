package empleados;

public class Empleado {

    // ATRIBUTOS
    private String identificacion;
    private String nombre;
    private double salarioBase;

    // CONSTRUCTOR
    public Empleado(String identificacion, String nombre, double salarioBase) {
        setIdentificacion(identificacion);
        setNombre(nombre);
        setSalarioBase(salarioBase);
    }

    // SET Y GET
    public void setIdentificacion(String identificacion) {
        // Si la identificación viene vacía se deja una por defecto
        if (identificacion == null || identificacion.trim().isEmpty()) {
            this.identificacion = "Sin identificación";
        } else {
            this.identificacion = identificacion;
        }
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setNombre(String nombre) {
        // Si el nombre viene vacío se deja uno por defecto
        if (nombre == null || nombre.trim().isEmpty()) {
            this.nombre = "Sin nombre";
        } else {
            this.nombre = nombre;
        }
    }

    public String getNombre() {
        return nombre;
    }

    public void setSalarioBase(double salarioBase) {
        // El salario no puede ser negativo, si lo es queda en 0
        if (salarioBase < 0) {
            this.salarioBase = 0;
        } else {
            this.salarioBase = salarioBase;
        }
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    // MÉTODO TODO PÚBLICO
    // Bono general de un empleado: el 5% de su salario base
    public double calcularBono() {
        return salarioBase * 0.05;
    }

    // Devuelve en un texto los datos del empleado y su bono
    public String mostrarInformacion() {
        return "ID: " + identificacion + " | Nombre: " + nombre
                + " | Salario base: $" + salarioBase + " | Bono: $" + calcularBono();
    }
}
