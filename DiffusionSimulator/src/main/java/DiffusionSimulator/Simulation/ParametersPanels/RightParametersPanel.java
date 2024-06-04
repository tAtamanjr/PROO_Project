package DiffusionSimulator.Simulation.ParametersPanels;

import DiffusionSimulator.EnergyPlotFrame;
import DiffusionSimulator.VelocityPlotFrame;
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

        JButton energyButton = new JButton("Plot Energy Statistic");
        energyButton.setEnabled(false);
        JButton speedButton = new JButton("Plot Speed Statistic");
        speedButton.setEnabled(false);
        JButton startButton = new JButton("Start");
        setComponentSize(startButton, new Dimension(150, 50));

        energyButton.addActionListener(e -> {
            new EnergyPlotFrame("Diffusion Simulator Particle Velocity Statistic Plot", 700, 500, 50, model);
        });

        speedButton.addActionListener(e -> {
            new VelocityPlotFrame("Diffusion Simulator Particle Velocity Statistic Plot", 700, 500, 50, model);
        });

        speedButton.addActionListener(e -> {
            new PlotFrame("Diffusion Simulator Particle Energy Statistic Plot", 700, 500, model.getParticles());
        });

        startButton.addActionListener(e -> {
           JButton b = (JButton) e.getSource();
           if (b.getText().equals("Start")) {
               b.setText("Reset");
               this.view.run();
               energyButton.setEnabled(true);
               speedButton.setEnabled(true);
           } else {
               this.view.reset();
           }
        });

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.add(energyButton, BorderLayout.NORTH);
        panel.add(speedButton, BorderLayout.CENTER);
        panel.add(startButton, BorderLayout.SOUTH);

        this.add(panel, BorderLayout.SOUTH);
    }

    public double[] getParameters() {
        return parameterPanel.getParameters();
    }
}
