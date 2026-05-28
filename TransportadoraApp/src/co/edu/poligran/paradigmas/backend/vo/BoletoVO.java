package co.edu.poligran.paradigmas.backend.vo;

public class BoletoVO {

    private String codigo;
    private String pasajero;
    private double valor;

    public BoletoVO(String codigo,
                    String nombrePasajero,
                    double precio) {

        this.codigo = codigo;
        this.nombrePasajero = nombrePasajero;
        this.precio = precio;
    }

    public String getCodigo() {

        return codigo;
    }

    public void setCodigo(String codigo) {

        this.codigo = codigo;
    }

    public String getNombrePasajero() {

        return nombrePasajero;
    }

    public void setPasajero(String pasajero) {
        this.pasajero = pasajero;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }
}
