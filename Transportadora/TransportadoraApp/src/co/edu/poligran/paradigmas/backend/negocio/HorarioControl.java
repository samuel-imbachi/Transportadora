package co.edu.poligran.paradigmas.backend.negocio;

import co.edu.poligran.paradigmas.backend.vo.HorarioVO;

import java.util.ArrayList;

public class HorarioControl {

    private ArrayList<HorarioVO> listaHorarios;

    public HorarioControl() {

        listaHorarios = new ArrayList<>();
    }

    public void agregarHorario(HorarioVO horario) {

        listaHorarios.add(horario);
    }

    public ArrayList<HorarioVO> getListaHorarios() {

        return listaHorarios;
    }

    public void eliminarHorario(String salida) {

        listaHorarios.removeIf(
                horario -> horario
                        .getHoraSalida()
                        .equalsIgnoreCase(salida)
        );
    }
}
