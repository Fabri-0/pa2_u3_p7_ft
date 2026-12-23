package ec.edu.uce.avanzada.documentacion;

import java.time.LocalDate;

import ec.edu.uce.avanzada.documentacion.application.PasaporteService;
import ec.edu.uce.avanzada.documentacion.application.PersonaService;
import ec.edu.uce.avanzada.documentacion.domain.model.Pasaporte;
import ec.edu.uce.avanzada.documentacion.domain.model.Persona;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

// @QuarkusMain
public class MainDocumentacion implements QuarkusApplication {

  @Inject
  private PasaporteService pasaporteService;

  @Inject
  private PersonaService personaService;

  public static void main(String[] args) {
    Quarkus.run(MainDocumentacion.class, args);
  }

  @Override
  public int run(String... args) throws Exception {

    System.out.println("Iniciando");

    // insertar una persona sin pasaporte
    Persona p1 = new Persona();
    p1.setNombre("Fabricio Topon");
    p1.setCedula("0987654321");

    //personaService.guardar(p1);

    // insertar una persona con pasaporte
    Persona p2 = new Persona();
    p2.setNombre("Marco Topon");
    p2.setCedula("0987654321");

    //this.personaService.guardar(p2); // comento pero tengo que generar un desencadenamiento en cascada

    Pasaporte pasaporte = new Pasaporte();
    pasaporte.setNumero("PA12349999");
    pasaporte.setFechaEmision(LocalDate.now());
    pasaporte.setPersona(p2);

    //this.pasaporteService.guardar(pasaporte);

    // Buscar una persona por id
    Persona personaEnc = this.personaService.buscarPorId(2).orElse(null);
    System.out.println("Persona encontrada: " + personaEnc);

    Pasaporte pasaporteEnc = this.pasaporteService.buscarPorId(3).orElse(null);
    System.out.println("Pasaporte encontrado: " + pasaporteEnc);

    return 0;
  }

}
