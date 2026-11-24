package usuarios;

public class MainUsuarios {
    public static void main(String[] args) {

        // CREAR LOS USUARIOS (la variable es Usuario pero el objeto es de cada hijo)
        Usuario u1 = new Administrador("admin1", "admin@demo.com");
        Usuario u2 = new Desarrollador("dev1", "dev@demo.com");
        Usuario u3 = new Cliente("cliente1", "cliente@demo.com");

        // CREAR EL SISTEMA Y AGREGAR LOS USUARIOS
        SistemaUsuarios sistema = new SistemaUsuarios();
        sistema.agregarUsuario(u1);
        sistema.agregarUsuario(u2);
        sistema.agregarUsuario(u3);

        // MOSTRAR TODOS LOS USUARIOS
        System.out.println("--- Usuarios del sistema ---");
        System.out.print(sistema.mostrarUsuarios());

        // PERMISOS DIFERENTES SEGÚN EL TIPO
        System.out.println("\n--- Permisos de cada usuario ---");
        System.out.println(u1.getUsername() + " -> " + u1.obtenerPermisos());
        System.out.println(u2.getUsername() + " -> " + u2.obtenerPermisos());
        System.out.println(u3.getUsername() + " -> " + u3.obtenerPermisos());

        // TIPO DE LA VARIABLE VS TIPO REAL DEL OBJETO
        System.out.println("\n--- Tipo real de cada objeto ---");
        System.out.println("u1 es Usuario pero en realidad es: " + u1.getClass().getSimpleName());
        System.out.println("u2 es Usuario pero en realidad es: " + u2.getClass().getSimpleName());
        System.out.println("u3 es Usuario pero en realidad es: " + u3.getClass().getSimpleName());

        // BÚSQUEDA POR USERNAME
        System.out.println("\n--- Búsqueda de dev1 ---");
        Usuario encontrado = sistema.buscarUsuario("dev1");
        if (encontrado != null) {
            System.out.println(encontrado.mostrarInformacion());
        } else {
            System.out.println("No se encontró el usuario");
        }

        System.out.println("\n--- Búsqueda de nadie ---");
        Usuario noExiste = sistema.buscarUsuario("nadie");
        if (noExiste != null) {
            System.out.println(noExiste.mostrarInformacion());
        } else {
            System.out.println("No se encontró el usuario");
        }

        // MODIFICAR UN SOLO OBJETO
        System.out.println("\n--- Antes de modificar ---");
        System.out.println(u3.mostrarInformacion());
        ((Cliente) u3).setPlan("Premium");
        System.out.println("--- Después de modificar ---");
        System.out.println(u3.mostrarInformacion());

        // DESAFÍO: AGREGAR UN NUEVO TIPO SIN TOCAR SistemaUsuarios
        System.out.println("\n--- Agregar un usuario de Soporte ---");
        Usuario u4 = new Soporte("soporte1", "soporte@demo.com", "Tarde");
        sistema.agregarUsuario(u4);
        System.out.print(sistema.mostrarUsuarios());
        System.out.println(u4.getUsername() + " -> " + u4.obtenerPermisos());

        // ELIMINAR UN USUARIO
        System.out.println("\n--- Eliminar a cliente1 ---");
        System.out.println("¿Se eliminó? " + sistema.eliminarUsuario("cliente1"));
        System.out.print(sistema.mostrarUsuarios());
        System.out.println("Cantidad de usuarios: " + sistema.getCantidadUsuarios());
        System.out.println("¿Se eliminó a nadie (no existe)? " + sistema.eliminarUsuario("nadie"));
    }
}
