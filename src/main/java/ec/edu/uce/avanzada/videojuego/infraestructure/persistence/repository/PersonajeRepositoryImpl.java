package ec.edu.uce.avanzada.videojuego.infraestructure.persistence.repository;

import java.util.Optional;

import ec.edu.uce.avanzada.videojuego.domain.model.Personaje;
import ec.edu.uce.avanzada.videojuego.domain.repository.PersonajeRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PersonajeRepositoryImpl implements PersonajeRepository {

  @Inject
  private EntityManager entityManager;

  @Override
  public void create(Personaje personaje) {
    this.entityManager.persist(personaje);
  }

  @Override
  public Optional<Personaje> findById(Integer id) {
    Personaje personaje = this.entityManager.find(Personaje.class, id);
    return Optional.ofNullable(personaje);
  }

  @Override
  public void update(Personaje personaje) {
    this.entityManager.merge(personaje);
  }

  @Override
  public void delete(Integer id) {
    Optional<Personaje> personaje = this.findById(id);
    personaje.ifPresent(this.entityManager::remove);
  }

}
