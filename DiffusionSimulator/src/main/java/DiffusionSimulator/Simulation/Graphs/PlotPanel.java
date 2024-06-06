package DiffusionSimulator.Simulation.Graphs;

import static java.awt.Color.RED;

import DiffusionSimulator.Simulation.Other.PointComparator;

import javax.swing.JPanel;

import java.util.ArrayList;

import java.awt.Graphics2D;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Color;
import java.awt.Point;

public class PlotPanel extends JPanel {
    public ArrayList<Point> plotPoints;

    private final int plotHeight;
    private final Color plotColor = RED;

    private final PlotData model;

    public PlotPanel(PlotData model) {   
        super();  

        this.model = model;
        int plotWidth = model.getXScale();
        plotHeight = model.getYScale();

        int plotMargin = 0;
        setPreferredSize(new Dimension(plotWidth + plotMargin, plotHeight+ plotMargin));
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
