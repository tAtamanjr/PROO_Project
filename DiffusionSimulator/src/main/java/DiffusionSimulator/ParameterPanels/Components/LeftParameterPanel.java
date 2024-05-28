package DiffusionSimulator.ParameterPanels.Components;

import javax.swing.*;

public class LeftParameterPanel extends JPanel {
    public LeftParameterPanel() {
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.add(new ParameterPanel());
        this.add(new PauseButton());
    }
}
