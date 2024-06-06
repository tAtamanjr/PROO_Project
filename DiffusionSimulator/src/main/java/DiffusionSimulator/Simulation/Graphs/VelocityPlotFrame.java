package DiffusionSimulator.Simulation.Graphs;

import DiffusionSimulator.Simulation.SimulationMainClasses.SimulationModel;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.*;

public class VelocityPlotFrame extends JFrame {
    private PlotData model;
    private PlotPanel plotPanel;

    public VelocityPlotFrame(String title, int plotXSize, int plotYSize, int refreshPeriod, SimulationModel particleModel) {
        super(title);

        model = new VelocityPlotData(particleModel, plotXSize, plotYSize, refreshPeriod);
        model.setView(this);

        plotPanel = new PlotPanel(model);
        add(plotPanel, BorderLayout.CENTER);
        add(new PlotXLabel(model,"Velocity [%] v_max = "," m/s"), BorderLayout.SOUTH);
        add(new PlotYLabel(model), BorderLayout.WEST);

        var plotTitlePanel = new JPanel();
        var plotTitlePanelLayout = new GridLayout();
        plotTitlePanel.setLayout(plotTitlePanelLayout);

        var saveButton = new JButton("Save plot as image in current directory");

        saveButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                new Thread(new Runnable() {
                    public void run() {
                        try {
                            Container contentPane = getContentPane();
                            BufferedImage image = new BufferedImage(contentPane.getWidth(), contentPane.getHeight(), BufferedImage.TYPE_INT_RGB);
                            Graphics2D g2d = image.createGraphics();
                            contentPane.printAll(g2d);
                            g2d.dispose();
                            ImageIO.write(image, "png", new File("Velocity_Plot.png"));
                        } 
                        catch (IOException ex) {
                            JOptionPane.showMessageDialog(new JFrame(), "Image couldn't be saved!");
                        } 
                    }
                }).start();

            }
        });

        var plotTitle = new JLabel("Particle velocity statistic plot", SwingConstants.CENTER);
        plotTitle.setFont(new Font("Verdana",1,20));

        plotTitlePanel.add(plotTitle);
        plotTitlePanel.add(saveButton);
        
        add(plotTitlePanel, BorderLayout.NORTH);
        
        pack();
        setResizable(false);
        setLocationRelativeTo(null);
        setVisible(true);
        new Thread(model).start();
    }
}
