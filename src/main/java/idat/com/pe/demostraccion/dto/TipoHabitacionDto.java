package idat.com.pe.demostraccion.dto;

public class TipoHabitacionDto {
    private Integer tipohabitacionid;
    private String nombre;
    private Double precio;
    private Integer capacidad;

    public Integer getTipohabitacionid() {
        return tipohabitacionid;
    }

    public void setTipohabitacionid(Integer tipohabitacionid) {
        this.tipohabitacionid = tipohabitacionid;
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
