package ec.edu.uce.avanzada.infraestructure.persistence.repository;

import ec.edu.uce.avanzada.domain.model.Persona;
import ec.edu.uce.avanzada.domain.repository.PersonaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PersonaRepositoryImpl implements PersonaRepository {

    @Inject 
    private EntityManager entityManager;

    @Override
    public Persona buscarPorId(Integer id) {
        // Implementación del método buscarPorId
        return this.entityManager.find(Persona.class, id);
    }

    @Override
    public void eliminar(Integer id) {
        // Implementación del método eliminar
    }

    @Override
    public void actualizar(ec.edu.uce.avanzada.domain.model.Persona persona) {
        // Implementación del método actualizar
    }

    @Override
    public void insertar(ec.edu.uce.avanzada.domain.model.Persona persona) {
        this.entityManager.persist(persona);
    }

}
