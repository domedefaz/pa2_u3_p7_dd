package ec.edu.uce.avanzada.application;

import java.util.List;
import ec.edu.uce.avanzada.domain.model.Cliente;
import ec.edu.uce.avanzada.domain.repository.ClienteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class ClienteService {

    @Inject
    ClienteRepository repository;

    @Transactional
    public void guardar(Cliente cliente) {
        repository.crear(cliente);
    }

    public Cliente buscarPorId(Integer id) {
        return repository.buscarPorId(id);
    }

    public List<Cliente> listar() {
        return repository.listarTodos();
    }

    @Transactional
    public Cliente actualizar(Cliente cliente) {
        return repository.actualizar(cliente);
    }

    @Transactional
    public void eliminar(Integer id) {
        repository.eliminar(id);
    }
}