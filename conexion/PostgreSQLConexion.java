package conexion;

import java.util.ArrayList;
import java.util.List;

public class PostgreSQLConexion implements Conexion {
    private static PostgreSQLConexion instancia;
    private final List<String> almacen = new ArrayList<>();

    private PostgreSQLConexion() { }

    public static PostgreSQLConexion getInstance() {
        if (instancia == null) {
            instancia = new PostgreSQLConexion();
        }
        return instancia;
    }

    @Override
    public void persistir(String contenido) {
        String sql = "INSERT INTO logs (evento) VALUES ('" + contenido + "')";
        System.out.println("[PostgreSQLConexion] persistir -> " + sql);
        almacen.add(contenido);
    }

    @Override
    public List<String> recuperar() {
        return new ArrayList<>(almacen);
    }
}
