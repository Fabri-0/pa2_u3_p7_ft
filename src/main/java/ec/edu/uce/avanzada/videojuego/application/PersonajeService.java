package ec.edu.uce.avanzada.videojuego.application;

import java.util.Optional;

import ec.edu.uce.avanzada.videojuego.domain.model.Personaje;
import ec.edu.uce.avanzada.videojuego.domain.repository.PersonajeRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PersonajeService {

  @Inject
  private PersonajeRepository personajeRepository;

  public void guardar(Personaje personaje) {
    this.personajeRepository.create(personaje);
  }

  public Optional<Personaje> buscarPorId(Integer id) {
    return this.personajeRepository.findById(id);
  }

  public void actualizar(Personaje personaje) {
    this.personajeRepository.update(personaje);
  }

  public void eliminar(Integer id) {
    this.personajeRepository.delete(id);
  }

}
