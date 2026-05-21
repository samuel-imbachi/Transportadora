package co.edu.poligran.paradigmas.backend.vo;

public class ParadaVO {

    private String nombre;
    private String ubicacion;

    public ParadaVO() {
    }

    public ParadaVO(String nombre, String ubicacion) {
        this.nombre = nombre;
        this.ubicacion = ubicacion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }
}