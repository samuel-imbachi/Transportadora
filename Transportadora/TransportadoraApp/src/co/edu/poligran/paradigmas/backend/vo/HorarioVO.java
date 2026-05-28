package co.edu.poligran.paradigmas.backend.vo;

public class HorarioVO {

    private String horaSalida;
    private String horaLlegada;

    public HorarioVO() {
    }

    public HorarioVO(String horaSalida, String horaLlegada) {
        this.horaSalida = horaSalida;
        this.horaLlegada = horaLlegada;
    }

    public String getHoraSalida() {
        return horaSalida;
    }

    public void setHoraSalida(String horaSalida) {
        this.horaSalida = horaSalida;
    }

    public String getHoraLlegada() {
        return horaLlegada;
    }

    public void setHoraLlegada(String horaLlegada) {
        this.horaLlegada = horaLlegada;
    }
}