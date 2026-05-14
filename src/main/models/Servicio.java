package main.models;

public class Servicio {
    private int idServicio;
    private String nombre;
    private double precio;
    private int comisionServicio;
    private Integer idInsumo; // Puede ser null si el servicio no requiere insumos iniciales

    public Servicio(String nombre, double precio, int comisionServicio, Integer idInsumo) {
        this.nombre = nombre;
        this.precio = precio;
        this.comisionServicio = comisionServicio;
        this.idInsumo = idInsumo;
    }

    // Getters y Setters
    public int getIdServicio() { return idServicio; }
    public void setIdServicio(int idServicio) { this.idServicio = idServicio; }
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getComisionServicio() { return comisionServicio; }
    public Integer getIdInsumo() { return idInsumo; }
}