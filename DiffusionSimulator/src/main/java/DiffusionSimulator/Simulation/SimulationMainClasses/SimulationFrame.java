package DiffusionSimulator.Simulation.SimulationMainClasses;

import DiffusionSimulator.Simulation.Other.SimulationParameters;
import DiffusionSimulator.Simulation.ParametersPanels.LeftParametersPanel;
import DiffusionSimulator.Simulation.ParametersPanels.RightParametersPanel;
import org.dyn4j.dynamics.Body;
import org.dyn4j.world.World;

import javax.swing.*;
import java.awt.*;


public class SimulationFrame  extends JFrame {
    public static void main(String[] args) {
        SimulationFrame frame = new SimulationFrame();
    }

    private final SimulationModel model;
    private final SimulationPanel panel;
    private final World<Body> world;

    public SimulationFrame() {
        super("Diffusion Simulator");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());
        this.setResizable(false);

        this.world = new World<>();
        this.model = new SimulationModel(world);
        this.panel = new SimulationPanel(model, world);

        this.add(new LeftParametersPanel(this), BorderLayout.WEST);
        this.add(this.panel, BorderLayout.CENTER);
        this.add(new RightParametersPanel(this), BorderLayout.EAST);

        this.pack();

        this.setVisible(true);
    }

    public void run() {
        this.model.setSimulationParameters(new SimulationParameters(100, 100, 4, 1, 100, 6, 2, 150));
        this.panel.run();
    }

    public void reset() {
        this.panel.reset();
    }
}
