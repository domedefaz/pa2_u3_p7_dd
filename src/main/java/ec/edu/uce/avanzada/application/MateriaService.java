package ec.edu.uce.avanzada.application;

import ec.edu.uce.avanzada.domain.model.Materia;
import ec.edu.uce.avanzada.domain.repository.MateriaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class MateriaService {
    @Inject
    private MateriaRepository materiaRepository;

    public Materia buscarPorId(Integer id) {
        return this.materiaRepository.buscarPorId(id);
    }

    public void eliminar(Integer id) {
        this.materiaRepository.eliminar(id);
    }

    public void actualizar(Materia materia) {
        this.materiaRepository.actualizar(materia);
    }

    public void guardar(Materia materia) {
        this.materiaRepository.insertar(materia);
    }
}