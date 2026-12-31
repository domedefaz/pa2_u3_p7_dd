package ec.edu.uce.avanzada.application;

import ec.edu.uce.avanzada.domain.model.Carrera;
import ec.edu.uce.avanzada.domain.repository.CarreraRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class CarreraService {
    @Inject
    private CarreraRepository carreraRepository;

    public Carrera buscarPorId(Integer id) {
        return this.carreraRepository.buscarPorId(id);
    }

    public void eliminar(Integer id) {
        this.carreraRepository.eliminar(id);
    }

    public void actualizar(Carrera carrera) {
        this.carreraRepository.actualizar(carrera);
    }

    public void guardar(Carrera carrera) {
        this.carreraRepository.insertar(carrera);
    }
}