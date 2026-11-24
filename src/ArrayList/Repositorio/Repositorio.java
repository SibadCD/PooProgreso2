package repositorio;

import java.util.ArrayList;

public class Repositorio {

    // ATRIBUTOS
    private String nombre;
    private ArrayList<Commit> commits;

    // CONSTRUCTOR
    // Al crear el repositorio el historial empieza vacío
    public Repositorio(String nombre) {
        setNombre(nombre);
        commits = new ArrayList<>();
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

    public int getCantidadCommits() {
        return commits.size();
    }

    // MÉTODO TODO PÚBLICO
    // El repositorio crea el commit por dentro (por eso solo recibe datos sueltos)
    // DESAFÍO: si ya existe un commit con ese código no lo crea y devuelve false
    public boolean registrarCommit(String codigo, String autor, String descripcion) {
        if (buscarPorCodigo(codigo) != null) {
            return false;
        }
        commits.add(new Commit(codigo, autor, descripcion));
        return true;
    }

    // Quita el último commit del historial, devuelve true si había alguno
    public boolean eliminarUltimoCommit() {
        if (commits.isEmpty()) {
            return false;
        }
        // size() - 1 es la posición del último elemento
        commits.remove(commits.size() - 1);
        return true;
    }

    // Busca un commit por su código, si no existe devuelve null
    public Commit buscarPorCodigo(String codigo) {
        for (Commit c : commits) {
            if (c.getCodigo().equals(codigo)) {
                return c;
            }
        }
        return null;
    }

    // Cuenta cuántos commits hizo un autor
    public int contarPorAutor(String autor) {
        int contador = 0;
        for (Commit c : commits) {
            if (c.getAutor().equals(autor)) {
                contador++;
            }
        }
        return contador;
    }

    // Arma un texto con todo el historial de commits
    public String mostrarHistorial() {
        if (commits.isEmpty()) {
            return "El historial está vacío";
        }
        String texto = "";
        for (Commit c : commits) {
            texto += c.mostrarInformacion() + "\n";
        }
        return texto;
    }
}
