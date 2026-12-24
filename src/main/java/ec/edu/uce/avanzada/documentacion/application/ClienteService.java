package ec.edu.uce.avanzada.documentacion.application;

import java.util.Optional;

import ec.edu.uce.avanzada.documentacion.domain.model.Cliente;
import ec.edu.uce.avanzada.documentacion.domain.repository.ClienteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ClienteService {

  @Inject
  private ClienteRepository clienteRepository;

  public void guardar(Cliente cliente) {
    this.clienteRepository.create(cliente);
  }

  public Optional<Cliente> buscarPorId(Integer id) {
    return this.clienteRepository.findById(id);
  }

  public void actualizar(Cliente cliente) {
    this.clienteRepository.update(cliente);
  }

  public void eliminar(Integer id) {
    this.clienteRepository.delete(id);
  }

}
