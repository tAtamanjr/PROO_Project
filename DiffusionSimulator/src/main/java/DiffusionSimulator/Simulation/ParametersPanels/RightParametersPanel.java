package DiffusionSimulator.Simulation.ParametersPanels;

import DiffusionSimulator.PlotFrame;
import DiffusionSimulator.Simulation.SimulationMainClasses.SimulationFrame;
import DiffusionSimulator.Simulation.SimulationMainClasses.SimulationModel;

import javax.swing.JButton;
import javax.swing.JPanel;

import java.awt.BorderLayout;


public class RightParametersPanel extends JPanel {
    private final SimulationFrame view;
    private final SimulationModel model;
    private final ParameterPanel parameterPanel;

    public RightParametersPanel(SimulationFrame view, SimulationModel model) {
        this.view = view;
        this.model = model;
        this.parameterPanel = new ParameterPanel();

        this.setLayout(new BorderLayout());
        this.add(this.parameterPanel, BorderLayout.NORTH);

        JButton graphButton = new JButton("ShowGraph");
        graphButton.setEnabled(false);
        JButton startButton = new JButton("Start");

        graphButton.addActionListener(e -> {
            new PlotFrame("Simulation Graph", 700, 500, model.getParticles());
        });

        startButton.addActionListener(e -> {
           JButton b = (JButton) e.getSource();
           if (b.getText().equals("Start")) {
               b.setText("Reset");
               this.view.run();
               graphButton.setEnabled(true);
           } else {
               this.view.reset();
           }
        });

        this.add(graphButton, BorderLayout.CENTER);
        this.add(startButton, BorderLayout.SOUTH);
    }

    public double[] getParameters() {
        return parameterPanel.getParameters();
    }
}
