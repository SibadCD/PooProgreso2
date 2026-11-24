package usuarios;

// DESAFÍO: nueva clase hija que se agrega sin tocar SistemaUsuarios
public class Soporte extends Usuario {

    // ATRIBUTOS
    private String turno;

    // CONSTRUCTORES
    public Soporte(String username, String correo, String turno) {
        super(username, correo);
        setTurno(turno);
    }

    // Si no se indica el turno, se crea con el turno de la mañana
    public Soporte(String username, String correo) {
        this(username, correo, "Mañana");
    }

    // SET Y GET
    public void setTurno(String turno) {
        // Solo se aceptan los turnos Mañana, Tarde o Noche, si no, queda Mañana
        if (turno != null && (turno.equals("Mañana") || turno.equals("Tarde") || turno.equals("Noche"))) {
            this.turno = turno;
        } else {
            this.turno = "Mañana";
        }
    }

    public String getTurno() {
        return turno;
    }

    // MÉTODO TODO PÚBLICO
    @Override
    public String obtenerPermisos() {
        return "Permisos de soporte: ver los tickets, responder a los clientes y reiniciar contraseñas";
    }

    @Override
    public String mostrarInformacion() {
        return "[Soporte] " + super.mostrarInformacion() + " | Turno: " + turno;
    }
}
