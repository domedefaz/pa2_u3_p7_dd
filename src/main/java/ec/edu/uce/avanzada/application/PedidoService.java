package ec.edu.uce.avanzada.application;

import java.util.List;
import ec.edu.uce.avanzada.domain.model.Pedido;
import ec.edu.uce.avanzada.domain.repository.PedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class PedidoService {

    @Inject
    PedidoRepository repository;

    @Transactional
    public void guardar(Pedido pedido) {
        repository.crear(pedido);
    }

    public Pedido buscarPorId(Integer id) {
        return repository.buscarPorId(id);
    }

    public List<Pedido> listar() {
        return repository.listarTodos();
    }

    @Transactional
    public Pedido actualizar(Pedido pedido) {
        return repository.actualizar(pedido);
    }

    @Transactional
    public void eliminar(Integer id) {
        repository.eliminar(id);
    }
}