package DiffusionSimulator;

import java.awt.*;
import java.awt.geom.*; 
import java.util.*;
import javax.swing.*;

public class PlotFrame extends JFrame {
    
    private PlotPanel plotPanel;

    public PlotFrame(String title, ArrayList<Particle> inputData) {
        super(title);

        plotPanel = new PlotPanel(inputData);

        JPanel xLabel = new JPanel();
        JPanel yLabel = new JPanel();
        JPanel titleLabel = new JPanel();

        add(plotPanel, BorderLayout.CENTER);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setResizable(false);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public ArrayList<Point> getP() {
        return plotPanel.plotPoints;
    }
}
