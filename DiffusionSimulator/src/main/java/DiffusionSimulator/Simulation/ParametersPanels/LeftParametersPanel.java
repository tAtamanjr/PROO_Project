package DiffusionSimulator.Simulation.ParametersPanels;

import DiffusionSimulator.Simulation.SimulationMainClasses.SimulationFrame;

import javax.swing.JButton;
import javax.swing.JPanel;

import java.awt.BorderLayout;
import java.awt.Dimension;

import static DiffusionSimulator.Simulation.Other.UsefulParametersAndMethods.setComponentSize;

public class LeftParametersPanel extends JPanel {
    private final SimulationFrame view;
    private final ParameterPanel parameterPanel;

    public LeftParametersPanel(SimulationFrame view) {
        this.view = view;
        this.parameterPanel = new ParameterPanel();

        this.setLayout(new BorderLayout());
        this.add(this.parameterPanel, BorderLayout.EAST);

        JButton pauseButton = new JButton("Pause");
        setComponentSize(pauseButton, new Dimension(100, 50));
        JButton stepButton = new JButton("Step");
        setComponentSize(stepButton, new Dimension(50, 50));

        pauseButton.addActionListener(e -> {
           JButton button = (JButton) e.getSource();
           if (button.getText().equals("Pause")) {
               button.setText("Resume");
               this.view.stop();
           } else {
               button.setText("Pause");
               this.view.resume();
           }
        });

        stepButton.addActionListener(e -> this.view.makeStep());

        JPanel buttonsPanel = new JPanel();
        buttonsPanel.setLayout(new BorderLayout());
        buttonsPanel.add(pauseButton, BorderLayout.WEST);
        buttonsPanel.add(stepButton, BorderLayout.EAST);

        this.add(buttonsPanel, BorderLayout.SOUTH);
    }

    public double[] getParameters() {
        return parameterPanel.getParameters();
    }
}
