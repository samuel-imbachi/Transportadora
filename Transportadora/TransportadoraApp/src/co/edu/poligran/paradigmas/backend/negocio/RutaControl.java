package co.edu.poligran.paradigmas.backend.negocio;

import co.edu.poligran.paradigmas.backend.vo.RutaVO;

import java.util.ArrayList;

public class RutaControl {

    private ArrayList<RutaVO> listaRutas;

    public RutaControl() {

        listaRutas = new ArrayList<>();
    }

    public void agregarRuta(RutaVO ruta) {

        listaRutas.add(ruta);
    }

    public ArrayList<RutaVO> getListaRutas() {

        return listaRutas;
    }

    public void eliminarRuta(String nombre) {

        listaRutas.removeIf(
                ruta -> ruta.getNombreRuta()
                        .equalsIgnoreCase(nombre)
        );
    }
}