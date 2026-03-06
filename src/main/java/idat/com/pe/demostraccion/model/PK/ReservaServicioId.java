package idat.com.pe.demostraccion.model.PK;

import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class ReservaServicioId implements Serializable {
    private Integer reservaID;
    private Integer servicioID;

    public ReservaServicioId() {}

    public ReservaServicioId(Integer reservaID, Integer servicioID) {
        this.reservaID = reservaID;
        this.servicioID = servicioID;
    }

    public Integer getReservaID() { return reservaID; }
    public void setReservaID(Integer reservaID) { this.reservaID = reservaID; }

    public Integer getServicioID() { return servicioID; }
    public void setServicioID(Integer servicioID) { this.servicioID = servicioID; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ReservaServicioId)) return false;
        ReservaServicioId that = (ReservaServicioId) o;
        return Objects.equals(reservaID, that.reservaID) &&
                Objects.equals(servicioID, that.servicioID);
    }

    @Override
    public int hashCode() {
        return Objects.hash(reservaID, servicioID);
    }
}
