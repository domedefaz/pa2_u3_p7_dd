package ec.edu.uce.avanzada.infraestructure.persistence.repository;

import ec.edu.uce.avanzada.domain.model.Carrera;
import ec.edu.uce.avanzada.domain.repository.CarreraRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class CarreraRepositoryImpl implements CarreraRepository {
    @Inject
    private EntityManager entityManager;

    @Override
    public Carrera buscarPorId(Integer id) {
        return this.entityManager.find(Carrera.class, id);
    }

    @Override
    public void eliminar(Integer id) {
        this.entityManager.remove(this.buscarPorId(id));
    }

    @Override
    public void actualizar(Carrera carrera) {
        this.entityManager.merge(carrera);
    }

    @Override
    public void insertar(Carrera carrera) {
        this.entityManager.persist(carrera);
    }
}