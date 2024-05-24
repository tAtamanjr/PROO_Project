package DiffusionSimulator.ParameterPanels;

import DiffusionSimulator.ParameterPanels.Components.ParameterPanel;

import javax.swing.*;

public class test {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Diffusion Simulator");

        frame.add(new ParameterPanel());

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
