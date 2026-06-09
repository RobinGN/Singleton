package logger;

import dao.LogDAO;
import dto.LogEventoDTO;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Logger {
    private static Logger instancia;
    private final LogDAO dao;
    private static final DateTimeFormatter FORMATO =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private Logger(LogDAO dao) {
        this.dao = dao;
    }

    public static Logger getInstance(LogDAO dao) {
        if (instancia == null) {
            instancia = new Logger(dao);
        }
        return instancia;
    }

    private String ahora() {
        return LocalDateTime.now().format(FORMATO);
    }

    public void info(String mensaje, String origen) {
        dao.guardar(new LogEventoDTO(mensaje, "INFO", ahora(), origen));
    }

    public void error(String mensaje, String origen) {
        dao.guardar(new LogEventoDTO(mensaje, "ERROR", ahora(), origen));
    }

    public void advertencia(String mensaje, String origen) {
        dao.guardar(new LogEventoDTO(mensaje, "ADVERTENCIA", ahora(), origen));
    }
}
