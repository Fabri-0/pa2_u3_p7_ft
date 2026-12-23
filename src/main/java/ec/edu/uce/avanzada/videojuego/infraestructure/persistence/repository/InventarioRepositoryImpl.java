package ec.edu.uce.avanzada.videojuego.infraestructure.persistence.repository;

import java.util.Optional;

import ec.edu.uce.avanzada.videojuego.domain.model.Inventario;
import ec.edu.uce.avanzada.videojuego.domain.repository.InventarioRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class InventarioRepositoryImpl implements InventarioRepository {

  @Inject
  private EntityManager entityManager;

  @Override
  public void create(Inventario inventario) {
    this.entityManager.persist(inventario);
  }

  @Override
  public Optional<Inventario> findById(Integer id) {
    Inventario inventario = this.entityManager.find(Inventario.class, id);
    return Optional.ofNullable(inventario);
  }

  @Override
  public void update(Inventario inventario) {
    this.entityManager.merge(inventario);
  }

  @Override
  public void delete(Integer id) {
    Optional<Inventario> inventario = this.findById(id);
    inventario.ifPresent(this.entityManager::remove);
  }

}
