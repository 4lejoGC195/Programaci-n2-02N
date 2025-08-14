package co.edu.uniquindio;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static List<VehiculoPasajeros> vehiculosPasajeros = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Ejercicio 1: Datos de prueba
        inicializarDatosPrueba();

        // Ejercicio 2: Crear propietario y vehículo de carga
        System.out.println("=== Registro de Vehículo de Carga ===");
        System.out.print("Nombre del propietario: ");
        String nombre = sc.nextLine();
        System.out.print("ID del propietario: ");
        String id = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Celular: ");
        String cel = sc.nextLine();

        Propietario propietario = new Propietario(nombre, id, email, cel);

        System.out.print("Placa: ");
        String placa = sc.nextLine();
        System.out.print("Modelo: ");
        String modelo = sc.nextLine();
        System.out.print("Marca: ");
        String marca = sc.nextLine();
        System.out.print("Color: ");
        String color = sc.nextLine();
        System.out.print("Capacidad de carga (toneladas): ");
        double capacidad = sc.nextDouble();
        System.out.print("Número de ejes: ");
        int ejes = sc.nextInt();

        VehiculoCarga vc = new VehiculoCarga(placa, modelo, marca, color, propietario, capacidad, ejes);
        System.out.println("Vehículo de carga registrado: " + vc);

        // Ejercicio 3: Calcular pasajeros transportados
        sc.nextLine(); // Limpiar buffer
        System.out.print("Ingrese placa del vehículo para ver pasajeros transportados: ");
        String placaConsulta = sc.nextLine();
        int total = calcularPasajerosPorPlaca(placaConsulta);
        if (total >= 0) {
            System.out.println("Total pasajeros transportados por " + placaConsulta + ": " + total);
        } else {
            System.out.println("Vehículo no encontrado.");
        }
    }

    // Datos de prueba
    public static void inicializarDatosPrueba() {
        Propietario p1 = new Propietario("Carlos Pérez", "12345", "carlos@mail.com", "3001234567");
        vehiculosPasajeros.add(new VehiculoPasajeros("AAA111", "2020", "Toyota", "Blanco", p1, 40));
        vehiculosPasajeros.add(new VehiculoPasajeros("BBB222", "2021", "Mercedes", "Negro", p1, 30));
        vehiculosPasajeros.add(new VehiculoPasajeros("CCC333", "2019", "Chevrolet", "Rojo", p1, 50));
    }

    // Buscar pasajeros por placa
    public static int calcularPasajerosPorPlaca(String placa) {
        for (VehiculoPasajeros vp : vehiculosPasajeros) {
            if (vp.getPlaca().equalsIgnoreCase(placa)) {
                return vp.getNumeroMaximoPasajeros();
            }
        }
        return -1;
    }
}
