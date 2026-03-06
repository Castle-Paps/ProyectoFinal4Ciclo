package idat.com.pe.demostraccion.dto;

public class PagoDto {
    private Integer reservaIdPago;
    private Double costoHabitacion;
    private Double costoServicios;
    private Double total;
    private Integer metodoPagoId;
    private String comprobante;

    public Integer getReservaIdPago() {
        return reservaIdPago;
    }

    public void setReservaIdPago(Integer reservaIdPago) {
        this.reservaIdPago = reservaIdPago;
    }

    public Double getCostoHabitacion() {
        return costoHabitacion;
    }

    public void setCostoHabitacion(Double costoHabitacion) {
        this.costoHabitacion = costoHabitacion;
    }

    public Double getCostoServicios() {
        return costoServicios;
    }

    public void setCostoServicios(Double costoServicios) {
        this.costoServicios = costoServicios;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public Integer getMetodoPagoId() {
        return metodoPagoId;
    }

    public void setMetodoPagoId(Integer metodoPagoId) {
        this.metodoPagoId = metodoPagoId;
    }

    public String getComprobante() {
        return comprobante;
    }

    public void setComprobante(String comprobante) {
        this.comprobante = comprobante;
    }
}
