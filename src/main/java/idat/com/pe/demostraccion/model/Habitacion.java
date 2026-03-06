package idat.com.pe.demostraccion.model;

import jakarta.persistence.*;

@Entity
@Table(name = "habitacion")
public class Habitacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer habitacionID;
    private String numeroHabitacion;

    @ManyToOne
    @JoinColumn(name = "estadoID")
    private Estado estado;

    @ManyToOne
    @JoinColumn(name = "sedeID")
    private Sede sede;

    @ManyToOne
    @JoinColumn(name = "tipoHabitacionID")
    private TipoHabitacion tipoHabitacion;

    public Integer getHabitacionID() {
        return habitacionID;
    }

    public void setHabitacionID(Integer habitacionID) {
        this.habitacionID = habitacionID;
    }

    public String getNumeroHabitacion() {
        return numeroHabitacion;
    }

    public void setNumeroHabitacion(String numeroHabitacion) {
        this.numeroHabitacion = numeroHabitacion;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public Sede getSede() {
        return sede;
    }

    public void setSede(Sede sede) {
        this.sede = sede;
    }

    public TipoHabitacion getTipoHabitacion() {
        return tipoHabitacion;
    }

    public void setTipoHabitacion(TipoHabitacion tipoHabitacion) {
        this.tipoHabitacion = tipoHabitacion;
    }
}
