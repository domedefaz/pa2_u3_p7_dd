package ec.edu.uce.avanzada.domain.repository;

import java.util.List;
import ec.edu.uce.avanzada.domain.model.Cliente;

public interface ClienteRepository {
    void crear(Cliente cliente);

    Cliente buscarPorId(Integer id);

    List<Cliente> listarTodos();

    Cliente actualizar(Cliente cliente);

    void eliminar(Integer id);
}