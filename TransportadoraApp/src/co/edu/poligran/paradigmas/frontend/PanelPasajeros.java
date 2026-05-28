package co.edu.poligran.paradigmas.frontend;

import co.edu.poligran.paradigmas.backend.negocio.AsientoControl;
import co.edu.poligran.paradigmas.backend.negocio.BoletoControl;
import co.edu.poligran.paradigmas.backend.negocio.PasajeroControl;
import co.edu.poligran.paradigmas.backend.negocio.VehiculoControl;

import co.edu.poligran.paradigmas.backend.vo.AsientoVO;
import co.edu.poligran.paradigmas.backend.vo.BoletoVO;
import co.edu.poligran.paradigmas.backend.vo.PasajeroVO;
import co.edu.poligran.paradigmas.backend.vo.VehiculoVO;

import javax.swing.*;

public class PanelPasajeros extends JPanel {

    private JTextField txtNombre;
    private JTextField txtDocumento;
    private JTextField txtEdad;
    private JTextField txtDestino;

    private JTextArea area;

    private JButton btnRegistrar;
    private JButton btnMostrar;
    private JButton btnActualizar;
    private JButton btnEliminar;
    private VehiculoControl vehiculoControl;
    private PasajeroControl pasajeroControl;
    private BoletoControl boletoControl;
    private AsientoControl asientoControl;

    public PanelPasajeros() {

        pasajeroControl = new PasajeroControl();

        vehiculoControl = PanelVehiculos.vehiculoControlGlobal;

        boletoControl = new BoletoControl();

        asientoControl = new AsientoControl();

        setLayout(null);

        JLabel lblNombre =
                new JLabel("Nombre:");

        lblNombre.setBounds(20,20,100,30);

        add(lblNombre);

        txtNombre = new JTextField();

        txtNombre.setBounds(120,20,200,30);

        add(txtNombre);

        JLabel lblDocumento =
                new JLabel("Documento:");

        lblDocumento.setBounds(20,70,100,30);

        add(lblDocumento);

        txtDocumento = new JTextField();

        txtDocumento.setBounds(120,70,200,30);

        add(txtDocumento);

        JLabel lblEdad =
                new JLabel("Edad:");

        lblEdad.setBounds(20,120,100,30);

        add(lblEdad);

        txtEdad = new JTextField();

        txtEdad.setBounds(120,120,200,30);

        add(txtEdad);

        JLabel lblDestino =
                new JLabel("Destino:");

        lblDestino.setBounds(20,170,100,30);

        add(lblDestino);

        txtDestino = new JTextField();

        txtDestino.setBounds(120,170,200,30);

        add(txtDestino);

        btnRegistrar =
                new JButton("Registrar");

        btnRegistrar.setBounds(20,320,170,40);

        add(btnRegistrar);

        btnMostrar =
                new JButton("Mostrar");

        btnMostrar.setBounds(230,320,170,40);

        add(btnMostrar);

        btnActualizar = new JButton("Actualizar");
        btnActualizar.setBounds(20,390,170,40);
        add(btnActualizar);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(230,390,170,40);
        add(btnEliminar);

        area = new JTextArea();

        area.setBounds(380,20,500,500);

        add(area);

        btnRegistrar.addActionListener(e -> {

            registrarPasajero();
        });

        btnMostrar.addActionListener(e -> {

            mostrarPasajeros();
        });

        btnActualizar.addActionListener(
                e -> actualizarPasajero()
        );

        btnEliminar.addActionListener(
                e -> eliminarPasajero()
        );
    }

    // ===================================================
    // REGISTRAR PASAJERO
    // ===================================================

