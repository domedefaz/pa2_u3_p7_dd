package ec.edu.uce.avanzada.application;

import ec.edu.uce.avanzada.domain.model.Matricula;
import ec.edu.uce.avanzada.domain.repository.MatriculaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class MatriculaService {

    @Inject
    private MatriculaRepository matriculaRepository;

    public Matricula buscarPorId(Integer id) {
        return this.matriculaRepository.buscarPorId(id);
    }

    public void eliminar(Integer id) {
        this.matriculaRepository.eliminar(id);
    }

    public void actualizar(Matricula matricula) {
        this.matriculaRepository.actualizar(matricula);
    }

    public void guardar(Matricula matricula) {
        this.matriculaRepository.insertar(matricula);
    }
}