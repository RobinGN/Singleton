package conexion;

import java.util.List;

public interface Conexion {
    void persistir(String contenido);
    List<String> recuperar();
}
