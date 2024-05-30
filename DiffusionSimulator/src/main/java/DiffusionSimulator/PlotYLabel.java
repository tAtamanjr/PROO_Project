package DiffusionSimulator;

import java.awt.*;
import javax.swing.*;

public class PlotYLabel extends JPanel {

    private final int yLabelWidth = 50;
    private final int yLabelHeight;
 
    private final Color yLabelColor = Color.BLACK;

    private PlotDataModel model;

    public PlotYLabel(PlotDataModel model) {   
        super();        
        this.model = model;
        yLabelHeight = this.model.getYScale();

        setPreferredSize(new Dimension(yLabelWidth, yLabelHeight));       
        setBackground(Color.WHITE);
    }

    @Override
    public void paintComponent(Graphics g) {        
        super.paintComponent(g);

        var g2d = (Graphics2D)g;

        g2d.setColor(yLabelColor);

        g2d.setStroke(new BasicStroke(5));

        g2d.drawLine(yLabelWidth, yLabelHeight, yLabelWidth, 0);

        g2d.dispose();
    }  
}