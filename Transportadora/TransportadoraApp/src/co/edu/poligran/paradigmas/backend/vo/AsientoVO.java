package co.edu.poligran.paradigmas.backend.vo;

public class AsientoVO {

    private int numero;
    private boolean ocupado;

    public AsientoVO() {
    }

    public AsientoVO(int numero, boolean ocupado) {
        this.numero = numero;
        this.ocupado = ocupado;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public boolean isOcupado() {
        return ocupado;
    }

    public void setOcupado(boolean ocupado) {
        this.ocupado = ocupado;
    }
}
