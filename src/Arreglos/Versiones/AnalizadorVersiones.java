package versiones;

public class AnalizadorVersiones {

    // ATRIBUTOS
    private VersionSoftware[] versiones;

    // CONSTRUCTOR
    // Recibe el arreglo de versiones ya creado fuera del analizador
    public AnalizadorVersiones(VersionSoftware[] versiones) {
        this.versiones = versiones;
    }

    // SET Y GET
    public void setVersiones(VersionSoftware[] versiones) {
        this.versiones = versiones;
    }

    public VersionSoftware[] getVersiones() {
        return versiones;
    }

    // MÉTODO TODO PÚBLICO
    // Cuenta cuántas versiones son estables
    public int contarEstables() {
        int contador = 0;
        for (int i = 0; i < versiones.length; i++) {
            if (versiones[i] != null && versiones[i].isEstable()) {
                contador++;
            }
        }
        return contador;
    }

    // Busca una versión por su número, si no existe devuelve null
    public VersionSoftware buscarVersion(String numero) {
        for (int i = 0; i < versiones.length; i++) {
            if (versiones[i] != null && versiones[i].getNumero().equals(numero)) {
                return versiones[i];
            }
        }
        return null;
    }

    // Devuelve la versión que más cambios tiene, si no hay versiones devuelve null
    public VersionSoftware obtenerVersionMasCambios() {
        VersionSoftware mayor = null;
        for (int i = 0; i < versiones.length; i++) {
            if (versiones[i] != null) {
                if (mayor == null || versiones[i].getCantidadCambios() > mayor.getCantidadCambios()) {
                    mayor = versiones[i];
                }
            }
        }
        return mayor;
    }

    // Suma los cambios de todas las versiones
    public int sumarCambios() {
        int total = 0;
        for (int i = 0; i < versiones.length; i++) {
            if (versiones[i] != null) {
                total += versiones[i].getCantidadCambios();
            }
        }
        return total;
    }

    // DESAFÍO: calcula el promedio de cambios por versión
    public double calcularPromedioCambios() {
        int cantidad = 0;
        for (int i = 0; i < versiones.length; i++) {
            if (versiones[i] != null) {
                cantidad++;
            }
        }
        // Si no hay versiones se devuelve 0 para no dividir para cero
        if (cantidad == 0) {
            return 0;
        }
        return (double) sumarCambios() / cantidad;
    }
}
