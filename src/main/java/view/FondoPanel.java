package view;

import javax.swing.*;
import java.awt.*;

public class FondoPanel extends JPanel {

    private Image imagen;

    public FondoPanel() {
        // Cargar la imagen desde /src/main/resources/img/
        imagen = new ImageIcon(getClass().getResource("/img/fondo.jpg")).getImage();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (imagen != null) {
            g.drawImage(imagen, 0, 0, getWidth(), getHeight(), this);
        }
    }
}