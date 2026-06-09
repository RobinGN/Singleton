package dao;

import conexion.ArchivoConexion;
import conexion.Conexion;
import dto.LogEventoDTO;
import java.util.List;

public class ArchivoLogDAO implements LogDAO {
    private final Conexion conexion = ArchivoConexion.getInstance();

    @Override
    public void guardar(LogEventoDTO evento) {
        String contenido = "[" + evento.getNivel() + "] " + evento.getOrigen()
                + " - " + evento.getTimestamp() + " - " + evento.getMensaje();
        conexion.persistir(contenido);
    }

    @Override
    public List<String> listar() {
        return conexion.recuperar();
    }
}
