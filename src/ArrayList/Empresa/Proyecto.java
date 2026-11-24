package empresa;

public class Proyecto {

    // ATRIBUTOS
    private String codigo;
    private String nombre;
    private double presupuesto;

    // CONSTRUCTOR
    // El proyecto se crea solo, sin necesitar ninguna empresa
    public Proyecto(String codigo, String nombre, double presupuesto) {
        setCodigo(codigo);
        setNombre(nombre);
        setPresupuesto(presupuesto);
    }

    // SET Y GET
    public void setCodigo(String codigo) {
        // Si el código viene vacío se deja uno por defecto
        if (codigo == null || codigo.trim().isEmpty()) {
            this.codigo = "Sin código";
        } else {
            this.codigo = codigo;
        }
    }

    public String getCodigo() {
        return codigo;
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

    public void setPresupuesto(double presupuesto) {
        // El presupuesto no puede ser negativo, si lo es queda en 0
        if (presupuesto < 0) {
            this.presupuesto = 0;
        } else {
            this.presupuesto = presupuesto;
        }
    }

    public double getPresupuesto() {
        return presupuesto;
    }

    // MÉTODO TODO PÚBLICO
    // Devuelve en un texto los datos del proyecto
    public String mostrarInformacion() {
        return "Código: " + codigo + " | Nombre: " + nombre + " | Presupuesto: $" + presupuesto;
    }
}
