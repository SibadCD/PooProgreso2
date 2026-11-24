package usuarios;

public class Usuario {

    // ATRIBUTOS
    private String username;
    private String correo;

    // CONSTRUCTOR
    public Usuario(String username, String correo) {
        setUsername(username);
        setCorreo(correo);
    }

    // SET Y GET
    public void setUsername(String username) {
        // Si el username viene vacío se deja uno por defecto
        if (username == null || username.trim().isEmpty()) {
            this.username = "sin-username";
        } else {
            this.username = username;
        }
    }

    public String getUsername() {
        return username;
    }

    public void setCorreo(String correo) {
        // Si el correo viene vacío o no tiene @ se deja uno por defecto
        if (correo == null || correo.trim().isEmpty() || !correo.contains("@")) {
            this.correo = "sin-correo@demo.com";
        } else {
            this.correo = correo;
        }
    }

    public String getCorreo() {
        return correo;
    }

    // MÉTODO TODO PÚBLICO
    // Permisos que tiene cualquier usuario por ser usuario
    public String obtenerPermisos() {
        return "Permisos básicos: iniciar sesión y ver su perfil";
    }

    // Devuelve en un texto el username y el correo
    public String mostrarInformacion() {
        return "Usuario: " + username + " | Correo: " + correo;
    }
}
