package ec.edu.uce.avanzada.infraestructure.persistence.repository;

import ec.edu.uce.avanzada.domain.model.Matricula;
import ec.edu.uce.avanzada.domain.repository.MatriculaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class MatriculaRepositoryImpl implements MatriculaRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public Matricula buscarPorId(Integer id) {
        return this.entityManager.find(Matricula.class, id);
    }

    @Override
    public void eliminar(Integer id) {
        this.entityManager.remove(this.buscarPorId(id));
    }

    @Override
    public void actualizar(Matricula matricula) {
        this.entityManager.merge(matricula);
    }

    @Override
    public void insertar(Matricula matricula) {
        this.entityManager.persist(matricula);
    }
}