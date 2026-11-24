package empleados;

public class Disenador extends Empleado {

    // ATRIBUTOS
    private int proyectosEntregados;

    // CONSTRUCTOR
    public Disenador(String identificacion, String nombre, double salarioBase, int proyectosEntregados) {
        super(identificacion, nombre, salarioBase);
        setProyectosEntregados(proyectosEntregados);
    }

    // SET Y GET
    public void setProyectosEntregados(int proyectosEntregados) {
        // Los proyectos no pueden ser negativos, si lo son quedan en 0
        if (proyectosEntregados < 0) {
            this.proyectosEntregados = 0;
        } else {
            this.proyectosEntregados = proyectosEntregados;
        }
    }

    public int getProyectosEntregados() {
        return proyectosEntregados;
    }

    // MÉTODO TODO PÚBLICO
    // El diseñador recibe $50 por cada proyecto entregado
    @Override
    public double calcularBono() {
        return proyectosEntregados * 50;
    }

    @Override
    public String mostrarInformacion() {
        return "[Diseñador] " + super.mostrarInformacion() + " | Proyectos entregados: " + proyectosEntregados;
    }
}
