package ec.edu.uce.avanzada.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "universidades")
public class Universidad {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "univ_id")
    private Integer id;
    @Column(name = "univ_nombre")
    private String nombre;
    @Column(name = "univ_ciudad")
    private String ciudad;

    @Override
    public String toString() {
        return "Universidad [id=" + id + ", nombre=" + nombre + ", ciudad=" + ciudad + "]";
    }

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

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }
}