package usuarios;

public class Desarrollador extends Usuario {

    // ATRIBUTOS
    private String lenguajePrincipal;

    // CONSTRUCTORES
    public Desarrollador(String username, String correo, String lenguajePrincipal) {
        super(username, correo);
        setLenguajePrincipal(lenguajePrincipal);
    }

    // Si no se indica el lenguaje, se crea con Java
    public Desarrollador(String username, String correo) {
        this(username, correo, "Java");
    }

    // SET Y GET
    public void setLenguajePrincipal(String lenguajePrincipal) {
        // Si el lenguaje viene vacío se deja uno por defecto
        if (lenguajePrincipal == null || lenguajePrincipal.trim().isEmpty()) {
            this.lenguajePrincipal = "Sin lenguaje";
        } else {
            this.lenguajePrincipal = lenguajePrincipal;
        }
    }

    public String getLenguajePrincipal() {
        return lenguajePrincipal;
    }

    // MÉTODO TODO PÚBLICO
    @Override
    public String obtenerPermisos() {
        return "Permisos de desarrollador: leer y modificar el código y subir cambios al repositorio";
    }

    @Override
    public String mostrarInformacion() {
        return "[Desarrollador] " + super.mostrarInformacion() + " | Lenguaje: " + lenguajePrincipal;
    }
}
