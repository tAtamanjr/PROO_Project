package DiffusionSimulator.Simulation.Graphs;

import static java.awt.Color.BLACK;
import static java.awt.Font.BOLD;

import javax.swing.JPanel;

import java.awt.BasicStroke;
import java.awt.Graphics2D;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Color;
import java.awt.Font;

public class PlotXLabel extends JPanel {
    protected final int xLabelWidth;
    protected final int xLabelHeight = 50;
    protected final int xLabelMargin =  100; 
    protected final Color xLabelColor = BLACK;
    protected final int scaleMarkers = 20;

    protected PlotData model;
    
    protected String xLabelText = "X Label Value_max =";
    protected String xLabelUnit = " Unit";

    public PlotXLabel(PlotData model, String xLabelText, String xLabelUnit) {   
        super();        
        this.xLabelText = xLabelText;
        this.xLabelUnit = xLabelUnit;
        this.model = model;
        xLabelWidth = this.model.getXScale();

        setPreferredSize(new Dimension(xLabelWidth+xLabelMargin, xLabelHeight));       
    }

    @Override
    public void paintComponent(Graphics g) {        
        super.paintComponent(g);

        var g2d = (Graphics2D)g;

        g2d.setColor(xLabelColor);
        g2d.setFont(new Font("Verdana",BOLD,15));

        for(int i = 1; i < scaleMarkers; i++) {
            g2d.drawLine(i*xLabelWidth/scaleMarkers +xLabelMargin, 0, i*xLabelWidth/scaleMarkers +xLabelMargin, xLabelHeight-40);
            g2d.drawString((int)((double)i/(double)scaleMarkers*100.0) + "", i*xLabelWidth/scaleMarkers +xLabelMargin - 10, xLabelHeight-25);
        }
        
        g2d.drawString("0", xLabelMargin-15, xLabelHeight/2-5);

        g2d.setStroke(new BasicStroke(5));

        g2d.drawLine(xLabelMargin, 0, xLabelWidth+xLabelMargin, 0);

        g2d.setFont(new Font("Verdana",BOLD,20));
        g2d.drawString(xLabelText + (float)model.getMaxValue() + xLabelUnit, xLabelWidth/2, xLabelHeight-5);

        g2d.dispose();
    }  
}
