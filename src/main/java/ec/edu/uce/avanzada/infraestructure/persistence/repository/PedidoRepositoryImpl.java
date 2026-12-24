package ec.edu.uce.avanzada.infraestructure.persistence.repository;

import java.util.List;
import ec.edu.uce.avanzada.domain.model.Pedido;
import ec.edu.uce.avanzada.domain.repository.PedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

@ApplicationScoped
public class PedidoRepositoryImpl implements PedidoRepository {

    @Inject
    EntityManager em;

    @Override
    public void crear(Pedido pedido) {
        em.persist(pedido);
    }

    @Override
    public Pedido buscarPorId(Integer id) {
        return em.find(Pedido.class, id);
    }

    @Override
    public List<Pedido> listarTodos() {
        return em.createQuery("SELECT p FROM Pedido p", Pedido.class).getResultList();
    }

    @Override
    public Pedido actualizar(Pedido pedido) {
        return em.merge(pedido);
    }

   @Override
    public void eliminar(Integer id) {
        Pedido pedido = em.find(Pedido.class, id);
        em.remove(pedido);
    }
}