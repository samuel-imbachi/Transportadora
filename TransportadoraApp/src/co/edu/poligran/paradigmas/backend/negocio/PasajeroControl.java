package co.edu.poligran.paradigmas.backend.negocio;

import co.edu.poligran.paradigmas.backend.vo.PasajeroVO;
import java.util.ArrayList;

public class PasajeroControl {

    private ArrayList<PasajeroVO> listaPasajeros;

    public PasajeroControl() {
        listaPasajeros = new ArrayList<>();
    }

    public void registrarPasajero(PasajeroVO pasajero) {
        listaPasajeros.add(pasajero);
    }

    public void actualizarPasajero(String documento,
                                   PasajeroVO nuevo) {

        for (int i = 0;
             i < listaPasajeros.size();
             i++) {

            if (listaPasajeros.get(i)
                    .getDocumento()
                    .equals(documento)) {

                listaPasajeros.set(i, nuevo);
                return;
            }
        }
    }
    public void eliminarPasajero(String documento) {

        listaPasajeros.removeIf(
                pasajero -> pasajero
                        .getDocumento()
                        .equals(documento)
        );
    }
    public boolean existePasajero(String documento) {

        for (PasajeroVO pasajero : listaPasajeros) {

            if (pasajero.getDocumento().equals(documento)) {
                return true;
            }
        }

        return false;
    }

    public ArrayList<PasajeroVO> getListaPasajeros() {

        return listaPasajeros;
    }

    public void mostrarPasajeros() {

        if (listaPasajeros.isEmpty()) {
            System.out.println("No hay pasajeros registrados");
            return;
        }

        for (PasajeroVO pasajero : listaPasajeros) {

            System.out.println("Nombre: " + pasajero.getNombre());
            System.out.println("Documento: " + pasajero.getDocumento());
            System.out.println("Edad: " + pasajero.getEdad());
            System.out.println("Destino: " + pasajero.getDestino());
            System.out.println("Vehiculo asignado: " + pasajero.getPlacaVehiculo());
            System.out.println("-------------------------");
        }
    }

    public ArrayList<PasajeroVO> getListaPasajeros() {
        return listaPasajeros;
    }
}

