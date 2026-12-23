package ec.edu.uce.avanzada.videojuego.domain.repository;

import java.util.Optional;

import ec.edu.uce.avanzada.videojuego.domain.model.Personaje;

public interface PersonajeRepository {

  public void create(Personaje personaje);

  public Optional<Personaje> findById(Integer id);

  public void update(Personaje personaje);

  public void delete(Integer id);

}
