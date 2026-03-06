package idat.com.pe.demostraccion.dto;

import java.util.ArrayList;
import java.util.List;

public class ReservaServicioDto {
    private Integer reservaId;
    private List<Integer> serviciosSeleccionados = new ArrayList<>();
    private Integer Cantidad;

    public Integer getCantidad() {
        return Cantidad;
    }

    public void setCantidad(Integer cantidad) {
        Cantidad = cantidad;
    }

    public Integer getReservaId() {
        return reservaId;
    }

    public void setReservaId(Integer reservaId) {
        this.reservaId = reservaId;
    }

    public List<Integer> getServiciosSeleccionados() {
        return serviciosSeleccionados;
    }

    public void setServiciosSeleccionados(List<Integer> serviciosSeleccionados) {
        this.serviciosSeleccionados = serviciosSeleccionados;
    }
}
