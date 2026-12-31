package ec.edu.uce.avanzada.domain.repository;

import ec.edu.uce.avanzada.domain.model.Materia;

public interface MateriaRepository {
    public Materia buscarPorId(Integer id);

    public void eliminar(Integer id);

    public void actualizar(Materia materia);

    public void insertar(Materia materia);
}