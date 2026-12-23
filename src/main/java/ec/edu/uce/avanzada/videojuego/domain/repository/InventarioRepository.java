package ec.edu.uce.avanzada.videojuego.domain.repository;

import java.util.Optional;

import ec.edu.uce.avanzada.videojuego.domain.model.Inventario;

public interface InventarioRepository {

  public void create(Inventario inventario);

  public Optional<Inventario> findById(Integer id);

  public void update(Inventario inventario);

  public void delete(Integer id);

}
