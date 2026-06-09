package dao;

import conexion.Conexion;
import conexion.PostgreSQLConexion;
import dto.LogEventoDTO;
import java.util.List;

public class PostgreSQLLogDAO implements LogDAO {
    private final Conexion conexion = PostgreSQLConexion.getInstance();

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
