package factory;

import dao.ArchivoLogDAO;
import dao.LogDAO;
import dao.MySQLLogDAO;
import dao.PostgreSQLLogDAO;

// Centraliza la creación del DAO correcto segun el destino configurado.
public class LogDAOFactory {
    public static LogDAO crear(String tipo) {
        switch (tipo.toLowerCase()) {
            case "mysql":      return new MySQLLogDAO();
            case "postgresql": return new PostgreSQLLogDAO();
            case "archivo":    return new ArchivoLogDAO();
            default:
                throw new IllegalArgumentException("Tipo de destino no soportado: " + tipo);
        }
    }
}
