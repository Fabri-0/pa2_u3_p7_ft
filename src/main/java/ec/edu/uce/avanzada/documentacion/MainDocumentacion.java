package ec.edu.uce.avanzada.documentacion;

import java.time.LocalDate;
import java.util.List;

import ec.edu.uce.avanzada.documentacion.application.ClienteService;
import ec.edu.uce.avanzada.documentacion.application.PasaporteService;
import ec.edu.uce.avanzada.documentacion.application.PedidoService;
import ec.edu.uce.avanzada.documentacion.application.PersonaService;
import ec.edu.uce.avanzada.documentacion.domain.model.Cliente;
import ec.edu.uce.avanzada.documentacion.domain.model.Pasaporte;
import ec.edu.uce.avanzada.documentacion.domain.model.Pedido;
import ec.edu.uce.avanzada.documentacion.domain.model.Persona;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class MainDocumentacion implements QuarkusApplication {

  @Inject
  private PasaporteService pasaporteService;

  @Inject
  private PersonaService personaService;

  @Inject
  private ClienteService clienteService;

  @Inject
  private PedidoService pedidoService;

  public static void main(String[] args) {
    Quarkus.run(MainDocumentacion.class, args);
  }

  @Override
  public int run(String... args) throws Exception {

    System.out.println("Iniciando");

    // insertar un cliente y sus pedidos en cascada (1 a muchos)
    Cliente cliente = new Cliente();
    cliente.setNombre("Fabricio Topon");
    cliente.setCedula("0987654321");

    Pedido pedido1 = new Pedido();
    pedido1.setNumero("PED-001");
    pedido1.setFecha(LocalDate.now());
    pedido1.setCliente(cliente);

    Pedido pedido2 = new Pedido();
    pedido2.setNumero("PED-002");
    pedido2.setFecha(LocalDate.now());
    pedido2.setCliente(cliente);

    cliente.setPedidos(List.of(pedido1, pedido2));

    //this.clienteService.guardar(cliente);

    Cliente clienteEnc = this.clienteService.buscarPorId(1).orElse(null);
    System.out.println("Cliente encontrado: " + clienteEnc);
    if (clienteEnc != null) {
      clienteEnc.getPedidos().forEach(System.out::println);
    }
    return 0;
  }

}
