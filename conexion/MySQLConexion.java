package conexion;

import java.util.ArrayList;
import java.util.List;

public class MySQLConexion implements Conexion {
    private static MySQLConexion instancia;
    private final List<String> almacen = new ArrayList<>();

    private MySQLConexion() { }

    public static MySQLConexion getInstance() {
        if (instancia == null) {
            instancia = new MySQLConexion();
        }
        return instancia;
    }

    @Override
    public void persistir(String contenido) {
        String sql = "INSERT INTO logs VALUES ('" + contenido + "')";
        System.out.println("[MySQLConexion]      persistir -> " + sql);
        almacen.add(contenido);
    }

    @Override
    public List<String> recuperar() {
        return new ArrayList<>(almacen);
    }
}
