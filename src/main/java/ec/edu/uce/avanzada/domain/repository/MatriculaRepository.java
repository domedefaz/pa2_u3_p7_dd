package ec.edu.uce.avanzada.domain.repository;

import ec.edu.uce.avanzada.domain.model.Matricula;

public interface MatriculaRepository {

    public Matricula buscarPorId(Integer id);

    public void eliminar(Integer id);

    public void actualizar(Matricula matricula);

    public void insertar(Matricula matricula);
}