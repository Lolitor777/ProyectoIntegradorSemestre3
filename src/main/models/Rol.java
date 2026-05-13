package main.models;

public class Rol {
    private int idRol;
    private String nombreRol;

    // Constructor vacío (necesario para el DAO)
    public Rol() {
    }

    // Constructor con parámetros
    public Rol(int idRol, String nombreRol) {
        this.idRol = idRol;
        this.nombreRol = nombreRol;
    }

    // Métodos Getter y Setter
    public int getIdRol() {
        return idRol;
    }

    public void setIdRol(int idRol) {
        this.idRol = idRol;
    }

    public String getNombreRol() {
        return nombreRol;
    }

    public void setNombreRol(String nombreRol) {
        this.nombreRol = nombreRol;
    }

    /**
     * Sobrescribimos toString para que al cargar el ComboBox 
     * se muestre el nombre del rol directamente.
     */
    @Override
    public String toString() {
        return nombreRol;
    }
}
