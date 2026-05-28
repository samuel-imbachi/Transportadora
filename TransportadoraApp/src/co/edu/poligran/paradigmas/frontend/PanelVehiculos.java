package co.edu.poligran.paradigmas.frontend;

import co.edu.poligran.paradigmas.backend.negocio.VehiculoControl;
import co.edu.poligran.paradigmas.backend.vo.VehiculoVO;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PanelVehiculos extends JPanel {

    private JTextField txtRuta;
    private JTextField txtHoraSalida;
    private JTextField txtHoraLlegada;
    private JButton btnActualizar;
    private JButton btnEliminar;
    private JTextField txtPlaca;
    private JTextField txtModelo;
    private JTextField txtCapacidad;
    private JTextField txtDestino;

    private JTextArea area;

    private JButton btnGuardar;
    private JButton btnMostrar;

    public static VehiculoControl vehiculoControlGlobal = new VehiculoControl();

    public PanelVehiculos() {

        vehiculoControlGlobal = PanelVehiculos.vehiculoControlGlobal;

        setLayout(null);

        JLabel lblRuta = new JLabel("Ruta:");
        lblRuta.setBounds(20,220,100,30);
        add(lblRuta);

        txtRuta = new JTextField();
        txtRuta.setBounds(120,220,200,30);
        add(txtRuta);

        JLabel lblHoraSalida = new JLabel("Hora salida:");
        lblHoraSalida.setBounds(20,270,100,30);
        add(lblHoraSalida);

        txtHoraSalida = new JTextField();
        txtHoraSalida.setBounds(120,270,200,30);
        add(txtHoraSalida);

        JLabel lblHoraLlegada = new JLabel("Hora llegada:");
        lblHoraLlegada.setBounds(20,320,100,30);
        add(lblHoraLlegada);

        txtHoraLlegada = new JTextField();
        txtHoraLlegada.setBounds(120,320,200,30);
        add(txtHoraLlegada);

        JLabel lblPlaca = new JLabel("Placa:");
        lblPlaca.setBounds(20,20,100,30);
        add(lblPlaca);

        txtPlaca = new JTextField();
        txtPlaca.setBounds(120,20,200,30);
        add(txtPlaca);

        JLabel lblModelo = new JLabel("Modelo:");
        lblModelo.setBounds(20,70,100,30);
        add(lblModelo);

        txtModelo = new JTextField();
        txtModelo.setBounds(120,70,200,30);
        add(txtModelo);

        JLabel lblCapacidad = new JLabel("Capacidad:");
        lblCapacidad.setBounds(20,120,100,30);
        add(lblCapacidad);

        txtCapacidad = new JTextField();
        txtCapacidad.setBounds(120,120,200,30);
        add(txtCapacidad);

        JLabel lblDestino = new JLabel("Destino:");
        lblDestino.setBounds(20,170,100,30);
        add(lblDestino);

        txtDestino = new JTextField();
        txtDestino.setBounds(120,170,200,30);
        add(txtDestino);

        btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(20,240,140,40);
        add(btnGuardar);

        btnMostrar = new JButton("Mostrar");
        btnMostrar.setBounds(230,560,170,40);
        add(btnMostrar);

        area = new JTextArea();
        area.setBounds(380,20,500,500);
        add(area);

        btnActualizar = new JButton("Actualizar");
        btnActualizar.setBounds(20,620,170,40);
        add(btnActualizar);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(230,620,170,40);
        add(btnEliminar);

        btnGuardar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                guardarVehiculo();
            }
        });

        btnMostrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                mostrarVehiculos();
            }
        });
    }

    private void guardarVehiculo() {

        String placa = txtPlaca.getText();

        if (vehiculoControlGlobal.existeVehiculo(placa)) {

            JOptionPane.showMessageDialog(
                    null,
                    "El vehiculo ya existe"
            );

            return;
        }

        String modelo = txtModelo.getText();

        int capacidad =
                Integer.parseInt(
                        txtCapacidad.getText()
                );

        String destino = txtDestino.getText();

        VehiculoVO vehiculo =
                new VehiculoVO(
                        placa,
                        modelo,
                        capacidad,
                        destino,
                        txtRuta.getText(),
                        txtHoraSalida.getText(),
                        txtHoraLlegada.getText()
                );

        vehiculoControlGlobal.agregarVehiculo(vehiculo);

        JOptionPane.showMessageDialog(
                null,
                "Vehiculo registrado"
        );

        limpiar();
    }

    private void mostrarVehiculos() {

        area.setText("");

        for (VehiculoVO vehiculo :
                vehiculoControlGlobal.getListaVehiculos()) {

            area.append(
                    "PLACA: "
                            + vehiculo.getPlaca()
                            + "\n"
            );

            area.append(
                    "MODELO: "
                            + vehiculo.getModelo()
                            + "\n"
            );

            area.append(
                    "DESTINO: "
                            + vehiculo.getCiudadDestino()
                            + "\n"
            );

            area.append(
                    "CUPOS: "
                            + vehiculo.getCuposDisponibles()
                            + "\n\n"
            );
        }
    }
    private void actualizarVehiculo() {

        String placa =
                txtPlaca.getText();

        for (VehiculoVO vehiculo :
                vehiculoControlGlobal
                        .getListaVehiculos()) {

            if (vehiculo.getPlaca()
                    .equalsIgnoreCase(placa)) {

                vehiculo.setModelo(
                        txtModelo.getText()
                );

                vehiculo.setCapacidad(
                        Integer.parseInt(
                                txtCapacidad.getText()
                        )
                );

                vehiculo.setCiudadDestino(
                        txtDestino.getText()
                );

                vehiculo.setRuta(
                        txtRuta.getText()
                );

                vehiculo.setHoraSalida(
                        txtHoraSalida.getText()
                );

                vehiculo.setHoraLlegada(
                        txtHoraLlegada.getText()
                );

                JOptionPane.showMessageDialog(
                        null,
                        "Vehículo actualizado"
                );

                return;
            }
        }

        JOptionPane.showMessageDialog(
                null,
                "Vehículo no encontrado"
        );
    }

    private void eliminarVehiculo() {

        vehiculoControlGlobal.eliminarVehiculo(
                txtPlaca.getText()
        );

        JOptionPane.showMessageDialog(
                null,
                "Vehículo eliminado"
        );

        mostrarVehiculos();
    }

    private void limpiar() {

        txtPlaca.setText("");
        txtModelo.setText("");
        txtCapacidad.setText("");
        txtDestino.setText("");
    }
}
