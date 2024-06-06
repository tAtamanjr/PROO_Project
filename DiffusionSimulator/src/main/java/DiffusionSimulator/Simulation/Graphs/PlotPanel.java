package DiffusionSimulator.Simulation.Graphs;

import DiffusionSimulator.Simulation.Other.PointComparator;

import java.awt.*;
import java.util.*;
import javax.swing.*;

public class PlotPanel extends JPanel {

    private final int plotWidth;
    private final int plotHeight;
    private final int plotMargin =  0; 
    private final Color plotColor = Color.RED;

    private PlotData model;

    public ArrayList<Point> plotPoints;

    public PlotPanel(PlotData model) {   
        super();  

        this.model = model;
        plotWidth = model.getXScale();
        plotHeight = model.getYScale();

        setPreferredSize(new Dimension(plotWidth+plotMargin, plotHeight+plotMargin));       
        setBackground(Color.GRAY);

        plotPoints = new ArrayList<>();


    }

    @Override
    public void paintComponent(Graphics g) {        
        super.paintComponent(g);

        var g2d = (Graphics2D)g;

        g2d.setColor(plotColor);

        plotPoints.clear();

        for (Integer energyPoint : this.model.getPlotPoints().keySet()) {
            Point newPoint = new Point(energyPoint, plotHeight - this.model.getPlotPoints().get(energyPoint));
            plotPoints.add(newPoint);   
        }  

        plotPoints.sort(new PointComparator());

        Point lastPoint = new Point(0,plotHeight);

        for (Point signlePoint : plotPoints) {
            g2d.drawLine(lastPoint.x,lastPoint.y, signlePoint.x, signlePoint.y);
            lastPoint.setLocation(signlePoint.x, signlePoint.y);
        }

        g2d.dispose();
    }  
}
