package notificaciones;

// DESAFÍO: nueva clase hija que se agrega sin tocar GestorNotificaciones
public class NotificacionSlack extends Notificacion {

    // ATRIBUTOS
    private String canal;

    // CONSTRUCTOR
    public NotificacionSlack(String destinatario, String mensaje, String canal) {
        super(destinatario, mensaje);
        setCanal(canal);
    }

    // SET Y GET
    public void setCanal(String canal) {
        // Si el canal viene vacío se deja uno por defecto
        if (canal == null || canal.trim().isEmpty()) {
            this.canal = "#general";
        } else {
            this.canal = canal;
        }
    }

    public String getCanal() {
        return canal;
    }

    // MÉTODO TODO PÚBLICO
    @Override
    public String generarMensaje() {
        return "[SLACK] Canal " + canal + " | @" + getDestinatario() + ": " + getMensaje();
    }
}
