package co.edu.poligran.paradigmas.backend.vo;

public class PasajeroVO extends PersonaVO {

    private String destino;
    private String placaVehiculo;

    public PasajeroVO() {
    }

    public PasajeroVO(String nombre, String documento, int edad, String destino, String placaVehiculo) {
        super(nombre, documento, edad);
        this.destino = destino;
        this.placaVehiculo = placaVehiculo;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }
    public String getPlacaVehiculo() {
        return placaVehiculo;
    }

    public void setPlacaVehiculo(String placaVehiculo) {
        this.placaVehiculo = placaVehiculo;
    }
    public String getCodigoBoleto() {
        return codigoBoleto;
    }

    public String getRuta() {
        return ruta;
    }

    public String getHorario() {
        return horario;
    }
}