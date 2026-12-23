package ec.edu.uce.avanzada.videojuego.domain.model;

import java.time.LocalDate;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "inventarios")
public class Inventario {

  @Id
  @Column(name = "inve_id")
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  @Column(name = "inve_codigo")
  private String codigo;

  @Column(name = "inve_capacidad")
  private Integer capacidad;

  @Column(name = "inve_fecha_creacion")
  private LocalDate fechaCreacion;

  // Relacion hacia la entidad Personaje (Padre)
  @OneToOne(cascade = { CascadeType.PERSIST, CascadeType.MERGE })
  @JoinColumn(name = "inve_id_personaje")
  private Personaje personaje;

  public Integer getId() {
    return id;
  }

  public void setId(Integer id) {
    this.id = id;
  }

  public String getCodigo() {
    return codigo;
  }

  public void setCodigo(String codigo) {
    this.codigo = codigo;
  }

  public Integer getCapacidad() {
    return capacidad;
  }

  public void setCapacidad(Integer capacidad) {
    this.capacidad = capacidad;
  }

  public LocalDate getFechaCreacion() {
    return fechaCreacion;
  }

  public void setFechaCreacion(LocalDate fechaCreacion) {
    this.fechaCreacion = fechaCreacion;
  }

  public Personaje getPersonaje() {
    return personaje;
  }

  public void setPersonaje(Personaje personaje) {
    this.personaje = personaje;
  }

  @Override
  public String toString() {
    return "Inventario [id=" + id + ", codigo=" + codigo + ", capacidad=" + capacidad + ", fechaCreacion="
        + fechaCreacion + ", personaje=" + personaje + "]";
  }

}
