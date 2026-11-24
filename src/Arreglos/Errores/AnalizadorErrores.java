package errores;

public class AnalizadorErrores {

    // ATRIBUTOS
    private ErrorSoftware[] errores;

    // CONSTRUCTOR
    // Recibe el arreglo de errores ya creado fuera del analizador
    public AnalizadorErrores(ErrorSoftware[] errores) {
        this.errores = errores;
    }

    // SET Y GET
    public void setErrores(ErrorSoftware[] errores) {
        this.errores = errores;
    }

    public ErrorSoftware[] getErrores() {
        return errores;
    }

    // MÉTODO TODO PÚBLICO
    // Cuenta los errores que todavía no se han resuelto
    public int contarPendientes() {
        int contador = 0;
        for (int i = 0; i < errores.length; i++) {
            if (errores[i] != null && !errores[i].isResuelto()) {
                contador++;
            }
        }
        return contador;
    }

    // Busca un error por su código, si no lo encuentra devuelve null
    public ErrorSoftware buscarPorCodigo(String codigo) {
        for (int i = 0; i < errores.length; i++) {
            if (errores[i] != null && errores[i].getCodigo().equals(codigo)) {
                return errores[i];
            }
        }
        return null;
    }

    // Arma un texto con todos los errores de una severidad
    public String listarPorSeveridad(String severidad) {
        String texto = "";
        for (int i = 0; i < errores.length; i++) {
            if (errores[i] != null && errores[i].getSeveridad().equals(severidad)) {
                texto += errores[i].mostrarInformacion() + "\n";
            }
        }
        return texto;
    }

    // Cuenta cuántos errores hay de una severidad
    public int contarPorSeveridad(String severidad) {
        int contador = 0;
        for (int i = 0; i < errores.length; i++) {
            if (errores[i] != null && errores[i].getSeveridad().equals(severidad)) {
                contador++;
            }
        }
        return contador;
    }

    // DESAFÍO: devuelve el primer error pendiente que sea de severidad ALTA
    public ErrorSoftware obtenerPrimerPendienteAlta() {
        for (int i = 0; i < errores.length; i++) {
            if (errores[i] != null && !errores[i].isResuelto()
                    && errores[i].getSeveridad().equals("ALTA")) {
                return errores[i];
            }
        }
        return null;
    }
}
