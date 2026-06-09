package conexion;

import java.util.ArrayList;
import java.util.List;

public class ArchivoConexion implements Conexion {
    private static ArchivoConexion instancia;
    private final List<String> almacen = new ArrayList<>();

    private ArchivoConexion() { }

    public static ArchivoConexion getInstance() {
        if (instancia == null) {
            instancia = new ArchivoConexion();
        }
        return instancia;
    }

    @Override
    public void persistir(String contenido) {
        // Sin SQL: simplemente escribe una línea de texto.
        System.out.println("[ArchivoConexion]    persistir -> Escribiendo linea: " + contenido);
        almacen.add(contenido);
    }

    @Override
    public List<String> recuperar() {
        return new ArrayList<>(almacen);
    }
}
