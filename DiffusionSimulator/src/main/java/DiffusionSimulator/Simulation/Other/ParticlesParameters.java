package DiffusionSimulator.Simulation.Other;

import org.dyn4j.collision.CategoryFilter;
import org.dyn4j.dynamics.BodyFixture;
import org.dyn4j.geometry.Geometry;

import java.awt.Color;

public class ParticlesParameters {
    private final Color color;

    private final BodyFixture fixture;

    private final double mass;
    private final double speed;

    public ParticlesParameters(Color color, double[] parameters) {
        this.color = color;

        this.fixture = new BodyFixture(Geometry.createCircle(parameters[0] / 2));
        this.fixture.setFilter(new CategoryFilter(2, Long.MAX_VALUE));

        this.mass = parameters[1];
        this.speed = parameters[2];
    }

    public Color getColor() {
        return this.color;
    }

    public BodyFixture getFixture() {
        return this.fixture;
    }

    public double getMass() {
        return this.mass;
    }

    public double getSpeed() {
        return this.speed;
    }
}
