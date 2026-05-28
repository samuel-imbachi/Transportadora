package co.edu.poligran.paradigmas.frontend;

import co.edu.poligran.paradigmas.backend.negocio.BoletoControl;
import co.edu.poligran.paradigmas.backend.vo.BoletoVO;

import javax.swing.*;

public class PanelBoletos extends JPanel {

    private JTextField txtCodigo;
    private JTextField txtPasajero;
    private JTextField txtPrecio;

    private JTextArea area;

    private JButton btnCrear;
    private JButton btnMostrar;
    private JButton btnActualizar;
    private JButton btnEliminar;

    private BoletoControl boletoControl;

    public PanelBoletos() {

        boletoControl = new BoletoControl();

        setLayout(null);

        JLabel lblCodigo =
                new JLabel("Código:");

        lblCodigo.setBounds(20,20,100,30);
        add(lblCodigo);

        txtCodigo = new JTextField();
        txtCodigo.setBounds(120,20,200,30);
        add(txtCodigo);

        JLabel lblPasajero =
                new JLabel("Pasajero:");

        lblPasajero.setBounds(20,70,100,30);
        add(lblPasajero);

        txtPasajero = new JTextField();
        txtPasajero.setBounds(120,70,200,30);
        add(txtPasajero);

        JLabel lblPrecio =
                new JLabel("Precio:");

        lblPrecio.setBounds(20,120,100,30);
        add(lblPrecio);

        txtPrecio = new JTextField();
        txtPrecio.setBounds(120,120,200,30);
        add(txtPrecio);

        btnCrear = new JButton("Crear");
        btnCrear.setBounds(20,200,150,40);
        add(btnCrear);

        btnMostrar = new JButton("Mostrar");
        btnMostrar.setBounds(190,200,150,40);
        add(btnMostrar);

        btnActualizar = new JButton("Actualizar");
        btnActualizar.setBounds(20,260,150,40);
        add(btnActualizar);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(190,260,150,40);
        add(btnEliminar);

        area = new JTextArea();

        JScrollPane scroll =
                new JScrollPane(area);

        scroll.setBounds(420,20,500,500);

        add(scroll);

        btnCrear.addActionListener(
                e -> crearBoleto()
        );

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