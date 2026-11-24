package modulos;

public class AnalizadorProyecto {

    // ATRIBUTOS
    private Modulo[] modulos;

    // CONSTRUCTOR
    // Recibe el arreglo de módulos ya creado fuera del analizador
    public AnalizadorProyecto(Modulo[] modulos) {
        this.modulos = modulos;
    }

    // SET Y GET
    public void setModulos(Modulo[] modulos) {
        this.modulos = modulos;
    }

    public Modulo[] getModulos() {
        return modulos;
    }

    // MÉTODO TODO PÚBLICO
    // Junta en un solo texto la información de todos los módulos que existan
    public String listarModulos() {
        String texto = "";
        for (int i = 0; i < modulos.length; i++) {
            // Si la posición está vacía se salta
            if (modulos[i] != null) {
                texto += modulos[i].mostrarInformacion() + "\n";
            }
        }
        return texto;
    }

    // Cuenta cuántos módulos ya están terminados
    public int contarTerminados() {
        int contador = 0;
        for (int i = 0; i < modulos.length; i++) {
            if (modulos[i] != null && modulos[i].isTerminado()) {
                contador++;
            }
        }
        return contador;
    }

    // Suma el progreso de los módulos que existen y lo divide para la cantidad real de módulos
    public double calcularProgresoPromedio() {
        int suma = 0;
        int cantidad = 0;
        for (int i = 0; i < modulos.length; i++) {
            if (modulos[i] != null) {
                suma += modulos[i].getProgreso();
                cantidad++;
            }
        }
        // Si no hay ningún módulo se devuelve 0 para no dividir para cero
        if (cantidad == 0) {
            return 0;
        }
        return (double) suma / cantidad;
    }

    // Busca un módulo por su nombre, si no lo encuentra devuelve null
    public Modulo buscarModulo(String nombre) {
        for (int i = 0; i < modulos.length; i++) {
            if (modulos[i] != null && modulos[i].getNombre().equals(nombre)) {
                return modulos[i];
            }
        }
        return null;
    }

    // DESAFÍO: devuelve el módulo que tiene el menor progreso
    public Modulo obtenerMenorProgreso() {
        Modulo menor = null;
        for (int i = 0; i < modulos.length; i++) {
            if (modulos[i] != null) {
                if (menor == null || modulos[i].getProgreso() < menor.getProgreso()) {
                    menor = modulos[i];
                }
            }
        }
        return menor;
    }
}
