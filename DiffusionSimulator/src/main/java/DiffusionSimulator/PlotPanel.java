package DiffusionSimulator;

import java.awt.*;
import java.awt.geom.*; 
import java.util.*;
import javax.swing.*;

public class PlotPanel extends JPanel {

    private final int plotWidth = 700;
    private final int plotHeight = 500;
    private final int plotMargin =  0; 
    private final Color plotColor = Color.RED;

    private PlotDataModel model;

    public ArrayList<Point> plotPoints;
    private int numberOfPoints;

    public PlotPanel(ArrayList<Particle> inputData) {   
        super();        
        model = new PlotDataModel(inputData, plotWidth, plotHeight);
        setPreferredSize(new Dimension(plotWidth+plotMargin, plotHeight+plotMargin));       
        setBackground(Color.GRAY);

        numberOfPoints = model.getNumberOfParticles();

        plotPoints = new ArrayList<Point>();

        for (Integer energyPoint : model.getEnergyMap().keySet()) {
            Point newPoint = new Point(energyPoint, plotHeight - model.getEnergyMap().get(energyPoint));
            plotPoints.add(newPoint);   
        }  

        Collections.sort(plotPoints, new PointCompare());
    }

    @Override
    public void paintComponent(Graphics g) {        
        super.paintComponent(g);

        var g2d = (Graphics2D)g;

        g2d.setColor(plotColor);

        Point lastPoint = new Point(0,plotHeight);

        for (Point signlePoint : plotPoints) {
            g2d.drawLine(lastPoint.x,lastPoint.y, signlePoint.x, signlePoint.y);
            lastPoint.setLocation(signlePoint.x, signlePoint.y);
        }

        g2d.dispose();
    }  
}

class PointCompare implements Comparator<Point> {

public int compare(Point a, Point b) {
    if (a.x < b.x) {
        return -1;
    }
    else if (a.x > b.x) {
        return 1;
    }
    else {
        return 0;
    }
}
}
