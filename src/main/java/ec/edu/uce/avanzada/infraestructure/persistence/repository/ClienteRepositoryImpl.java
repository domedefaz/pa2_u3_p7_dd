package ec.edu.uce.avanzada.infraestructure.persistence.repository;

import java.util.List;
import ec.edu.uce.avanzada.domain.model.Cliente;
import ec.edu.uce.avanzada.domain.repository.ClienteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

@ApplicationScoped
public class ClienteRepositoryImpl implements ClienteRepository {

    @Inject
    EntityManager em;

    @Override
    public void crear(Cliente cliente) {
        em.persist(cliente);
    }

    @Override
    public Cliente buscarPorId(Integer id) {
        return em.find(Cliente.class, id);
    }

    @Override
    public List<Cliente> listarTodos() {
        return em.createQuery("SELECT c FROM Cliente c", Cliente.class).getResultList();
    }

    @Override
    public Cliente actualizar(Cliente cliente) {
        return em.merge(cliente);
    }

  @Override
    public void eliminar(Integer id) {
        Cliente cliente = em.find(Cliente.class, id);
        em.remove(cliente);
    
    }
}