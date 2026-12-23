package ec.edu.uce.avanzada.documentacion.domain.model;

import java.time.LocalDate;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "pasaportes")
public class Pasaporte {

  @Id
  @Column(name = "pasa_id")
  @GeneratedValue(strategy = GenerationType.IDENTITY)

  private Integer id;

  @Column(name = "pasa_numero")
  private String numero;

  @Column(name = "pasa_fecha_emision")
  private LocalDate fechaEmision;

  // Relacion hacia la entidad Persona (Padre)
  // @OneToOne(cascade = { CascadeType.PERSIST, CascadeType.MERGE }, fetch = FetchType.EAGER) // trae toda la informacion de la persona, aunque no se necesite
  @OneToOne(cascade = { CascadeType.PERSIST, CascadeType.MERGE }, fetch = FetchType.LAZY) // carga perezosa o bajo demanda, solo trae la informacion de la persona cuando se la solicita en repository o service
  @JoinColumn(name = "pasa_id_persona")
  private Persona persona;

  public Integer getId() {
    return id;
  }

  public void setId(Integer id) {
    this.id = id;
  }

  public String getNumero() {
    return numero;
  }

  public void setNumero(String numero) {
    this.numero = numero;
  }

  public LocalDate getFechaEmision() {
    return fechaEmision;
  }

  public void setFechaEmision(LocalDate fechaEmision) {
    this.fechaEmision = fechaEmision;
  }

  public Persona getPersona() {
    return persona;
  }

  public void setPersona(Persona persona) {
    this.persona = persona;
  }

  @Override
  public String toString() {
    return "Pasaporte [id=" + id + ", numero=" + numero + ", fechaEmision=" + fechaEmision + "]";
  }

}
