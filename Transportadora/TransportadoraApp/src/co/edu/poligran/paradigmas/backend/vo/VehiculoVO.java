package co.edu.poligran.paradigmas.backend.vo;

public class VehiculoVO {

    private String ruta;
    private String horaSalida;
    private String horaLlegada;
    private int cantidadBoletos;
    private String placa;
    private String modelo;
    private int capacidad;
    private String ciudadDestino;
    private int cuposDisponibles;

    public VehiculoVO() {
    }

    public VehiculoVO(String placa,
                      String modelo,
                      int capacidad,
                      String ciudadDestino,
                      String ruta,
                      String horaSalida,
                      String horaLlegada) {

        this.placa = placa;
        this.modelo = modelo;
        this.capacidad = capacidad;
        this.ciudadDestino = ciudadDestino;

        this.ruta = ruta;
        this.horaSalida = horaSalida;
        this.horaLlegada = horaLlegada;

        this.cuposDisponibles = capacidad;
        this.cantidadBoletos = capacidad;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }
    public String getCiudadDestino() {
        return ciudadDestino;
    }

    public void setCiudadDestino(String ciudadDestino) {
        this.ciudadDestino = ciudadDestino;
    }

    public int getCuposDisponibles() {
        return cuposDisponibles;
    }

    public void setCuposDisponibles(int cuposDisponibles) {
        this.cuposDisponibles = cuposDisponibles;
    }

    public String getRuta() {
        return ruta;
    }

    public void setRuta(String ruta) {
        this.ruta = ruta;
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

    public int getCantidadBoletos() {
        return cantidadBoletos;
    }

    public void setCantidadBoletos(int cantidadBoletos) {
        this.cantidadBoletos = cantidadBoletos;
    }
}
