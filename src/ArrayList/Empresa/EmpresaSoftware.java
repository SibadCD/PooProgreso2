package empresa;

import java.util.ArrayList;

public class EmpresaSoftware {

    // ATRIBUTOS
    private String nombre;
    private ArrayList<Proyecto> proyectos;

    // CONSTRUCTOR
    // Al crear la empresa la lista de proyectos empieza vacía
    public EmpresaSoftware(String nombre) {
        setNombre(nombre);
        proyectos = new ArrayList<>();
    }

    // SET Y GET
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

    public int getCantidadProyectos() {
        return proyectos.size();
    }

    // MÉTODO TODO PÚBLICO
    // Mete en la lista un proyecto que ya fue creado afuera (no se crea uno nuevo aquí)
    public void agregarProyecto(Proyecto proyecto) {
        if (proyecto != null) {
            proyectos.add(proyecto);
        }
    }

    // Saca de la empresa el proyecto con ese código, devuelve true si lo sacó
    public boolean eliminarProyecto(String codigo) {
        Proyecto encontrado = buscarProyecto(codigo);
        if (encontrado != null) {
            proyectos.remove(encontrado);
            return true;
        }
        return false;
    }

    // Busca un proyecto por su código, si no existe devuelve null
    public Proyecto buscarProyecto(String codigo) {
        for (Proyecto p : proyectos) {
            if (p.getCodigo().equals(codigo)) {
                return p;
            }
        }
        return null;
    }

    // Suma el presupuesto de todos los proyectos
    public double calcularPresupuestoTotal() {
        double total = 0;
        for (Proyecto p : proyectos) {
            total += p.getPresupuesto();
        }
        return total;
    }

    // Arma un texto con todos los proyectos de la empresa
    public String mostrarProyectos() {
        if (proyectos.isEmpty()) {
            return "La empresa no tiene proyectos";
        }
        String texto = "";
        for (Proyecto p : proyectos) {
            texto += p.mostrarInformacion() + "\n";
        }
        return texto;
    }

    // DESAFÍO: devuelve el proyecto con el presupuesto más alto
    public Proyecto obtenerMayorPresupuesto() {
        Proyecto mayor = null;
        for (Proyecto p : proyectos) {
            if (mayor == null || p.getPresupuesto() > mayor.getPresupuesto()) {
                mayor = p;
            }
        }
        return mayor;
    }
}
