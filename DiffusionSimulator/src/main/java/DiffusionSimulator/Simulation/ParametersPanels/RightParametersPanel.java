package DiffusionSimulator.Simulation.ParametersPanels;

import DiffusionSimulator.EnergyPlotFrame;
import DiffusionSimulator.Simulation.SimulationMainClasses.SimulationFrame;
import DiffusionSimulator.Simulation.SimulationMainClasses.SimulationModel;

import javax.swing.JButton;
import javax.swing.JPanel;

import java.awt.*;

import static DiffusionSimulator.Simulation.Other.UsefulParametersAndMethods.setComponentSize;


public class RightParametersPanel extends JPanel {
    private final SimulationFrame view;
    private final ParameterPanel parameterPanel;

    public RightParametersPanel(SimulationFrame view, SimulationModel model) {
        this.view = view;
        this.parameterPanel = new ParameterPanel();

        this.setLayout(new BorderLayout());
        this.add(this.parameterPanel, BorderLayout.NORTH);

        JButton graphButton = new JButton("Plot Energy Statistic");
        graphButton.setEnabled(false);
        JButton startButton = new JButton("Start");
        setComponentSize(startButton, new Dimension(150, 50));

        graphButton.addActionListener(e -> {
             new EnergyPlotFrame("Diffusion Simulator Particle Energy Statistic Plot", 700, 500, 50, model);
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

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.add(graphButton, BorderLayout.NORTH);
        panel.add(startButton, BorderLayout.SOUTH);

        this.add(panel, BorderLayout.SOUTH);
    }

    public double[] getParameters() {
        return parameterPanel.getParameters();
    }
}
