package archivos;

import java.util.ArrayList;

public class RepositorioArchivos {

    // ATRIBUTOS
    // La lista es de tipo Archivo, por eso acepta cualquier hijo
    private ArrayList<Archivo> archivos;

    // CONSTRUCTOR
    public RepositorioArchivos() {
        archivos = new ArrayList<>();
    }

    // SET Y GET
    public int getCantidadArchivos() {
        return archivos.size();
    }

    // MÉTODO TODO PÚBLICO
    // Mete en la lista un archivo que ya fue creado afuera, de cualquier tipo
    public void agregarArchivo(Archivo archivo) {
        if (archivo != null) {
            archivos.add(archivo);
        }
    }

    // Suma el espacio procesado de todos; cada archivo lo calcula según su tipo real
    public double calcularEspacioProcesadoTotal() {
        double total = 0;
        for (Archivo a : archivos) {
            total += a.calcularEspacioProcesado();
        }
        return total;
    }

    // Arma un texto con todos los archivos
    public String mostrarArchivos() {
        if (archivos.isEmpty()) {
            return "El repositorio no tiene archivos";
        }
        String texto = "";
        for (Archivo a : archivos) {
            texto += a.mostrarInformacion() + "\n";
        }
        return texto;
    }
}
