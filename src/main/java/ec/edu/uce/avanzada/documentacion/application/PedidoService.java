package ec.edu.uce.avanzada.documentacion.application;

import java.util.Optional;

import ec.edu.uce.avanzada.documentacion.domain.model.Pedido;
import ec.edu.uce.avanzada.documentacion.domain.repository.PedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PedidoService {

  @Inject
  private PedidoRepository pedidoRepository;

  public void guardar(Pedido pedido) {
    this.pedidoRepository.create(pedido);
  }

  public Optional<Pedido> buscarPorId(Integer id) {
    return this.pedidoRepository.findById(id);
  }

  public void actualizar(Pedido pedido) {
    this.pedidoRepository.update(pedido);
  }

  public void eliminar(Integer id) {
    this.pedidoRepository.delete(id);
  }

}
