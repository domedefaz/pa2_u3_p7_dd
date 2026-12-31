package ec.edu.uce.avanzada.domain.repository;

import ec.edu.uce.avanzada.domain.model.Carrera;

public interface CarreraRepository {
    public Carrera buscarPorId(Integer id);

    public void eliminar(Integer id);

    public void actualizar(Carrera carrera);

    public void insertar(Carrera carrera);
}