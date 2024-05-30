package DiffusionSimulator.Simulation.ParametersPanels;

import javax.swing.BoxLayout;
import javax.swing.JSlider;
import javax.swing.JLabel;
import javax.swing.JPanel;

import java.awt.BorderLayout;
import java.awt.Dimension;

import static DiffusionSimulator.Simulation.Other.UsefulParametersAndMethods.setComponentSize;

public class ParameterPanel extends JPanel {
    private JSlider amount;
    private JSlider size;
    private JSlider mass;
    private JSlider speed;

    public ParameterPanel() {
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        JPanel countPanel = countPanel();
        JPanel sizePanel = sizePanel();
        JPanel massPanel = massPanel();
        JPanel speedPanel = speedPanel();

        this.add(countPanel);
        this.add(sizePanel);
        this.add(massPanel);
        this.add(speedPanel);
    }

    private JPanel countPanel() {
        JPanel panel = new JPanel();
        setComponentSize(panel, new Dimension(150, 100));
        panel.setLayout(new BorderLayout());

        JLabel label = new JLabel("Amount: 100");
        setComponentSize(label, new Dimension(150, 20));

        this.amount = new JSlider(25, 175, 100);
        setComponentSize(this.amount, new Dimension(150, 40));
        this.amount.setMinorTickSpacing(25);
        this.amount.setMajorTickSpacing(75);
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

        JLabel label = new JLabel("Size: 25");
        setComponentSize(label, new Dimension(150, 20));

        this.size = new JSlider(10, 50, 25);
        setComponentSize(this.size, new Dimension(150, 40));
        this.size.setMinorTickSpacing(10);
        this.size.setMajorTickSpacing(20);
        this.size.setPaintLabels(true);
        this.size.setPaintTicks(true);
        this.size.addChangeListener((e) -> {
            JSlider s = (JSlider) e.getSource();
            if (!s.getValueIsAdjusting()) {
                int value = s.getValue();
                label.setText("Size: " + value);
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

        JLabel label = new JLabel("Mass: 5");
        setComponentSize(label, new Dimension(150, 20));

        this.mass = new JSlider(1, 10, 5);
        setComponentSize(this.mass, new Dimension(150, 40));
        this.mass.setMinorTickSpacing(1);
        this.mass.setMajorTickSpacing(3);
        this.mass.setPaintLabels(true);
        this.mass.setPaintTicks(true);
        this.mass.addChangeListener((e) -> {
            JSlider s = (JSlider) e.getSource();
            if (!s.getValueIsAdjusting()) {
                int value = s.getValue();
                label.setText("Mass: " + value);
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

        JLabel label = new JLabel("Speed: 100");
        setComponentSize(label, new Dimension(150, 20));

        this.speed = new JSlider(50, 250, 100);
        setComponentSize(this.speed, new Dimension(150, 40));
        this.speed.setMinorTickSpacing(50);
        this.speed.setMajorTickSpacing(100);
        this.speed.setPaintLabels(true);
        this.speed.setPaintTicks(true);
        this.speed.addChangeListener((e) -> {
            JSlider s = (JSlider) e.getSource();
            if (!s.getValueIsAdjusting()) {
                int value = s.getValue();
                label.setText("Speed: " + value);
            }
        });

        panel.add(label, BorderLayout.NORTH);
        panel.add(this.speed, BorderLayout.CENTER);

        return panel;
    }

    public double[] getParameters() {
        return new double[] {
                this.amount.getValue(),
                (double) this.size.getValue() / 10,
                this.mass.getValue(),
                this.speed.getValue()};
    }
}
