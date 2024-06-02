package DiffusionSimulator.Simulation.ParametersPanels;

import DiffusionSimulator.Simulation.SimulationMainClasses.SimulationFrame;

import javax.swing.JButton;
import javax.swing.JPanel;

import java.awt.BorderLayout;


public class RightParametersPanel extends JPanel {
    private final SimulationFrame view;
    private final ParameterPanel parameterPanel;

    public RightParametersPanel(SimulationFrame view) {
        this.view = view;
        this.parameterPanel = new ParameterPanel();

        this.setLayout(new BorderLayout());
        this.add(this.parameterPanel, BorderLayout.EAST);

        JButton button = new JButton("Start");

        button.addActionListener(e -> {
           JButton b = (JButton) e.getSource();
           if (b.getText().equals("Start")) {
               b.setText("Reset");
               this.view.run();
           } else {
               this.view.reset();
           }
        });

        this.add(button, BorderLayout.SOUTH);
    }

    public double[] getParameters() {
        return parameterPanel.getParameters();
    }
}
