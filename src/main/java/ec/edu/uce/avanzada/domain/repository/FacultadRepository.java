package ec.edu.uce.avanzada.domain.repository;

import ec.edu.uce.avanzada.domain.model.Facultad;

public interface FacultadRepository {
    public Facultad buscarPorId(Integer id);

    public void eliminar(Integer id);

    public void actualizar(Facultad facultad);

    public void insertar(Facultad facultad);
}