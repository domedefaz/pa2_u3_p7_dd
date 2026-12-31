package ec.edu.uce.avanzada.infraestructure.persistence.repository;

import ec.edu.uce.avanzada.domain.model.Universidad;
import ec.edu.uce.avanzada.domain.repository.UniversidadRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class UniversidadRepositoryImpl implements UniversidadRepository {
    @Inject
    private EntityManager entityManager;

    @Override
    public Universidad buscarPorId(Integer id) {
        return this.entityManager.find(Universidad.class, id);
    }

    @Override
    public void eliminar(Integer id) {
        this.entityManager.remove(this.buscarPorId(id));
    }

    @Override
    public void actualizar(Universidad universidad) {
        this.entityManager.merge(universidad);
    }

    @Override
    public void insertar(Universidad universidad) {
        this.entityManager.persist(universidad);
    }
}