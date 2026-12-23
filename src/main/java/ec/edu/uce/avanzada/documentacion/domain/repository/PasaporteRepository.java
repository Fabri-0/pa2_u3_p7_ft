package ec.edu.uce.avanzada.documentacion.domain.repository;

import java.util.Optional;

import ec.edu.uce.avanzada.documentacion.domain.model.Pasaporte;

public interface PasaporteRepository {

  public void create(Pasaporte pasaporte);

  public Optional<Pasaporte> findById(Integer id);

  public void update(Pasaporte pasaporte);

  public void delete(Integer id);

}
