package idat.com.pe.demostraccion.model;

import jakarta.persistence.*;

@Entity
@Table(name = "metodopago")
public class MetodoPago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer metodoPagoID;

    private String nombre;

    public Integer getMetodoPagoID() {
        return metodoPagoID;
    }

    public void setMetodoPagoID(Integer metodoPagoID) {
        this.metodoPagoID = metodoPagoID;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}

