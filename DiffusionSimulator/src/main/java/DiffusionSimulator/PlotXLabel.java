package DiffusionSimulator;

import java.awt.*;
import javax.swing.*;

public class PlotXLabel extends JPanel {

    private final int xLabelWidth;
    private final int xLabelHeight = 50;
    private final int xLabelMargin =  50; 
    private final Color xLabelColor = Color.BLACK;

    private PlotDataModel model;

    public PlotXLabel(PlotDataModel model) {   
        super();        
        this.model = model;
        xLabelWidth = this.model.getXScale();

        setPreferredSize(new Dimension(xLabelWidth+xLabelMargin, xLabelHeight));       
        setBackground(Color.WHITE);
    }

    @Override
    public void paintComponent(Graphics g) {        
        super.paintComponent(g);

        var g2d = (Graphics2D)g;

        var xTitle = new JLabel("Particle energy statistics plot", SwingConstants.CENTER);
        xTitle.setFont(new Font("Verdana",1,20));
        add(xTitle);

        g2d.setColor(xLabelColor);

        g2d.setStroke(new BasicStroke(5));

        g2d.drawLine(xLabelMargin, 0, xLabelWidth+xLabelMargin, 0);
        //g2d.drawLine(xLabelWidth, 0, xLabelWidth, xLabelHeight);
        //g2d.drawLine(xLabelWidth, xLabelHeight, xLabelWidth + xLabelMargin, xLabelHeight/2);
        //g2d.drawLine(xLabelWidth, 0, xLabelWidth + xLabelMargin, xLabelHeight/2);

        g2d.dispose();

    }  
}
