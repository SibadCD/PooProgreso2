package repositorio;

public class Commit {

    // ATRIBUTOS
    private String codigo;
    private String autor;
    private String descripcion;

    // CONSTRUCTOR
    public Commit(String codigo, String autor, String descripcion) {
        setCodigo(codigo);
        setAutor(autor);
        setDescripcion(descripcion);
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

    public void setAutor(String autor) {
        // Si el autor viene vacío se deja uno por defecto
        if (autor == null || autor.trim().isEmpty()) {
            this.autor = "Sin autor";
        } else {
            this.autor = autor;
        }
    }

    public String getAutor() {
        return autor;
    }

    public void setDescripcion(String descripcion) {
        // Si la descripción viene vacía se deja una por defecto
        if (descripcion == null || descripcion.trim().isEmpty()) {
            this.descripcion = "Sin descripción";
        } else {
            this.descripcion = descripcion;
        }
    }

    public String getDescripcion() {
        return descripcion;
    }

    // MÉTODO TODO PÚBLICO
    // Devuelve en un texto los datos del commit
    public String mostrarInformacion() {
        return "Commit " + codigo + " | Autor: " + autor + " | " + descripcion;
    }
}
