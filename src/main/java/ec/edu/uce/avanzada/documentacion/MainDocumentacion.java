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

@QuarkusMain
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

    Pasaporte pasaporteEnc = this.pasaporteService.buscarPorId(3).orElse(null);
    System.out.println("Numero: " + pasaporteEnc.getNumero());
    System.out.println("Fecha Emision: " + pasaporteEnc.getFechaEmision());

    return 0;
  }

}
