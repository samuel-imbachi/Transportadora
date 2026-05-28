package co.edu.poligran.paradigmas.frontend;

import javax.swing.JFrame;
import javax.swing.JTabbedPane;

public class VentanaPrincipal extends JFrame {

    public VentanaPrincipal() {

        setTitle("Transportadora");
        setSize(1000, 700);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        JTabbedPane pestañas = new JTabbedPane();

        pestañas.addTab(
                "Pasajeros",
                new PanelPasajeros()
        );

        pestañas.addTab(
                "Vehiculos",
                new PanelVehiculos()
        );

        pestañas.addTab(
                "Rutas",
                new PanelRutas()
        );

        pestañas.addTab(
                "Boletos",
                new PanelBoletos()
        );

        pestañas.addTab(
                "Horarios",
                new PanelHorarios()
        );

        add(pestañas);
    }
}