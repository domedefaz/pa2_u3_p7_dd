package ec.edu.uce.avanzada.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Table(name = "carreras")
@Entity
public class Carrera {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "carr_id")
    private Integer id;
    @Column(name = "carr_nombre")
    private String nombre;
    @Column(name = "carr_duracion")
    private Integer duracion;

    // muchos a uno
    // una sola facultad
    @ManyToOne
    @JoinColumn(name = "carr_id_facultad")
    private Facultad facultad;

    @Override
    public String toString() {
        return "Carrera [id=" + id + ", nombre=" + nombre + ", duracion=" + duracion + "]";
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

    public Integer getDuracion() {
        return duracion;
    }

    public void setDuracion(Integer duracion) {
        this.duracion = duracion;
    }

    public Facultad getFacultad() {
        return facultad;
    }

    public void setFacultad(Facultad facultad) {
        this.facultad = facultad;
    }
}