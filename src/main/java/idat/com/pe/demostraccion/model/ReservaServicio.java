package idat.com.pe.demostraccion.model;

import idat.com.pe.demostraccion.model.PK.ReservaServicioId;
import jakarta.persistence.*;

@Entity
@Table(name = "reserva_servicio")
public class ReservaServicio {

    @EmbeddedId
    private ReservaServicioId id;

    @ManyToOne
    @MapsId("reservaID") // 👈 Match con campo de ID embebido
    @JoinColumn(name = "reservaID")
    private Reserva reserva;

    @ManyToOne
    @MapsId("servicioID") // 👈 Match con campo de ID embebido
    @JoinColumn(name = "servicioID")
    private Servicio servicio;

    private Integer Cantidad;

    public Integer getCantidad() {
        return Cantidad;
    }

    public void setCantidad(Integer cantidad) {
        Cantidad = cantidad;
    }

    public ReservaServicioId getId() {
        return id;
    }

    public void setId(ReservaServicioId id) {
        this.id = id;
    }

    public Reserva getReserva() {
        return reserva;
    }

    public void setReserva(Reserva reserva) {
        this.reserva = reserva;
    }

    public Servicio getServicio() {
        return servicio;
    }

    public void setServicio(Servicio servicio) {
        this.servicio = servicio;
    }

}

