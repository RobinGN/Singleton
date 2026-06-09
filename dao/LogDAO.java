package dao;

import dto.LogEventoDTO;
import java.util.List;

public interface LogDAO {
    void guardar(LogEventoDTO evento);
    List<String> listar();
}
