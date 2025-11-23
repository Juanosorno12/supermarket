package modelo.DAO;

import modelo.Producto;
import java.util.List;

public interface ProductoDAO {
    List<Producto> obtenerTodos() throws Exception;
    Producto buscarPorId(int id) throws Exception;
    int insertar(Producto p) throws Exception;
}