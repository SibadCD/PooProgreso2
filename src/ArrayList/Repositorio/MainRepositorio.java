package repositorio;

public class MainRepositorio {
    public static void main(String[] args) {

        // CREAR EL REPOSITORIO
        Repositorio repositorio = new Repositorio("proyecto-ventas");

        // REGISTRAR LOS COMMITS (los crea el propio repositorio)
        repositorio.registrarCommit("C01", "Davis", "Primer commit del proyecto");
        repositorio.registrarCommit("C02", "Ana", "Agregar clase Usuario");
        repositorio.registrarCommit("C03", "Davis", "Agregar pantalla de login");
        repositorio.registrarCommit("C04", "Luis", "Corregir error en el registro");
        repositorio.registrarCommit("C05", "Davis", "Mejorar los mensajes de validación");
        repositorio.registrarCommit("C06", "Ana", "Actualizar el README");

        System.out.println("--- Historial ---");
        System.out.print(repositorio.mostrarHistorial());
        System.out.println("Cantidad de commits: " + repositorio.getCantidadCommits());

        // DESAFÍO: INTENTAR REGISTRAR UN CÓDIGO REPETIDO
        System.out.println("\n--- Intentar registrar C03 otra vez ---");
        boolean registrado = repositorio.registrarCommit("C03", "Luis", "Commit repetido");
        System.out.println("¿Se registró? " + registrado);
        System.out.println("Cantidad de commits: " + repositorio.getCantidadCommits());

        // EJECUTAR MÉTODOS
        System.out.println("\n--- Búsqueda de C04 ---");
        Commit encontrado = repositorio.buscarPorCodigo("C04");
        if (encontrado != null) {
            System.out.println(encontrado.mostrarInformacion());
        } else {
            System.out.println("No se encontró el commit");
        }

        System.out.println("\n--- Búsqueda de C99 ---");
        Commit noExiste = repositorio.buscarPorCodigo("C99");
        if (noExiste != null) {
            System.out.println(noExiste.mostrarInformacion());
        } else {
            System.out.println("No se encontró el commit");
        }

        System.out.println("\n--- Commits por autor ---");
        System.out.println("Davis: " + repositorio.contarPorAutor("Davis"));
        System.out.println("Ana: " + repositorio.contarPorAutor("Ana"));
        System.out.println("Luis: " + repositorio.contarPorAutor("Luis"));
        System.out.println("Pedro: " + repositorio.contarPorAutor("Pedro"));

        // MODIFICAR UN SOLO OBJETO
        System.out.println("\n--- Antes de modificar ---");
        System.out.println(repositorio.buscarPorCodigo("C06").mostrarInformacion());
        repositorio.buscarPorCodigo("C06").setDescripcion("Actualizar el README con instrucciones");
        System.out.println("--- Después de modificar ---");
        System.out.println(repositorio.buscarPorCodigo("C06").mostrarInformacion());

        // ELIMINAR EL ÚLTIMO COMMIT
        System.out.println("\n--- Eliminar el último commit ---");
        System.out.println("¿Se eliminó? " + repositorio.eliminarUltimoCommit());

        // MOSTRAR NUEVAMENTE
        System.out.println("\n--- Historial final ---");
        System.out.print(repositorio.mostrarHistorial());
        System.out.println("Cantidad de commits: " + repositorio.getCantidadCommits());
        System.out.println("Commits de Ana ahora: " + repositorio.contarPorAutor("Ana"));
    }
}
