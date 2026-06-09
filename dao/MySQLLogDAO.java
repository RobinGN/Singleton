package dao;

import conexion.Conexion;
import conexion.MySQLConexion;
import dto.LogEventoDTO;
import java.util.List;

public class MySQLLogDAO implements LogDAO {
    private final Conexion conexion = MySQLConexion.getInstance();

    @Override
    public void guardar(LogEventoDTO evento) {
        String contenido = evento.getNivel() + ", " + evento.getOrigen()
                + ", " + evento.getTimestamp() + ", " + evento.getMensaje();
        conexion.persistir(contenido);
    }

    @Override
    public List<String> listar() {
        return conexion.recuperar();
    }
}
