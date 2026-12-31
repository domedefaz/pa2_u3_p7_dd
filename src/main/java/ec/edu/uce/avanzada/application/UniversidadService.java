package ec.edu.uce.avanzada.application;

import ec.edu.uce.avanzada.domain.model.Universidad;
import ec.edu.uce.avanzada.domain.repository.UniversidadRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class UniversidadService {
    @Inject
    private UniversidadRepository universidadRepository;

    public Universidad buscarPorId(Integer id) {
        return this.universidadRepository.buscarPorId(id);
    }

    public void eliminar(Integer id) {
        this.universidadRepository.eliminar(id);
    }

    public void actualizar(Universidad universidad) {
        this.universidadRepository.actualizar(universidad);
    }

    public void guardar(Universidad universidad) {
        this.universidadRepository.insertar(universidad);
    }
}