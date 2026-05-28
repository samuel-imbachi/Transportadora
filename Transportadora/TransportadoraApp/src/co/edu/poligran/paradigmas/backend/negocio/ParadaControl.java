package co.edu.poligran.paradigmas.backend.negocio;

import co.edu.poligran.paradigmas.backend.vo.ParadaVO;
import java.util.ArrayList;

public class ParadaControl {

    private ArrayList<ParadaVO> listaParadas;

    public ParadaControl() {
        listaParadas = new ArrayList<>();
    }

    public void agregarParada(ParadaVO parada) {
        listaParadas.add(parada);
    }

    public void mostrarParadas() {

        if (listaParadas.isEmpty()) {
            System.out.println("No hay paradas registradas");
            return;
        }

        for (ParadaVO parada : listaParadas) {

            System.out.println("Nombre parada: " + parada.getNombre());
            System.out.println("Ubicacion: " + parada.getUbicacion());
            System.out.println("-------------------------");
        }
    }

    public ArrayList<ParadaVO> getListaParadas() {
        return listaParadas;
    }
}
