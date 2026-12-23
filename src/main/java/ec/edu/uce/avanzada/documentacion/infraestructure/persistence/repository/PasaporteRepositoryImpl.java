package ec.edu.uce.avanzada.documentacion.infraestructure.persistence.repository;

import java.util.Optional;

import ec.edu.uce.avanzada.documentacion.domain.model.Pasaporte;
import ec.edu.uce.avanzada.documentacion.domain.repository.PasaporteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PasaporteRepositoryImpl implements PasaporteRepository {

  @Inject
  private EntityManager entityManager;

  @Override
  public void create(Pasaporte pasaporte) {
    this.entityManager.persist(pasaporte);
  }

  @Override
  public Optional<Pasaporte> findById(Integer id) {
    Pasaporte pasaporte = this.entityManager.find(Pasaporte.class, id);
    return Optional.ofNullable(pasaporte);
  }

  @Override
  public void update(Pasaporte pasaporte) {
    this.entityManager.merge(pasaporte);
  }

  @Override
  public void delete(Integer id) {
    Optional<Pasaporte> pasaporte = this.findById(id);
    pasaporte.ifPresent(this.entityManager::remove);
  }

}
