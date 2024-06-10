package DiffusionSimulator.Simulation.Graphs;

import static java.awt.Font.BOLD;

import DiffusionSimulator.Simulation.SimulationMainClasses.SimulationModel;

import java.awt.image.BufferedImage;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.Graphics2D;
import java.awt.Container;
import java.awt.Font;

import java.io.IOException;
import java.io.File;

import javax.imageio.ImageIO;

import javax.swing.SwingConstants;
import javax.swing.JOptionPane;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.JLabel;

public class VelocityPlotFrame extends JFrame {

    private PlotXLabel XLabel;
    private PlotData model;

    public VelocityPlotFrame(String title, int plotXSize, int plotYSize, int refreshPeriod, SimulationModel particleModel) {
        super(title);

        model = new VelocityPlotData(particleModel, plotXSize, plotYSize, refreshPeriod);
        model.setView(this);

        PlotPanel plotPanel = new PlotPanel(model);
        add(plotPanel, BorderLayout.CENTER);
        XLabel = new PlotXLabel(model,"Velocity [%] v_max = "," microns/s");
        add(XLabel, BorderLayout.SOUTH);
        add(new PlotYLabel(model), BorderLayout.WEST);

        var plotTitlePanel = new JPanel();
        var plotTitlePanelLayout = new GridLayout();
        plotTitlePanel.setLayout(plotTitlePanelLayout);

        var saveButton = getSaveButton();

        var plotTitle = new JLabel("Particle velocity statistic plot", SwingConstants.CENTER);
        plotTitle.setFont(new Font("Verdana",BOLD,20));

                var xScaleSliderPanel = new JPanel();
        xScaleSliderPanel.setLayout(new BorderLayout());

        var xScaleSlider = new JSlider(10,100,100);
        xScaleSlider.setPaintTicks(true);
        xScaleSlider.setPaintLabels(true);
        xScaleSlider.setMajorTickSpacing(10);
        xScaleSlider.setSnapToTicks(true);

        xScaleSlider.addChangeListener((e) -> {
            JSlider s = (JSlider) e.getSource();
            if (!s.getValueIsAdjusting()) {
                XLabel.setMaxProcentage(s.getValue());
                model.setMaxProcentage(s.getValue());
            }
        });

        var xScaleSliderLabel = new JLabel();
        xScaleSliderLabel.setFont(new Font("Verdana",Font.PLAIN,14));
        xScaleSliderLabel.setText("Set max velocity value scale");

        xScaleSliderPanel.add(xScaleSlider, BorderLayout.SOUTH);
        xScaleSliderPanel.add(xScaleSliderLabel, BorderLayout.CENTER);

        plotTitlePanel.add(plotTitle);
        plotTitlePanel.add(xScaleSliderPanel);
        plotTitlePanel.add(saveButton);
        
        add(plotTitlePanel, BorderLayout.NORTH);
        
        pack();
        setResizable(false);
        setLocationRelativeTo(null);
        setVisible(true);
        new Thread(model).start();
    }

    private JButton getSaveButton() {
        var saveButton = new JButton("Save plot as image in current directory");

        saveButton.addActionListener(evt -> new Thread(() -> {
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
        }).start());
        return saveButton;
    }
}
