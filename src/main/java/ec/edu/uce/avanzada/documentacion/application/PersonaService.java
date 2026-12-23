package ec.edu.uce.avanzada.documentacion.application;

import java.util.Optional;

import ec.edu.uce.avanzada.documentacion.domain.model.Persona;
import ec.edu.uce.avanzada.documentacion.domain.repository.PersonaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PersonaService {

  @Inject
  private PersonaRepository personaRepository;

  public void guardar(Persona persona) {
    this.personaRepository.create(persona);
  }

  public Optional<Persona> buscarPorId(Integer id) {
    return this.personaRepository.findById(id);
  }

  public void actualizar(Persona persona) {
    this.personaRepository.update(persona);
  }

  public void eliminar(Integer id) {
    this.personaRepository.delete(id);
  }

}
