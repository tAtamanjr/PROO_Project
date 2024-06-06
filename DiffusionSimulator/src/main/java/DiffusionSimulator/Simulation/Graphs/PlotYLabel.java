package DiffusionSimulator.Simulation.Graphs;

import static java.awt.Font.BOLD;

import java.awt.*;
import java.awt.geom.AffineTransform;

import javax.swing.*;

public class PlotYLabel extends JPanel {

    private final int yLabelWidth = 100;
    private final int yLabelHeight;
    private final Color yLabelColor = Color.BLACK;

    private final PlotData model;

    public PlotYLabel(PlotData model) {   
        super();        
        this.model = model;
        yLabelHeight = this.model.getYScale();

        setPreferredSize(new Dimension(yLabelWidth, yLabelHeight));       
        //setBackground(Color.WHITE);
    }

    @Override
    public void paintComponent(Graphics g) {        
        super.paintComponent(g);

        var g2d = (Graphics2D)g;

        g2d.setColor(yLabelColor);
        g2d.setFont(new Font("Verdana",BOLD,15));

        int scaleMarkers = 20;
        for(int i = 1; i < scaleMarkers; i++) {
            g2d.drawLine(yLabelWidth, i*yLabelHeight/ scaleMarkers, yLabelWidth-10, i*yLabelHeight/ scaleMarkers);
            g2d.drawString((int)(((double)(scaleMarkers - i)/(double) scaleMarkers) * model.getMaxValueCount()) + "", yLabelWidth - 50, i*yLabelHeight/ scaleMarkers + 6);
        }

        g2d.setStroke(new BasicStroke(5));

        g2d.drawLine(yLabelWidth, yLabelHeight, yLabelWidth, 0);

        Font font = new Font("Verdana",BOLD,20);
        AffineTransform affineTransform = new AffineTransform();
        affineTransform.rotate(Math.toRadians(270), 0, 0);
        Font rotatedFont = font.deriveFont(affineTransform);
        g2d.setFont(rotatedFont);
        g2d.drawString("Particle Count N = " + model.getNumberOfParticles(),yLabelWidth/2-25,yLabelHeight/2+150);

        g2d.dispose();
    }  
}