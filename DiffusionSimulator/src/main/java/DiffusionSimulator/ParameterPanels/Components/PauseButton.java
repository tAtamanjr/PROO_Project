package DiffusionSimulator.ParameterPanels.Components;

import javax.swing.*;
import java.awt.*;
import java.util.Objects;

public class PauseButton extends JButton {
    public PauseButton() {
        super("Pause");

        setSizes(this, new Dimension(75, 50));
        this.addActionListener(e -> {
           this.setText((Objects.equals(this.getText(), "Pause")) ? "Resume" : "Pause");
        });
    }



    private static void setSizes(JComponent comp, Dimension size) {
        comp.setPreferredSize(size);
        comp.setMaximumSize(size);
        comp.setMinimumSize(size);
    }
}
