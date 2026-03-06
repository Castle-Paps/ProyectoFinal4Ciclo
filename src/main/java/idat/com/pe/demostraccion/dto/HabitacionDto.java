package idat.com.pe.demostraccion.dto;


public class HabitacionDto {
    private Integer habitacionID;
    private String numeroHabitacion;
    private Integer estado;
    private Integer sede;
    private Integer tipoHabitacion;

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

    public Integer getEstado() {
        return estado;
    }

    public void setEstado(Integer estado) {
        this.estado = estado;
    }

    public Integer getSede() {
        return sede;
    }

    public void setSede(Integer sede) {
        this.sede = sede;
    }

    public Integer getTipoHabitacion() {
        return tipoHabitacion;
    }

    public void setTipoHabitacion(Integer tipoHabitacion) {
        this.tipoHabitacion = tipoHabitacion;
    }
}

