package ec.edu.uce.avanzada.videojuego.application;

import java.util.Optional;

import ec.edu.uce.avanzada.videojuego.domain.model.Inventario;
import ec.edu.uce.avanzada.videojuego.domain.repository.InventarioRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class InventarioService {

  @Inject
  private InventarioRepository inventarioRepository;

  public void guardar(Inventario inventario) {
    this.inventarioRepository.create(inventario);
  }

  public Optional<Inventario> buscarPorId(Integer id) {
    return this.inventarioRepository.findById(id);
  }

  public void actualizar(Inventario inventario) {
    this.inventarioRepository.update(inventario);
  }

  public void eliminar(Integer id) {
    this.inventarioRepository.delete(id);
  }

}
