package DiffusionSimulator.Simulation.Other;

import static java.awt.Color.GREEN;
import static java.awt.Color.RED;

import org.dyn4j.geometry.Vector2;

import javax.swing.JComponent;

import java.awt.Dimension;
import java.awt.Component;
import java.awt.Color;


public class UsefulParametersAndMethods {
    public static final Color colorForLeftSideParticles = GREEN;
    public static final Color colorForRightSideParticles = RED;
    public static final double fieldSize = 200;
    public static final double cameraScale = 3;
    public static final double NANO_TO_BASE = 1.0e9;

    public static  Vector2 getVelocityForParticle(double speed) {
        double x = Math.random() * speed - speed / 2;
        double y = ((Math.random() <= 0.5) ? -1 : 1) * Math.sqrt(speed * speed - x * x);

        return new Vector2(x, y);
    }

    public static void setComponentSize(JComponent comp, Dimension size) {
        comp.setPreferredSize(size);
        comp.setMinimumSize(size);
        comp.setMaximumSize(size);
    }

    public static void setComponentSize(Component comp, Dimension size) {
        comp.setPreferredSize(size);
        comp.setMinimumSize(size);
        comp.setMaximumSize(size);
    }
}
