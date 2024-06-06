package DiffusionSimulator.Simulation.ParametersPanels;

import static DiffusionSimulator.Simulation.Other.UsefulParametersAndMethods.setComponentSize;

import javax.swing.BoxLayout;
import javax.swing.JSlider;
import javax.swing.JLabel;
import javax.swing.JPanel;

import java.awt.BorderLayout;
import java.awt.Dimension;

public class ParameterPanel extends JPanel {
    private JSlider amount;
    private JSlider size;
    private JSlider mass;
    private JSlider speed;

    public ParameterPanel() {
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        JPanel amountPanel = amountPanel();
        JPanel sizePanel = sizePanel();
        JPanel massPanel = massPanel();
        JPanel speedPanel = speedPanel();

        this.add(amountPanel);
        this.add(sizePanel);
        this.add(massPanel);
        this.add(speedPanel);
    }

    private JPanel amountPanel() {
        JPanel panel = new JPanel();
        setComponentSize(panel, new Dimension(150, 100));
        panel.setLayout(new BorderLayout());

        JLabel label = new JLabel("Amount: 550");
        setComponentSize(label, new Dimension(150, 20));

        this.amount = new JSlider(100, 1000, 550);
        setComponentSize(this.amount, new Dimension(150, 40));
        this.amount.setMinorTickSpacing(100);
        this.amount.setMajorTickSpacing(300);
        this.amount.setPaintLabels(true);
        this.amount.setPaintTicks(true);
        this.amount.addChangeListener((e) -> {
            JSlider s = (JSlider) e.getSource();
            if (!s.getValueIsAdjusting()) {
                int value = s.getValue();
                label.setText("Amount: " + value);
            }
        });

        panel.add(label, BorderLayout.NORTH);
        panel.add(this.amount, BorderLayout.CENTER);

        return panel;
    }

    private JPanel sizePanel() {
        JPanel panel = new JPanel();
        setComponentSize(panel, new Dimension(150, 100));
        panel.setLayout(new BorderLayout());

        JLabel label = new JLabel("Size [microns]: 6");
        setComponentSize(label, new Dimension(150, 20));

        this.size = new JSlider(2, 10, 6);
        setComponentSize(this.size, new Dimension(150, 40));
        this.size.setMinorTickSpacing(1);
        this.size.setMajorTickSpacing(4);
        this.size.setPaintLabels(true);
        this.size.setPaintTicks(true);
        this.size.addChangeListener((e) -> {
            JSlider s = (JSlider) e.getSource();
            if (!s.getValueIsAdjusting()) {
                int value = s.getValue();
                label.setText("Size [micron]: " + value);
            }
        });

        panel.add(label, BorderLayout.NORTH);
        panel.add(this.size, BorderLayout.CENTER);

        return panel;
    }

    private JPanel massPanel() {
        JPanel panel = new JPanel();
        setComponentSize(panel, new Dimension(150, 100));
        panel.setLayout(new BorderLayout());

        JLabel label = new JLabel("Mass [rg]: 55");
        setComponentSize(label, new Dimension(150, 20));

        this.mass = new JSlider(10, 100, 55);
        setComponentSize(this.mass, new Dimension(150, 40));
        this.mass.setMinorTickSpacing(10);
        this.mass.setMajorTickSpacing(30);
        this.mass.setPaintLabels(true);
        this.mass.setPaintTicks(true);
        this.mass.addChangeListener((e) -> {
            JSlider s = (JSlider) e.getSource();
            if (!s.getValueIsAdjusting()) {
                int value = s.getValue();
                label.setText("Mass [rg]: " + value);
            }
        });

        panel.add(label, BorderLayout.NORTH);
        panel.add(this.mass, BorderLayout.CENTER);

        return panel;
    }

    private JPanel speedPanel() {
        JPanel panel = new JPanel();
        setComponentSize(panel, new Dimension(150, 100));
        panel.setLayout(new BorderLayout());

        JLabel label = new JLabel("Speed [microns/s]: 110");
        setComponentSize(label, new Dimension(150, 20));

        this.speed = new JSlider(20, 200, 110);
        setComponentSize(this.speed, new Dimension(150, 40));
        this.speed.setMinorTickSpacing(30);
        this.speed.setMajorTickSpacing(90);
        this.speed.setPaintLabels(true);
        this.speed.setPaintTicks(true);
        this.speed.addChangeListener((e) -> {
            JSlider s = (JSlider) e.getSource();
            if (!s.getValueIsAdjusting()) {
                int value = s.getValue();
                label.setText("Speed [microns/s]: " + value);
            }
        });

        panel.add(label, BorderLayout.NORTH);
        panel.add(this.speed, BorderLayout.CENTER);

        return panel;
    }

    public double[] getParameters() {
        return new double[] {
                this.amount.getValue(),
                (double) this.size.getValue(),
                this.mass.getValue(),
                this.speed.getValue()};
    }
}
