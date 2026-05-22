package co.edu.poligran.paradigmas.backend.negocio;

import co.edu.poligran.paradigmas.backend.vo.VehiculoVO;
import java.util.ArrayList;

public class VehiculoControl {

    private ArrayList<VehiculoVO> listaVehiculos;

    public VehiculoControl() {
        listaVehiculos = new ArrayList<>();
    }
    public void agregarVehiculo(VehiculoVO vehiculo) {
        listaVehiculos.add(vehiculo);
    }
    public void actualizarVehiculo(String placa,
                                   VehiculoVO nuevoVehiculo) {

        for (int i = 0;
             i < listaVehiculos.size();
             i++) {

            if (listaVehiculos.get(i)
                    .getPlaca()
                    .equalsIgnoreCase(placa)) {

                listaVehiculos.set(i, nuevoVehiculo);
                return;
            }
        }
    }
    public void eliminarVehiculo(String placa) {

        listaVehiculos.removeIf(
                vehiculo -> vehiculo
                        .getPlaca()
                        .equalsIgnoreCase(placa)
        );
    }
    public boolean existeVehiculo(String placa) {

        for (VehiculoVO vehiculo : listaVehiculos) {

            if (vehiculo.getPlaca().equalsIgnoreCase(placa)) {
                return true;
            }
        }
        return false;
    }

    public ArrayList<VehiculoVO> getListaVehiculos() {
        return listaVehiculos;
    }

    public VehiculoVO buscarVehiculoDisponible(String destino) {

        for (VehiculoVO vehiculo : listaVehiculos) {

            boolean mismoDestino =
                    vehiculo.getCiudadDestino()
                            .equalsIgnoreCase(destino);

            boolean tieneCupos =
                    vehiculo.getCuposDisponibles() > 0;

            if (mismoDestino && tieneCupos) {

                return vehiculo;
            }
        }

        return null;
    }
    public void mostrarVehiculos() {

        if (listaVehiculos.isEmpty()) {
            System.out.println("No hay vehiculos registrados");
            return;
        }

        for (VehiculoVO vehiculo : listaVehiculos) {

            System.out.println("Placa: " + vehiculo.getPlaca());
            System.out.println("Modelo: " + vehiculo.getModelo());
            System.out.println("Capacidad: " + vehiculo.getCapacidad());
            System.out.println("Destino: "
                    + vehiculo.getCiudadDestino());
            System.out.println("Cupos disponibles: "
                    + vehiculo.getCuposDisponibles());
            System.out.println("-------------------------");
        }
    }

    public ArrayList<VehiculoVO> getListaVehiculos() {
        return listaVehiculos;
    }
}