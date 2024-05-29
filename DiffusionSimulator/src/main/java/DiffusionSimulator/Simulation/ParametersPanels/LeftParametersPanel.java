package DiffusionSimulator.Simulation.ParametersPanels;

import javax.swing.*;
import java.awt.*;

import static DiffusionSimulator.Simulation.Other.UsefulParametersAndMethods.setComponentSize;

public class LeftParametersPanel extends JPanel {
    private final JFrame view;
    private final ParameterPanel parameterPanel;

    public LeftParametersPanel(JFrame view) {
        this.view = view;
        this.parameterPanel = new ParameterPanel();

        this.setLayout(new BorderLayout());
        this.add(this.parameterPanel, BorderLayout.EAST);

        JButton pauseButton = new JButton("Pause");
        setComponentSize(pauseButton, new Dimension(100, 50));
        JButton stepButton = new JButton("Step");
        setComponentSize(stepButton, new Dimension(50, 50));
        stepButton.setEnabled(false);

        pauseButton.addActionListener(e -> {
           JButton button = (JButton) e.getSource();
           if (button.getText().equals("Pause")) {
               button.setText("Resume");
               stepButton.setEnabled(true);
           } else {
               button.setText("Pause");
               stepButton.setEnabled(false);
           }
        });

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
