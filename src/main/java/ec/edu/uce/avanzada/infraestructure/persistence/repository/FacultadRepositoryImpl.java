package ec.edu.uce.avanzada.infraestructure.persistence.repository;

import ec.edu.uce.avanzada.domain.model.Facultad;
import ec.edu.uce.avanzada.domain.repository.FacultadRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class FacultadRepositoryImpl implements FacultadRepository {
    @Inject
    private EntityManager entityManager;

    @Override
    public Facultad buscarPorId(Integer id) {
        return this.entityManager.find(Facultad.class, id);
    }

    @Override
    public void eliminar(Integer id) {
        this.entityManager.remove(this.buscarPorId(id));
    }

    @Override
    public void actualizar(Facultad facultad) {
        this.entityManager.merge(facultad);
    }

    @Override
    public void insertar(Facultad facultad) {
        this.entityManager.persist(facultad);
    }
}