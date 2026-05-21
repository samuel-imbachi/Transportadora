package co.edu.poligran.paradigmas.backend.negocio;

import co.edu.poligran.paradigmas.backend.vo.AsientoVO;
import java.util.ArrayList;

public class AsientoControl {

    private ArrayList<AsientoVO> listaAsientos;

    public AsientoControl() {
        listaAsientos = new ArrayList<>();
    }

    public void agregarAsiento(AsientoVO asiento) {
        listaAsientos.add(asiento);
    }

    public void mostrarAsientos() {

        if (listaAsientos.isEmpty()) {
            System.out.println("No hay asientos registrados");
            return;
        }

        for (AsientoVO asiento : listaAsientos) {

            System.out.println("Numero: " + asiento.getNumero());
            System.out.println("Ocupado: " + asiento.isOcupado());
            System.out.println("-------------------------");
        }
    }

    public ArrayList<AsientoVO> getListaAsientos() {
        return listaAsientos;
    }
}
