package notificaciones;

public class NotificacionPush extends Notificacion {

    // ATRIBUTOS
    private String aplicacion;

    // CONSTRUCTOR
    public NotificacionPush(String destinatario, String mensaje, String aplicacion) {
        super(destinatario, mensaje);
        setAplicacion(aplicacion);
    }

    // SET Y GET
    public void setAplicacion(String aplicacion) {
        // Si la aplicación viene vacía se deja una por defecto
        if (aplicacion == null || aplicacion.trim().isEmpty()) {
            this.aplicacion = "Sin aplicación";
        } else {
            this.aplicacion = aplicacion;
        }
    }

    public String getAplicacion() {
        return aplicacion;
    }

    // MÉTODO TODO PÚBLICO
    @Override
    public String generarMensaje() {
        return "[PUSH] Desde la app " + aplicacion + " para " + getDestinatario() + ": " + getMensaje();
    }
}
