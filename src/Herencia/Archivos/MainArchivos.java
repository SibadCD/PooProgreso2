package archivos;

public class MainArchivos {
    public static void main(String[] args) {

        // CREAR LOS ARCHIVOS (2 de cada tipo)
        Archivo a1 = new ArchivoTexto("informe.txt", 2, 1500);
        Archivo a2 = new ArchivoTexto("notas.txt", 1, 600);
        Archivo a3 = new ArchivoImagen("logo.png", 5, "1920x1080");
        Archivo a4 = new ArchivoImagen("portada.jpg", 8, "3840x2160");
        Archivo a5 = new ArchivoVideo("tutorial.mp4", 200, 15);
        Archivo a6 = new ArchivoVideo("demo.mp4", 120, 8.5);

        // CREAR EL REPOSITORIO Y AGREGAR LOS ARCHIVOS
        RepositorioArchivos repositorio = new RepositorioArchivos();
        repositorio.agregarArchivo(a1);
        repositorio.agregarArchivo(a2);
        repositorio.agregarArchivo(a3);
        repositorio.agregarArchivo(a4);
        repositorio.agregarArchivo(a5);
        repositorio.agregarArchivo(a6);

        // LISTADO POLIMÓRFICO
        System.out.println("--- Archivos del repositorio ---");
        System.out.print(repositorio.mostrarArchivos());

        // CÁLCULOS DIFERENTES
        System.out.println("\n--- Espacio procesado de cada archivo ---");
        System.out.println(a1.getNombre() + " (texto): " + a1.calcularEspacioProcesado() + " MB");
        System.out.println(a3.getNombre() + " (imagen): " + a3.calcularEspacioProcesado() + " MB");
        System.out.println(a5.getNombre() + " (video): " + a5.calcularEspacioProcesado() + " MB");

        // SUMA DE ESPACIO PROCESADO
        System.out.println("\nEspacio procesado total: " + repositorio.calcularEspacioProcesadoTotal() + " MB");

        // MODIFICAR UN SOLO OBJETO
        System.out.println("\n--- Antes de modificar ---");
        System.out.println(a5.mostrarInformacion());
        a5.setTamanoMB(300);
        System.out.println("--- Después de modificar ---");
        System.out.println(a5.mostrarInformacion());

        // MOSTRAR NUEVAMENTE
        System.out.println("\nEspacio procesado total ahora: " + repositorio.calcularEspacioProcesadoTotal() + " MB");

        // DESAFÍO: AGREGAR UN NUEVO TIPO SIN TOCAR RepositorioArchivos
        System.out.println("\n--- Agregar un archivo de audio ---");
        Archivo a7 = new ArchivoAudio("podcast.mp3", 50, 40);
        repositorio.agregarArchivo(a7);
        System.out.print(repositorio.mostrarArchivos());
        System.out.println("Cantidad de archivos: " + repositorio.getCantidadArchivos());
        System.out.println("Espacio procesado total con el audio: "
                + repositorio.calcularEspacioProcesadoTotal() + " MB");
    }
}
