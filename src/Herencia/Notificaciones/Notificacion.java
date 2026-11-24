package notificaciones;

public class Notificacion {

    // ATRIBUTOS
    private String destinatario;
    private String mensaje;

    // CONSTRUCTOR
    public Notificacion(String destinatario, String mensaje) {
        setDestinatario(destinatario);
        setMensaje(mensaje);
    }

    // SET Y GET
    public void setDestinatario(String destinatario) {
        // Si el destinatario viene vacío se deja uno por defecto
        if (destinatario == null || destinatario.trim().isEmpty()) {
            this.destinatario = "Sin destinatario";
        } else {
            this.destinatario = destinatario;
        }
    }

    public String getDestinatario() {
        return destinatario;
    }

    public void setMensaje(String mensaje) {
        // Si el mensaje viene vacío se deja uno por defecto
        if (mensaje == null || mensaje.trim().isEmpty()) {
            this.mensaje = "Sin mensaje";
        } else {
            this.mensaje = mensaje;
        }
    }

    public String getMensaje() {
        return mensaje;
    }

    // MÉTODO TODO PÚBLICO
    // Mensaje general de una notificación, las hijas lo reemplazan con el suyo
    public String generarMensaje() {
        return "Notificación para " + destinatario + ": " + mensaje;
    }
}
