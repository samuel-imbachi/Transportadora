package co.edu.poligran.paradigmas.frontend;

import co.edu.poligran.paradigmas.backend.negocio.RutaControl;
import co.edu.poligran.paradigmas.backend.vo.RutaVO;

import javax.swing.*;

public class PanelRutas extends JPanel {

    private JTextField txtRuta;
    private JTextArea area;

    private JButton btnCrear;
    private JButton btnMostrar;
    private JButton btnActualizar;
    private JButton btnEliminar;

    private RutaControl rutaControl;

    public PanelRutas() {

        rutaControl = new RutaControl();

        setLayout(null);

        JLabel lblRuta =
                new JLabel("Ruta:");

        lblRuta.setBounds(20, 20, 100, 30);

        add(lblRuta);

        txtRuta = new JTextField();

        txtRuta.setBounds(120, 20, 200, 30);

        add(txtRuta);

        btnCrear = new JButton("Crear");
        btnCrear.setBounds(20, 90, 120, 40);
        add(btnCrear);

        btnMostrar = new JButton("Mostrar");
        btnMostrar.setBounds(160, 90, 120, 40);
        add(btnMostrar);

        btnActualizar = new JButton("Actualizar");
        btnActualizar.setBounds(20, 150, 120, 40);
        add(btnActualizar);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(160, 150, 120, 40);
        add(btnEliminar);

        area = new JTextArea();
        area.setBounds(380, 20, 450, 450);
        add(area);

        btnCrear.addActionListener(e -> crearRuta());

        btnMostrar.addActionListener(e -> mostrarRutas());

        btnEliminar.addActionListener(e -> eliminarRuta());
    }

    private void crearRuta() {

        RutaVO ruta =
                new RutaVO(
                        txtRuta.getText()
                );

        rutaControl.agregarRuta(ruta);

        JOptionPane.showMessageDialog(
                null,
                "Ruta creada correctamente"
        );
    }

    private void mostrarRutas() {

        area.setText("");

        for (RutaVO ruta :
                rutaControl.getListaRutas()) {

            area.append(
                    ruta.getNombreRuta()
                            + "\n"
            );
        }
    }

    private void eliminarRuta() {

        String nombreRuta =
                txtRuta.getText();

        rutaControl.eliminarRuta(
                nombreRuta
        );

        JOptionPane.showMessageDialog(
                null,
                "Ruta eliminada correctamente"
        );

        mostrarRutas();
    }

    private void actualizarRuta() {

        String vieja =
                txtRuta.getText();

        String nueva =
                JOptionPane.showInputDialog(
                        "Nueva ruta:"
                );

        for (RutaVO ruta :
                rutaControl.getListaRutas()) {

            if (ruta.getNombreRuta()
                    .equalsIgnoreCase(vieja)) {

                ruta.setNombreRuta(
                        nueva
                );

                JOptionPane.showMessageDialog(
                        null,
                        "Ruta actualizada"
                );

                mostrarRutas();

                return;
            }
        }
    }

}
