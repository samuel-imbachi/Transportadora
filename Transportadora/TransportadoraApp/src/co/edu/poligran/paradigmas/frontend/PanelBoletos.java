package co.edu.poligran.paradigmas.frontend;

import javax.swing.JLabel;
import javax.swing.JPanel;

public class PanelBoletos extends JPanel {

    public PanelBoletos() {

        setLayout(null);

        JLabel titulo =
                new JLabel("CRUD BOLETOS");

        titulo.setBounds(20,20,300,30);

        add(titulo);
    }
}