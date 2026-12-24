package ec.edu.uce.avanzada;

import java.time.LocalDate;
import java.util.List;

import ec.edu.uce.avanzada.application.ClienteService;
import ec.edu.uce.avanzada.application.PedidoService;
import ec.edu.uce.avanzada.domain.model.Cliente;
import ec.edu.uce.avanzada.domain.model.Pedido;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private ClienteService clienteService;

    @Inject
    private PedidoService pedidoService;

    @Override
    public int run(String... args) throws Exception {

        Cliente cliente = new Cliente();
        cliente.setNombre("Domenica Defaz");
        cliente.setCedula("1723456789");

        Pedido pedido1 = new Pedido();
        pedido1.setNumero("PED-0001");
        pedido1.setFecha(LocalDate.now());
        pedido1.setCliente(cliente);

        Pedido pedido2 = new Pedido();
        pedido2.setNumero("PED-0002");
        pedido2.setFecha(LocalDate.now());
        pedido2.setCliente(cliente);

        Pedido pedido3 = new Pedido();
        pedido3.setNumero("PED-0003");
        pedido3.setFecha(LocalDate.now());
        pedido3.setCliente(cliente);

        cliente.setPedidos(List.of(pedido1, pedido2, pedido3));

        this.clienteService.guardar(cliente);

        System.out.println(this.clienteService.buscarPorId(cliente.getId()));
        System.out.println(this.pedidoService.buscarPorId(pedido1.getId()));
        System.out.println(this.pedidoService.buscarPorId(pedido2.getId()));
        System.out.println(this.pedidoService.buscarPorId(pedido3.getId()));

        return 0;
    }

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }
}