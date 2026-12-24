package ec.edu.uce.avanzada.documentacion.domain.repository;

import java.util.Optional;

import ec.edu.uce.avanzada.documentacion.domain.model.Pedido;

public interface PedidoRepository {

  public void create(Pedido pedido);

  public Optional<Pedido> findById(Integer id);

  public void update(Pedido pedido);

  public void delete(Integer id);

}
