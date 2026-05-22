package co.edu.poligran.paradigmas.frontend;

import javax.swing.JLabel;
import javax.swing.JPanel;

public class PanelHorarios extends JPanel {

    public PanelHorarios() {

        setLayout(null);

        JLabel titulo =
                new JLabel("CRUD HORARIOS");

        titulo.setBounds(20,20,300,30);

        add(titulo);
    }
}
