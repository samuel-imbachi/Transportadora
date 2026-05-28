package co.edu.poligran.paradigmas.frontend;

import javax.swing.JLabel;
import javax.swing.JPanel;

public class PanelBoletos extends JPanel {

    public PanelBoletos() {

        setLayout(null);

        JLabel titulo =
                new JLabel("CRUD BOLETOS");

        titulo.setBounds(20,20,300,30);

        btnMostrar.addActionListener(
                e -> mostrarBoletos()
        );

        btnActualizar.addActionListener(
                e -> actualizarBoleto()
        );

        btnEliminar.addActionListener(
                e -> eliminarBoleto()
        );
    }

    private void crearBoleto() {

        BoletoVO boleto =
                new BoletoVO(
                        txtCodigo.getText(),
                        txtPasajero.getText(),
                        Double.parseDouble(
                                txtPrecio.getText()
                        )
                );

        boletoControl.registrarBoleto(
                boleto
        );

        JOptionPane.showMessageDialog(
                null,
                "Boleto creado"
        );
    }

    private void mostrarBoletos() {

        area.setText("");

        for (BoletoVO boleto :
                boletoControl.getListaBoletos()) {

            area.append(
                    "Código: "
                            + boleto.getCodigo()
                            + "\n"
            );

            area.append(
                    "Pasajero: "
                            + boleto.getNombrePasajero()
                            + "\n"
            );

            area.append(
                    "Precio: "
                            + boleto.getPrecio()
                            + "\n\n"
            );
        }
    }

    private void actualizarBoleto() {

        for (BoletoVO boleto :
                boletoControl.getListaBoletos()) {

            if (boleto.getCodigo()
                    .equalsIgnoreCase(
                            txtCodigo.getText()
                    )) {

                boleto.setNombrePasajero(
                        txtPasajero.getText()
                );

                boleto.setPrecio(
                        Double.parseDouble(
                                txtPrecio.getText()
                        )
                );

                JOptionPane.showMessageDialog(
                        null,
                        "Boleto actualizado"
                );

                return;
            }
        }
    }

    private void eliminarBoleto() {

        boletoControl.eliminarBoleto(
                txtCodigo.getText()
        );

        JOptionPane.showMessageDialog(
                null,
                "Boleto eliminado"
        );

        mostrarBoletos();
    }
}