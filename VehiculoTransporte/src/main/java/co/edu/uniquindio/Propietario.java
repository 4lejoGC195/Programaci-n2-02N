package co.edu.uniquindio;

public class Propietario {
    private String nombre;
    private String numeroIdentificacion;
    private String email;
    private String numeroCel;

    public Propietario(String nombre, String numeroIdentificacion, String email, String numeroCel) {
        this.nombre = nombre;
        this.numeroIdentificacion = numeroIdentificacion;
        this.email = email;
        this.numeroCel = numeroCel;
    }

    public String getNombre() {
        return nombre;
    }

    public String getNumeroIdentificacion() {
        return numeroIdentificacion;
    }

    public String getEmail() {
        return email;
    }

    public String getNumeroCel() {
        return numeroCel;
    }

    @Override
    public String toString() {
        return "Propietario: " + nombre + " (" + numeroIdentificacion + ")";
    }
}
