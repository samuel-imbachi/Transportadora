package co.edu.poligran.paradigmas.backend.vo;

public class ConductorVO extends EmpleadoVO {

    private String licencia;

    public ConductorVO() {
    }

    public ConductorVO(String nombre, String documento, int edad, double salario, String licencia) {
        super(nombre, documento, edad, salario);
        this.licencia = licencia;
    }

    public String getLicencia() {
        return licencia;
    }

    public void setLicencia(String licencia) {
        this.licencia = licencia;
    }
}
