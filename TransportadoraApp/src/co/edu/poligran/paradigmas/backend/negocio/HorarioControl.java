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

    public void mostrarHorarios() {

        if (listaHorarios.isEmpty()) {
            System.out.println("No hay horarios registrados");
            return;
        }

        for (HorarioVO horario : listaHorarios) {

            System.out.println("Hora salida: " + horario.getHoraSalida());
            System.out.println("Hora llegada: " + horario.getHoraLlegada());
            System.out.println("-------------------------");
        }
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
