package main.models;

public class Insumo {
    private int idInsumo;
    private String nombre;
    private int stock; // Representa la columna 'cantidad' en tu DB
    private double costo; // Representa la columna 'precio' en tu DB

    // Constructor vacío (Necesario para el DAO)
    public Insumo() {
    }

    // Constructor con parámetros
    public Insumo(int idInsumo, String nombre, int stock, double costo) {
        this.idInsumo = idInsumo;
        this.nombre = nombre;
        this.stock = stock;
        this.costo = costo;
    }

    // --- GETTERS Y SETTERS ---

    public int getIdInsumo() {
        return idInsumo;
    }

    public void setIdInsumo(int idInsumo) {
        this.idInsumo = idInsumo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public double getCosto() {
        return costo;
    }

    public void setCosto(double costo) {
        this.costo = costo;
    }

    // Método toString para depuración rápida por consola
    @Override
    public String toString() {
        return "Insumo{" +
                "id=" + idInsumo +
                ", nombre='" + nombre + '\'' +
                ", cantidad=" + stock +
                ", precio=" + costo +
                '}';
    }
}