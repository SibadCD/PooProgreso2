package usuarios;

public class Cliente extends Usuario {

    // ATRIBUTOS
    private String plan;

    // CONSTRUCTORES
    public Cliente(String username, String correo, String plan) {
        super(username, correo);
        setPlan(plan);
    }

    // Si no se indica el plan, se crea con el plan Básico
    public Cliente(String username, String correo) {
        this(username, correo, "Básico");
    }

    // SET Y GET
    public void setPlan(String plan) {
        // Si el plan viene vacío se deja uno por defecto
        if (plan == null || plan.trim().isEmpty()) {
            this.plan = "Básico";
        } else {
            this.plan = plan;
        }
    }

    public String getPlan() {
        return plan;
    }

    // MÉTODO TODO PÚBLICO
    @Override
    public String obtenerPermisos() {
        return "Permisos de cliente: usar el sistema, ver sus compras y pedir soporte";
    }

    @Override
    public String mostrarInformacion() {
        return "[Cliente] " + super.mostrarInformacion() + " | Plan: " + plan;
    }
}
