package usuarios;

public class Administrador extends Usuario {

    // ATRIBUTOS
    private int nivelAdministracion;

    // CONSTRUCTORES
    // Con super se le pasan al padre el username y el correo
    public Administrador(String username, String correo, int nivelAdministracion) {
        super(username, correo);
        setNivelAdministracion(nivelAdministracion);
    }

    // Si no se indica el nivel, se crea con nivel 1
    public Administrador(String username, String correo) {
        this(username, correo, 1);
    }

    // SET Y GET
    public void setNivelAdministracion(int nivelAdministracion) {
        // El nivel va de 1 a 5, si no, queda en 1
        if (nivelAdministracion < 1 || nivelAdministracion > 5) {
            this.nivelAdministracion = 1;
        } else {
            this.nivelAdministracion = nivelAdministracion;
        }
    }

    public int getNivelAdministracion() {
        return nivelAdministracion;
    }

    // MÉTODO TODO PÚBLICO
    // Los permisos del administrador reemplazan a los del padre
    @Override
    public String obtenerPermisos() {
        return "Permisos de administrador: crear, editar y eliminar usuarios, y configurar el sistema";
    }

    // Se reutiliza lo del padre y se le suma el nivel
    @Override
    public String mostrarInformacion() {
        return "[Administrador] " + super.mostrarInformacion() + " | Nivel: " + nivelAdministracion;
    }
}
