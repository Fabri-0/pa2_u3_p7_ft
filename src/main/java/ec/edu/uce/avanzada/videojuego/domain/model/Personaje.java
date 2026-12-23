package ec.edu.uce.avanzada.videojuego.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "personajes")
public class Personaje {

  // no programo ningun vinculo al ser entidad Padre

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "pers_id")
  private Integer id;

  @Column(name = "pers_nombre")
  private String nombre;

  @Column(name = "pers_clase")
  private String clase;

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

  public String getClase() {
    return clase;
  }

  public void setClase(String clase) {
    this.clase = clase;
  }

  @Override
  public String toString() {
    return "Personaje [id=" + id + ", nombre=" + nombre + ", clase=" + clase + "]";
  }

}
