package dto;

// Solo transporta datos, sin setters ni lógica de negocio.
public class LogEventoDTO {
    private final String mensaje;
    private final String nivel;
    private final String timestamp;
    private final String origen;

    public LogEventoDTO(String mensaje, String nivel, String timestamp, String origen) {
        this.mensaje = mensaje;
        this.nivel = nivel;
        this.timestamp = timestamp;
        this.origen = origen;
    }

    public String getMensaje()   { return mensaje; }
    public String getNivel()     { return nivel; }
    public String getTimestamp() { return timestamp; }
    public String getOrigen()    { return origen; }
}
