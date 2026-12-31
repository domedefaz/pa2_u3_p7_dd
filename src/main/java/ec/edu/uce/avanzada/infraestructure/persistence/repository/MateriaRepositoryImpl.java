package ec.edu.uce.avanzada.infraestructure.persistence.repository;

import ec.edu.uce.avanzada.domain.model.Materia;
import ec.edu.uce.avanzada.domain.repository.MateriaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class MateriaRepositoryImpl implements MateriaRepository {
    @Inject
    private EntityManager entityManager;

    @Override
    public Materia buscarPorId(Integer id) {
        return this.entityManager.find(Materia.class, id);
    }

    @Override
    public void eliminar(Integer id) {
        this.entityManager.remove(this.buscarPorId(id));
    }

    @Override
    public void actualizar(Materia materia) {
        this.entityManager.merge(materia);
    }

    @Override
    public void insertar(Materia materia) {
        this.entityManager.persist(materia);
    }
}