package ec.edu.uce.avanzada.documentacion.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "personas")
public class Persona {

  // no programo ningun vinculo al ser entidad Padre

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "pers_id")
  private Integer id;

  @Column(name = "pers_nombre")
  private String nombre;

  @Column(name = "pers_cedula")
  private String cedula;

  public Integer getId() {
    return id;
  }

  public void setId(Integer id) {
    this.id = id;
  }

  public String getNombre() {
    return nombre;
  }

  public void setNombre(String nombre) {
    this.nombre = nombre;
  }

  public String getCedula() {
    return cedula;
  }

  public void setCedula(String cedula) {
    this.cedula = cedula;
  }

  @Override
  public String toString() {
    return "Persona [id=" + id + ", nombre=" + nombre + ", cedula=" + cedula + "]";
  }

}
