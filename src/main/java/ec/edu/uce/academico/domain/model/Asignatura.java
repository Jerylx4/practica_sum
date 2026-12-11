package ec.edu.uce.academico.domain.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "asignaturas")
public class Asignatura {

    @Id
    @SequenceGenerator(name = "asigantura_seq", sequenceName = "asignatura_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "asignatura_seq")
    @Column(name = "asgn_id")
    private Integer id;

    @Column(name = "asgn_codigo")
    private String codigo;

    @Column(name = "asgn_nombre")
    private String nombre;

    @Column(name = "asgn_nivel")
    private Integer nivel;

    @Column(name = "asgn_numeroCreditos")
    private Integer numeroCreditos;

    @Column(name = "asgn_fechaCreacion")
    private LocalDateTime fechaCreacion;

    public Integer getId() {
        return id;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public Integer getNivel() {
        return nivel;
    }

    public Integer getNumeroCreditos() {
        return numeroCreditos;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setNivel(Integer nivel) {
        this.nivel = nivel;
    }

    public void setNumeroCreditos(Integer numeroCreditos) {
        this.numeroCreditos = numeroCreditos;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    @Override
    public String toString() {
        return "Asignatura [id=" + id + ", codigo=" + codigo + ", nombre=" + nombre + ", nivel=" + nivel
                + ", numeroCreditos=" + numeroCreditos + ", fechaCreacion=" + fechaCreacion + "]";
    }


}
