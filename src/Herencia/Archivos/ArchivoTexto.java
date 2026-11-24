package archivos;

public class ArchivoTexto extends Archivo {

    // ATRIBUTOS
    private int cantidadPalabras;

    // CONSTRUCTOR
    public ArchivoTexto(String nombre, double tamanoMB, int cantidadPalabras) {
        super(nombre, tamanoMB);
        setCantidadPalabras(cantidadPalabras);
    }

    // SET Y GET
    public void setCantidadPalabras(int cantidadPalabras) {
        // Las palabras no pueden ser negativas, si lo son quedan en 0
        if (cantidadPalabras < 0) {
            this.cantidadPalabras = 0;
        } else {
            this.cantidadPalabras = cantidadPalabras;
        }
    }

    public int getCantidadPalabras() {
        return cantidadPalabras;
    }

    // MÉTODO TODO PÚBLICO
    // El texto se comprime, así que ocupa la mitad de lo que pesa
    @Override
    public double calcularEspacioProcesado() {
        return getTamanoMB() * 0.5;
    }

    @Override
    public String mostrarInformacion() {
        return "[Texto] " + super.mostrarInformacion() + " | Palabras: " + cantidadPalabras;
    }
}
