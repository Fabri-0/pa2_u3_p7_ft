package ec.edu.uce.avanzada.documentacion.domain.repository;

import java.util.Optional;

import ec.edu.uce.avanzada.documentacion.domain.model.Cliente;

public interface ClienteRepository {

  public void create(Cliente cliente);

  public Optional<Cliente> findById(Integer id);

  public void update(Cliente cliente);

  public void delete(Integer id);

}
