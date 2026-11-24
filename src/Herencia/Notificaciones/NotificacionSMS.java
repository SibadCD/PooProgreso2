package notificaciones;

public class NotificacionSMS extends Notificacion {

    // ATRIBUTOS
    private String numeroTelefono;

    // CONSTRUCTOR
    public NotificacionSMS(String destinatario, String mensaje, String numeroTelefono) {
        super(destinatario, mensaje);
        setNumeroTelefono(numeroTelefono);
    }

    // SET Y GET
    public void setNumeroTelefono(String numeroTelefono) {
        // Si el número viene vacío se deja uno por defecto
        if (numeroTelefono == null || numeroTelefono.trim().isEmpty()) {
            this.numeroTelefono = "Sin número";
        } else {
            this.numeroTelefono = numeroTelefono;
        }
    }

    public String getNumeroTelefono() {
        return numeroTelefono;
    }

    // MÉTODO TODO PÚBLICO
    @Override
    public String generarMensaje() {
        return "[SMS] Al número " + numeroTelefono + " (" + getDestinatario() + "): " + getMensaje();
    }
}
