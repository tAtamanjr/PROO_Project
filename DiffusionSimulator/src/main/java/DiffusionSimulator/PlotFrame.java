package DiffusionSimulator;

import DiffusionSimulator.Simulation.SimulationObjects.Particle;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.*;

import javax.imageio.ImageIO;
import javax.swing.*;

public class PlotFrame extends JFrame {
    private PlotDataModel model;
    private PlotPanel plotPanel;

    public PlotFrame(String title, int plotXSize, int plotYSize, HashSet<Particle> inputData) {
        super(title);

        model = new PlotDataModel(inputData, plotXSize, plotYSize);
        model.calculateData();
        //new Thread(model).start();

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
                            ImageIO.write(image, "png", new File("Energy_Plot.png"));
                        } 
                        catch (IOException ex) {
                            JOptionPane.showMessageDialog(new JFrame(), "Image couldn't be saved!");
                        } 
                    }
                }).start();

            }
        });

        var plotTitle = new JLabel("Particle energy statistic plot", SwingConstants.CENTER);
        plotTitle.setFont(new Font("Verdana",1,20));

        plotTitlePanel.add(plotTitle);
        plotTitlePanel.add(saveButton);
        
        add(plotTitlePanel, BorderLayout.NORTH);
        
        plotPanel = new PlotPanel(model);
        add(plotPanel, BorderLayout.CENTER);
        add(new PlotXLabel(model), BorderLayout.SOUTH);
        add(new PlotYLabel(model), BorderLayout.WEST);
        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setResizable(false);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
