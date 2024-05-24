package DiffusionSimulator.SimulationClasses.Particles;

import static java.awt.Color.*;

import org.dyn4j.collision.CategoryFilter;
import org.dyn4j.dynamics.BodyFixture;
import org.dyn4j.geometry.Geometry;

import java.awt.Color;

public class ParticleParams {
    private final double fieldSize;
    private final Color color = getRandomColor();

    private final double radius;
    private final BodyFixture fixture;

    private final double mass;
    private final double speed;


    public ParticleParams(double fieldSize, double[] params) {
        this.fieldSize = fieldSize;

        this.radius = params[0];
        this.fixture = new BodyFixture(Geometry.createCircle(radius));
        fixture.setFilter(new CategoryFilter(2, Long.MAX_VALUE));

        this.mass = params[1];
        this.speed = params[2];
    }

    public BodyFixture getFixture() {
        return this.fixture;
    }

    public double[] getParams() {
        return new double[]{fieldSize, radius, mass, speed};
    }

    public Color getColor() {
        return this.color;
    }

    private Color getRandomColor() {
        Color[] colors = {RED, GREEN, BLUE, DARK_GRAY, BLACK};
        return colors[(int) (Math.random() * colors.length)];
    }
}
