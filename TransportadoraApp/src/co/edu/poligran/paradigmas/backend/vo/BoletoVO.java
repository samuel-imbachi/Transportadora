package co.edu.poligran.paradigmas.backend.vo;

public class BoletoVO {

    private String codigo;
    private String nombrePasajero;
    private double precio;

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

    public void setNombrePasajero(String nombrePasajero) {

        this.nombrePasajero = nombrePasajero;
    }

    public double getPrecio() {

        return precio;
    }

    public void setPrecio(double precio) {

        this.precio = precio;
    }
}