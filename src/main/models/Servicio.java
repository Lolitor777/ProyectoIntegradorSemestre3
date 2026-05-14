package main.models;

public class Servicio {
    private int idServicio;
    private String nombre;
    private double precio;
    private int comisionServicio;
    private Integer idInsumo; // Puede ser null si el servicio no requiere insumos iniciales
    public int getIdServicio() {
        return idServicio;
    }
    public void setIdServicio(int idServicio) {
        this.idServicio = idServicio;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public double getPrecio() {
        return precio;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }
    public int getComisionServicio() {
        return comisionServicio;
    }
    public void setComisionServicio(int comisionServicio) {
        this.comisionServicio = comisionServicio;
    }
    public Integer getIdInsumo() {
        return idInsumo;
    }
    public void setIdInsumo(Integer idInsumo) {
        this.idInsumo = idInsumo;
    }
}