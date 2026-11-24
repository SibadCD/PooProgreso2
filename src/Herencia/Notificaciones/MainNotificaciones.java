package notificaciones;

public class MainNotificaciones {
    public static void main(String[] args) {

        // CREAR LAS NOTIFICACIONES (la variable es Notificacion pero el objeto es de cada hija)
        Notificacion n1 = new NotificacionEmail("ana@demo.com", "Tu pedido fue enviado", "Pedido en camino");
        Notificacion n2 = new NotificacionSMS("Luis", "Tu código de verificación es 4821", "0991234567");
        Notificacion n3 = new NotificacionPush("Marta", "Tienes una oferta nueva", "TiendaApp");
        Notificacion n4 = new Notificacion("Pedro", "Mensaje general sin tipo");

        // CREAR EL GESTOR Y AGREGAR LAS NOTIFICACIONES
        GestorNotificaciones gestor = new GestorNotificaciones();
        gestor.agregarNotificacion(n1);
        gestor.agregarNotificacion(n2);
        gestor.agregarNotificacion(n3);
        gestor.agregarNotificacion(n4);

        // MENSAJES GENERADOS DIFERENTES
        System.out.println("--- Mensaje de cada notificación ---");
        System.out.println(n1.generarMensaje());
        System.out.println(n2.generarMensaje());
        System.out.println(n3.generarMensaje());
        System.out.println(n4.generarMensaje());

        // LISTADO DESDE EL GESTOR
        System.out.println("\n--- Listado desde el gestor ---");
        System.out.print(gestor.mostrarNotificaciones());
        System.out.println("Cantidad de notificaciones: " + gestor.getCantidadNotificaciones());

        // MODIFICAR UN SOLO OBJETO
        System.out.println("\n--- Antes de modificar ---");
        System.out.println(n2.generarMensaje());
        ((NotificacionSMS) n2).setNumeroTelefono("0987654321");
        n2.setMensaje("Tu nuevo código es 7350");
        System.out.println("--- Después de modificar ---");
        System.out.println(n2.generarMensaje());

        // DESAFÍO: AGREGAR UN NUEVO TIPO SIN TOCAR GestorNotificaciones
        System.out.println("\n--- Agregar una notificación de Slack ---");
        Notificacion n5 = new NotificacionSlack("davis", "El despliegue terminó", "#proyectos");
        gestor.agregarNotificacion(n5);

        // MOSTRAR NUEVAMENTE
        System.out.print(gestor.mostrarNotificaciones());
        System.out.println("Cantidad de notificaciones: " + gestor.getCantidadNotificaciones());
    }
}
