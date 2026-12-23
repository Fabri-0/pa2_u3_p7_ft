package ec.edu.uce.avanzada.videojuego;

import java.time.LocalDate;

import ec.edu.uce.avanzada.videojuego.application.InventarioService;
import ec.edu.uce.avanzada.videojuego.application.PersonajeService;
import ec.edu.uce.avanzada.videojuego.domain.model.Inventario;
import ec.edu.uce.avanzada.videojuego.domain.model.Personaje;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

//@QuarkusMain
public class MainVideojuego implements QuarkusApplication {

  @Inject
  private InventarioService inventarioService;

  @Inject
  private PersonajeService personajeService;

  public static void main(String[] args) {
    Quarkus.run(MainVideojuego.class, args);
  }

  @Override
  public int run(String... args) throws Exception {

    System.out.println("Iniciando Videojuego");

    // insertar un personaje sin inventario
    Personaje pj1 = new Personaje();
    pj1.setNombre("Arthas");
    pj1.setClase("Guerrero");

    this.personajeService.guardar(pj1);

    // insertar un personaje con inventario (cascada)
    Personaje pj2 = new Personaje();
    pj2.setNombre("Gandalf");
    pj2.setClase("Mago");

    Inventario inventario = new Inventario();
    inventario.setCodigo("INV-0001");
    inventario.setCapacidad(20);
    inventario.setFechaCreacion(LocalDate.now());
    inventario.setPersonaje(pj2);

    this.inventarioService.guardar(inventario);

    // Buscar un personaje por id
    Personaje personajeEnc = this.personajeService.buscarPorId(pj1.getId()).orElse(null);
    System.out.println("Personaje encontrado: " + personajeEnc);

    Inventario inventarioEnc = this.inventarioService.buscarPorId(inventario.getId()).orElse(null);
    System.out.println("Inventario encontrado: " + inventarioEnc);

    return 0;
  }

}
