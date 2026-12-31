package ec.edu.uce.avanzada.domain.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Table(name = "facultades")
@Entity
public class Facultad {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "facu_id")
    private Integer id;
    @Column(name = "facu_nombre")
    private String nombre;
    @Column(name = "facu_codigo")
    private String codigo;

    // uno a muchos
    // muchas carreras
    @OneToMany(mappedBy = "facultad", cascade = CascadeType.PERSIST)
    private List<Carrera> carreras;

    @Override
    public String toString() {
        return "Facultad [id=" + id + ", nombre=" + nombre + ", codigo=" + codigo + "]";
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

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public List<Carrera> getCarreras() {
        return carreras;
    }

    public void setCarreras(List<Carrera> carreras) {
        this.carreras = carreras;
    }
}