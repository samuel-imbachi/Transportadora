package co.edu.poligran.paradigmas.backend.vo;

public class EmpleadoVO extends PersonaVO {

    protected double salario;

    public EmpleadoVO() {
    }

    public EmpleadoVO(String nombre, String documento, int edad, double salario) {
        super(nombre, documento, edad);
        this.salario = salario;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }
}
