package ec.edu.uce.avanzada.domain.repository;

import java.util.Optional;

import ec.edu.uce.avanzada.domain.model.Persona;

public interface PersonaRepository {

  public void create(Persona persona);

  public Optional<Persona> findById(Integer id);

  public void update(Persona persona);

  public void delete(Integer id);

}
