package co.edu.uniquindio;

public class VehiculoPasajeros extends Vehiculo {
    private int numeroMaximoPasajeros;

    public VehiculoPasajeros(String placa, String modelo, String marca, String color, Propietario propietario,
                             int numeroMaximoPasajeros) {
        super(placa, modelo, marca, color, propietario);
        this.numeroMaximoPasajeros = numeroMaximoPasajeros;
    }

    public int getNumeroMaximoPasajeros() {
        return numeroMaximoPasajeros;
    }
}
