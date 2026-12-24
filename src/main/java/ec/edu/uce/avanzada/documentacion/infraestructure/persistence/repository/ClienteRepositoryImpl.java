package ec.edu.uce.avanzada.documentacion.infraestructure.persistence.repository;

import java.util.Optional;

import ec.edu.uce.avanzada.documentacion.domain.model.Cliente;
import ec.edu.uce.avanzada.documentacion.domain.repository.ClienteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ClienteRepositoryImpl implements ClienteRepository {

  @Inject
  private EntityManager entityManager;

  @Override
  public void create(Cliente cliente) {
    this.entityManager.persist(cliente);
  }

  @Override
  public Optional<Cliente> findById(Integer id) {
    Cliente cliente = this.entityManager.find(Cliente.class, id);
    return Optional.ofNullable(cliente);
  }

  @Override
  public void update(Cliente cliente) {
    this.entityManager.merge(cliente);
  }

  @Override
  public void delete(Integer id) {
    Optional<Cliente> cliente = this.findById(id);
    cliente.ifPresent(this.entityManager::remove);
  }

}
