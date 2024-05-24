package DiffusionSimulator.ParameterPanels.Components;

import javax.swing.BoxLayout;
import javax.swing.JPanel;

public class LeftParameterPanel extends JPanel {
        public LeftParameterPanel() {
            this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
            this.add(new ParameterPanel());

        }
}
