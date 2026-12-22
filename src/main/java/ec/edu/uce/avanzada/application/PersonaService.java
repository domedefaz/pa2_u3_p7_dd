package ec.edu.uce.avanzada.application;

import ec.edu.uce.avanzada.domain.model.Persona;
import ec.edu.uce.avanzada.domain.repository.PersonaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PersonaService {

    @Inject
    private PersonaRepository personaRepository;

    public Persona buscarPorId(Integer id) {
        return this.personaRepository.buscarPorId(id);
    }

    public void guardar(Persona persona) {
        this.personaRepository.insertar(persona);
    }
    

}
