package ec.edu.uce.avanzada.application;

import ec.edu.uce.avanzada.domain.model.Facultad;
import ec.edu.uce.avanzada.domain.repository.FacultadRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class FacultadService {
    @Inject
    private FacultadRepository facultadRepository;

    public Facultad buscarPorId(Integer id) {
        return this.facultadRepository.buscarPorId(id);
    }

    public void eliminar(Integer id) {
        this.facultadRepository.eliminar(id);
    }

    public void actualizar(Facultad facultad) {
        this.facultadRepository.actualizar(facultad);
    }

    public void guardar(Facultad facultad) {
        this.facultadRepository.insertar(facultad);
    }
}