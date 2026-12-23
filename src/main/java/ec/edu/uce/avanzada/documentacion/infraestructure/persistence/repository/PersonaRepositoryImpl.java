package ec.edu.uce.avanzada.documentacion.infraestructure.persistence.repository;

import java.util.Optional;

import ec.edu.uce.avanzada.documentacion.domain.model.Persona;
import ec.edu.uce.avanzada.documentacion.domain.repository.PersonaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PersonaRepositoryImpl implements PersonaRepository {

  @Inject
  private EntityManager entityManager;

  @Override
  public void create(Persona persona) {
    this.entityManager.persist(persona);
  }

  @Override
  public Optional<Persona> findById(Integer id) {
    Persona persona = this.entityManager.find(Persona.class, id);
    return Optional.ofNullable(persona);
  }

  @Override
  public void update(Persona persona) {
    this.entityManager.merge(persona);
  }

  @Override
  public void delete(Integer id) {
    Optional<Persona> persona = this.findById(id);
    persona.ifPresent(this.entityManager::remove);
  }

}
