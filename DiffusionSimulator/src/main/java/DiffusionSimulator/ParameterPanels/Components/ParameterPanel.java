package DiffusionSimulator.ParameterPanels.Components;

import javax.swing.*;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Dimension;

public class ParameterPanel extends JPanel {
    private static final Dimension sizeMainPanel = new Dimension(150, 400);
    private static final Dimension sizePanel = new Dimension(150, 100);
    private static final Dimension sizeComp = new Dimension(150, 50);

    public ParameterPanel() {
        setSizes(this, sizeMainPanel);
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.add(getPanel("Mass", new int[] {10, 50, 5, 20}));
        this.add(getPanel("Size", new int[] {10, 50, 5, 20}));
        this.add(getPanel("Speed", new int[] {50, 250, 25, 100}));
        this.add(getPanel("Count", new int[] {20, 100, 10, 40}));
    }

    private static void setSizes(JComponent comp, Dimension size) {
        comp.setPreferredSize(size);
        comp.setMaximumSize(size);
        comp.setMinimumSize(size);
    }

    public JPanel getPanel(String text, int[] params) {
        JPanel panel = new JPanel();
        setSizes(panel, sizePanel);

        JLabel label = new JLabel();
        setSizes(label, sizeComp);
        label.setText(text + ": " + (params[1] + params[0]) / 2);

        JSlider slider = getSlider(label, text, params);

        GridBagLayout l = new GridBagLayout();
        panel.setLayout(l);
        GridBagConstraints c = new GridBagConstraints();

        c.gridx = 1;
        c.gridy = 1;
        l.setConstraints(label, c);
        panel.add(label);

        c.gridx = 1;
        c.gridy = 2;
        l.setConstraints(slider, c);
        panel.add(slider);

        return panel;
    }

    private static JSlider getSlider(JLabel label, String text, int[] params) {
        JSlider slider = new JSlider(params[0], params[1]);
        setSizes(slider, sizeComp);
        slider.setMinorTickSpacing(params[2]);
        slider.setMajorTickSpacing(params[3]);
        slider.setPaintTicks(true);
        slider.setPaintLabels(true);
        slider.addChangeListener((e) -> {
            JSlider s = (JSlider) e.getSource();
            if (!s.getValueIsAdjusting()) {
                int v = s.getValue();
                label.setText(text + ": " + v);
            }
        });
        return slider;
    }
}
