package co.edu.poligran.paradigmas.backend.negocio;

import co.edu.poligran.paradigmas.backend.vo.BoletoVO;

import java.util.ArrayList;

public class BoletoControl {

    private ArrayList<BoletoVO> listaBoletos;

    public BoletoControl() {

        listaBoletos = new ArrayList<>();
    }

    public void registrarBoleto(BoletoVO boleto) {

        listaBoletos.add(boleto);
    }

    public void mostrarBoletos() {

        if (listaBoletos.isEmpty()) {
            System.out.println("No hay boletos registrados");
            return;
        }

        for (BoletoVO boleto : listaBoletos) {

            System.out.println("Codigo: " + boleto.getCodigo());
            System.out.println("Pasajero: " + boleto.getPasajero());
            System.out.println("Valor: " + boleto.getValor());
            System.out.println("-------------------------");
        }
    }

    public ArrayList<BoletoVO> getListaBoletos() {

        return listaBoletos;
    }

    public void eliminarBoleto(String codigo) {

        listaBoletos.removeIf(
                boleto -> boleto
                        .getCodigo()
                        .equalsIgnoreCase(codigo)
        );
    }
}