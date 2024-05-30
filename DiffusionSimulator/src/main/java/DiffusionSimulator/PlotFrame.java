package DiffusionSimulator;

import java.awt.*;
import java.util.*;
import javax.swing.*;

public class PlotFrame extends JFrame {
    
    private PlotDataModel model;
    private PlotPanel plotPanel;

    public PlotFrame(String title, int plotXSize, int plotYSize, ArrayList<Particle> inputData) {
        super(title);

        model = new PlotDataModel(inputData, plotXSize, plotYSize);
        plotPanel = new PlotPanel(model);


        var plotTitle = new JLabel("Particle energy statistics plot", SwingConstants.CENTER);
        plotTitle.setFont(new Font("Verdana",1,20));
        add(plotTitle, BorderLayout.NORTH);

        add(new PlotYLabel(model), BorderLayout.WEST);
        add(new PlotXLabel(model), BorderLayout.SOUTH);
        add(plotPanel, BorderLayout.CENTER);
        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setResizable(false);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
