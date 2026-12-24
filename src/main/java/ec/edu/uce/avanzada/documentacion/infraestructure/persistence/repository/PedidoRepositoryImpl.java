package ec.edu.uce.avanzada.documentacion.infraestructure.persistence.repository;

import java.util.Optional;

import ec.edu.uce.avanzada.documentacion.domain.model.Pedido;
import ec.edu.uce.avanzada.documentacion.domain.repository.PedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PedidoRepositoryImpl implements PedidoRepository {

  @Inject
  private EntityManager entityManager;

  @Override
  public void create(Pedido pedido) {
    this.entityManager.persist(pedido);
  }

  @Override
  public Optional<Pedido> findById(Integer id) {
    Pedido pedido = this.entityManager.find(Pedido.class, id);
    return Optional.ofNullable(pedido);
  }

  @Override
  public void update(Pedido pedido) {
    this.entityManager.merge(pedido);
  }

  @Override
  public void delete(Integer id) {
    Optional<Pedido> pedido = this.findById(id);
    pedido.ifPresent(this.entityManager::remove);
  }

}
