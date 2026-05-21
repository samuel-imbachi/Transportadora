package co.edu.poligran.paradigmas.frontend;

import co.edu.poligran.paradigmas.backend.negocio.PasajeroControl;
import co.edu.poligran.paradigmas.backend.negocio.VehiculoControl;
import co.edu.poligran.paradigmas.backend.vo.PasajeroVO;
import co.edu.poligran.paradigmas.backend.vo.VehiculoVO;
import java.util.Scanner;

public class Programa {

    private Scanner entrada;
    private PasajeroControl pasajeroControl;
    private VehiculoControl vehiculoControl;

    public Programa() {
        entrada = new Scanner(System.in);
        pasajeroControl = new PasajeroControl();
        vehiculoControl = new VehiculoControl();
    }

    public void iniciar() {
        int opcion;

        do {

            System.out.println("===== TRANSPORTADORA =====");
            System.out.println("1. Registrar pasajero");
            System.out.println("2. Mostrar pasajeros");
            System.out.println("3. Registrar vehiculo");
            System.out.println("4. Mostrar vehiculos");
            System.out.println("0. Salir");
            System.out.print("Seleccione: ");

            opcion = entrada.nextInt();
            entrada.nextLine();

            switch (opcion) {

                case 1:
                    registrarPasajero();
                    break;

                case 2:
                    pasajeroControl.mostrarPasajeros();
                    break;

                case 3:
                    registrarVehiculo();
                    break;

                case 4:
                    vehiculoControl.mostrarVehiculos();
                    break;

                case 0:
                    System.out.println("Programa finalizado");
                    break;

                default:
                    System.out.println("Opcion invalida");
            }

        } while (opcion != 0);
    }

    private void registrarPasajero() {

        System.out.print("Nombre: ");
        String nombre = entrada.nextLine();

        System.out.print("Documento: ");
        String documento = entrada.nextLine();

        if (pasajeroControl.existePasajero(documento)) {

            System.out.println("El pasajero ya esta registrado");
            return;
        }

        System.out.print("Edad: ");
        int edad = entrada.nextInt();
        entrada.nextLine();

        System.out.print("Destino: ");
        String destino = entrada.nextLine();

        VehiculoVO vehiculoDisponible =
                vehiculoControl
                        .buscarVehiculoDisponible(destino);

        if (vehiculoDisponible == null) {

            System.out.println(
                    "No hay vehiculos disponibles para ese destino"
            );

            return;
        }

        PasajeroVO pasajero =
                new PasajeroVO(nombre, documento, edad, destino, vehiculoDisponible.getPlaca());

        pasajeroControl.registrarPasajero(pasajero);

        vehiculoDisponible.setCuposDisponibles(
                vehiculoDisponible.getCuposDisponibles() - 1
        );

        System.out.println(
                "Pasajero registrado correctamente");

        System.out.println(
                "Vehiculo asignado: "
                        + vehiculoDisponible.getPlaca());

        System.out.println(
                "Destino: "
                        + vehiculoDisponible.getCiudadDestino());

        System.out.println(
                "Cupos restantes: "
                        + vehiculoDisponible.getCuposDisponibles());
    }

    private void registrarVehiculo() {

        System.out.print("Placa: ");
        String placa = entrada.nextLine();
        if (vehiculoControl.existeVehiculo(placa)) {

            System.out.println("El vehiculo ya existe");
            return;
        }

        System.out.print("Modelo: ");
        String modelo = entrada.nextLine();

        System.out.print("Capacidad: ");
        int capacidad = entrada.nextInt();
        entrada.nextLine();

        System.out.print("Ciudad destino: ");
        String destino = entrada.nextLine();

        VehiculoVO vehiculoDisponible =
                vehiculoControl
                        .buscarVehiculoDisponible(destino);

        VehiculoVO vehiculo =
                new VehiculoVO(
                        placa,
                        modelo,
                        capacidad,
                        destino
                );

        vehiculoControl.agregarVehiculo(vehiculo);

        System.out.println("Vehiculo registrado correctamente");
    }
}
