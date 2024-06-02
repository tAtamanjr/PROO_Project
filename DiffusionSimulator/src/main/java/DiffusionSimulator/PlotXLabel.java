package DiffusionSimulator;

import java.awt.*;
import javax.swing.*;

public class PlotXLabel extends JPanel {

    private final int xLabelWidth;
    private final int xLabelHeight = 50;
    private final int xLabelMargin =  100; 
    private final Color xLabelColor = Color.BLACK;
    private final int scaleMarkers = 20;

    private PlotDataModel model;

    public PlotXLabel(PlotDataModel model) {   
        super();        
        this.model = model;
        xLabelWidth = this.model.getXScale();

        setPreferredSize(new Dimension(xLabelWidth+xLabelMargin, xLabelHeight));       
        //setBackground(Color.WHITE);
    }

    @Override
    public void paintComponent(Graphics g) {        
        super.paintComponent(g);

        var g2d = (Graphics2D)g;

        g2d.setColor(xLabelColor);
        g2d.setFont(new Font("Verdana",1,15));

        for(int i = 1; i < scaleMarkers; i++) {
            g2d.drawLine(i*xLabelWidth/scaleMarkers +xLabelMargin, 0, i*xLabelWidth/scaleMarkers +xLabelMargin, xLabelHeight-40);
            g2d.drawString((int)((double)i/(double)scaleMarkers*100.0) + "", i*xLabelWidth/scaleMarkers +xLabelMargin - 10, xLabelHeight-25);
        }
        
        g2d.drawString("0", xLabelMargin-15, xLabelHeight/2-5);

        g2d.setStroke(new BasicStroke(5));

        g2d.drawLine(xLabelMargin, 0, xLabelWidth+xLabelMargin, 0);

        g2d.setFont(new Font("Verdana",1,20));
        g2d.drawString("Energy[%] Emax =" + (float)model.getMaxEnergy() + " J", xLabelWidth/2, xLabelHeight-5);

        g2d.dispose();

    }  
}
