package usuarios;

import java.util.ArrayList;

public class SistemaUsuarios {

    // ATRIBUTOS
    // La lista es de tipo Usuario, por eso acepta cualquier hijo (Administrador, Cliente, etc.)
    private ArrayList<Usuario> usuarios;

    // CONSTRUCTOR
    public SistemaUsuarios() {
        usuarios = new ArrayList<>();
    }

    // SET Y GET
    public int getCantidadUsuarios() {
        return usuarios.size();
    }

    // MÉTODO TODO PÚBLICO
    // Mete en la lista un usuario que ya fue creado afuera, de cualquier tipo
    public void agregarUsuario(Usuario usuario) {
        if (usuario != null) {
            usuarios.add(usuario);
        }
    }

    // Busca un usuario por su username, si no existe devuelve null
    public Usuario buscarUsuario(String username) {
        for (Usuario u : usuarios) {
            if (u.getUsername().equals(username)) {
                return u;
            }
        }
        return null;
    }

    // Saca del sistema al usuario con ese username, devuelve true si lo sacó
    public boolean eliminarUsuario(String username) {
        Usuario encontrado = buscarUsuario(username);
        if (encontrado != null) {
            usuarios.remove(encontrado);
            return true;
        }
        return false;
    }

    // Arma un texto con todos los usuarios; cada uno responde según su tipo real
    public String mostrarUsuarios() {
        if (usuarios.isEmpty()) {
            return "El sistema no tiene usuarios";
        }
        String texto = "";
        for (Usuario u : usuarios) {
            texto += u.mostrarInformacion() + "\n";
        }
        return texto;
    }
}