    private void registrarPasajero() {

        String nombre = txtNombre.getText();

        String documento = txtDocumento.getText();

        if (pasajeroControl.existePasajero(documento)) {

            JOptionPane.showMessageDialog(
                    null,
                    "El pasajero ya existe"
            );

            return;
        }

        int edad =
                Integer.parseInt(
                        txtEdad.getText()
                );

        String destino =
                txtDestino.getText();

        // ======================================
        // BUSCAR VEHICULO DISPONIBLE
        // ======================================

        VehiculoVO vehiculoDisponible =
                vehiculoControl
                        .buscarVehiculoDisponible(destino);

        if (vehiculoDisponible == null) {

            JOptionPane.showMessageDialog(
                    null,
                    "No hay vehiculos para ese destino"
            );

            return;
        }

        // ======================================
        // REDUCIR CUPOS
        // ======================================

        vehiculoDisponible.setCuposDisponibles(
                vehiculoDisponible.getCuposDisponibles() - 1
        );

        // ======================================
        // GENERAR ASIENTO
        // ======================================

        int numeroAsiento =
                asientoControl
                        .getListaAsientos()
                        .size() + 1;

        AsientoVO asiento =
                new AsientoVO(
                        numeroAsiento,
                        true
                );

        asientoControl.agregarAsiento(asiento);

        // ======================================
        // CREAR PASAJERO
        // ======================================

        String codigo =
                "BOL-"
                        + (int)(Math.random() * 1000);

        PasajeroVO pasajero =
                new PasajeroVO(
                        nombre,
                        documento,
                        edad,
                        destino,
                        vehiculoDisponible.getPlaca(),
                        codigo,
                        vehiculoDisponible.getRuta(),
                        vehiculoDisponible.getHoraSalida()
                );

        pasajeroControl
                .registrarPasajero(pasajero);

        // ======================================
        // CREAR BOLETO
        // ======================================

        BoletoVO boleto =
                new BoletoVO(
                        codigo,
                        nombre,
                        90000
                );

        boletoControl.registrarBoleto(boleto);

        // ======================================
        // MENSAJE FINAL
        // ======================================

        JOptionPane.showMessageDialog(
                null,
                "PASAJERO REGISTRADO\n\n"
                        + "Bus: "
                        + vehiculoDisponible.getPlaca()
                        + "\nAsiento: "
                        + numeroAsiento
                        + "\nBoleto: "
                        + codigo
        );

        limpiar();
    }

    // ===================================================
    // MOSTRAR PASAJEROS
    // ===================================================

    private void mostrarPasajeros() {

        area.setText("");

        for (PasajeroVO pasajero :
                pasajeroControl.getListaPasajeros()) {

            area.append(
                    "NOMBRE: "
                            + pasajero.getNombre()
                            + "\n"
            );

            area.append(
                    "DOCUMENTO: "
                            + pasajero.getDocumento()
                            + "\n"
            );

            area.append(
                    "DESTINO: "
                            + pasajero.getDestino()
                            + "\n"
            );

            area.append(
                    "BUS: "
                            + pasajero.getPlacaVehiculo()
                            + "\n\n"
            );

            area.append(
                    "BOLETO: "
                            + pasajero.getCodigoBoleto()
                            + "\n"
            );

            area.append(
                    "RUTA: "
                            + pasajero.getRuta()
                            + "\n"
            );

            area.append(
                    "HORARIO: "
                            + pasajero.getHorario()
                            + "\n\n"
            );
        }
    }

    // ===================================================
    // LIMPIAR
    // ===================================================

    private void limpiar() {

        txtNombre.setText("");
        txtDocumento.setText("");
        txtEdad.setText("");
        txtDestino.setText("");
    }
    private void actualizarPasajero() {

        String documento =
                txtDocumento.getText();

        for (PasajeroVO pasajero :
                pasajeroControl.getListaPasajeros()) {

            if (pasajero.getDocumento()
                    .equals(documento)) {

                pasajero.setNombre(
                        txtNombre.getText()
                );

                pasajero.setEdad(
                        Integer.parseInt(
                                txtEdad.getText()
                        )
                );

                pasajero.setDestino(
                        txtDestino.getText()
                );

                JOptionPane.showMessageDialog(
                        null,
                        "Pasajero actualizado"
                );

                return;
            }
        }

        JOptionPane.showMessageDialog(
                null,
                "Pasajero no encontrado"
        );
    }
    private void eliminarPasajero() {

        String documento =
                txtDocumento.getText();

        pasajeroControl.eliminarPasajero(
                documento
        );

        JOptionPane.showMessageDialog(
                null,
                "Pasajero eliminado"
        );

        mostrarPasajeros();
    }
}
