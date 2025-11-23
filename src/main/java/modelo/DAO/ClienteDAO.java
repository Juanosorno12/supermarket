package modelo.DAO;

import modelo.Cliente;
import java.util.List;

public interface ClienteDAO {
    List<Cliente> obtenerTodos() throws Exception;
    Cliente buscarPorId(int id) throws Exception;
    int insertar(Cliente c) throws Exception;
}