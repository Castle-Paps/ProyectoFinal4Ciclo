package idat.com.pe.demostraccion.model;

import jakarta.persistence.*;

@Entity
@Table(name = "tipohabitacion")
public class TipoHabitacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer tipoHabitacionID;
    private String nombre;
    private Double precio;
    private Integer capacidad;


    public Integer getTipoHabitacionID() {
        return tipoHabitacionID;
    }

    public void setTipoHabitacionID(Integer tipoHabitacionID) {
        this.tipoHabitacionID = tipoHabitacionID;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public Integer getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(Integer capacidad) {
        this.capacidad = capacidad;
    }
}

