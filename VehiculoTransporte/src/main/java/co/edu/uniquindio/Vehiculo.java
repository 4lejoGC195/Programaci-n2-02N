package co.edu.uniquindio;

public abstract class Vehiculo {
    protected String placa;
    protected String modelo;
    protected String marca;
    protected String color;
    protected Propietario propietario;

    public Vehiculo(String placa, String modelo, String marca, String color, Propietario propietario) {
        this.placa = placa;
        this.modelo = modelo;
        this.marca = marca;
        this.color = color;
        this.propietario = propietario;
    }

    public String getPlaca() {
        return placa;
    }

    public Propietario getPropietario() {
        return propietario;
    }

    @Override
    public String toString() {
        return "Vehículo: " + placa + " - " + marca + " (" + modelo + ")";
    }
}
