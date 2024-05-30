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

    private final LeftParametersPanel leftParametersPanel;
    private final RightParametersPanel rightParametersPanel;

    public SimulationFrame() {
        super("Diffusion Simulator");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());
        this.setResizable(false);

        this.world = new World<>();
        this.model = new SimulationModel(world);
        this.panel = new SimulationPanel(model, world);

        this.leftParametersPanel = new LeftParametersPanel(this);
        this.rightParametersPanel = new RightParametersPanel(this);

        this.add(this.leftParametersPanel, BorderLayout.WEST);
        this.add(this.panel, BorderLayout.CENTER);
        this.add(this.rightParametersPanel, BorderLayout.EAST);

        this.pack();

        this.setVisible(true);
    }

    public void stop() {
        this.panel.stop();
    }

    public void resume() {
        this.panel.resume();
    }

    public void makeStep() {
        this.panel.makeStep();
    }

    public void run() {
        this.model.setSimulationParameters(collectData());
        this.panel.run();
    }

    public void reset() {
        this.model.setSimulationParameters(collectData());
        this.panel.activateResetter();
    }

    private SimulationParameters collectData() {
        double[] leftParameters = this.leftParametersPanel.getParameters();
        double[] rightParameters = this.rightParametersPanel.getParameters();

        return new SimulationParameters(
                (int) leftParameters[0], (int) rightParameters[0],
                leftParameters[1], leftParameters[2], leftParameters[3],
                rightParameters[1], rightParameters[2], rightParameters[3]
        );
    }
}
