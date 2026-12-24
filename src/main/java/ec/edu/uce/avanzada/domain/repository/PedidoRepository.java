package ec.edu.uce.avanzada.domain.repository;

import java.util.List;
import ec.edu.uce.avanzada.domain.model.Pedido;

public interface PedidoRepository {
    void crear(Pedido pedido);

    Pedido buscarPorId(Integer id);

    List<Pedido> listarTodos();

    Pedido actualizar(Pedido pedido);

    void eliminar(Integer id);
}