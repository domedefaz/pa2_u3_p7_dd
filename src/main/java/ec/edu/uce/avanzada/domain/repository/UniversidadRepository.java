package ec.edu.uce.avanzada.domain.repository;

import ec.edu.uce.avanzada.domain.model.Universidad;

public interface UniversidadRepository {
    public Universidad buscarPorId(Integer id);

    public void eliminar(Integer id);

    public void actualizar(Universidad universidad);

    public void insertar(Universidad universidad);
}