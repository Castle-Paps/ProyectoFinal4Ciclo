package idat.com.pe.demostraccion.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "sede")
public class Sede {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer sedeID;
    private String nombre;
    private String direccion;
    private String provincia;
    private LocalDateTime fechaRegistro;

    @ManyToOne
    @JoinColumn(name = "estadoID")
    private Estado estado;

    public Integer getSedeID() {
        return sedeID;
    }

    public void setSedeID(Integer sedeID) {
        this.sedeID = sedeID;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }
}

