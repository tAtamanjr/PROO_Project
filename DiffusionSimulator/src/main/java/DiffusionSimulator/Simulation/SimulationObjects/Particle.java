package DiffusionSimulator.Simulation.SimulationObjects;

import org.dyn4j.dynamics.BodyFixture;
import org.dyn4j.dynamics.Body;

import org.dyn4j.geometry.Vector2;
import org.dyn4j.geometry.Circle;
import org.dyn4j.geometry.Mass;

import java.awt.geom.AffineTransform;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;

import java.awt.Graphics2D;
import java.awt.Color;

import static DiffusionSimulator.Simulation.Other.UsefulParametersAndMethods.*;

public class Particle extends Body {
    private final Color color;
    private final double mass;

    public Particle(Color color, BodyFixture fixture, double mass, double speed, int side) {
        this.color = color;

        this.addFixture(fixture);

        if (side == 0) {
            this.translate(
                    -Math.random() * (fieldSize - fixture.getShape().getRadius()) / 2,
                    Math.random() * (fieldSize - fixture.getShape().getRadius() * 2)
                            - (fieldSize - fixture.getShape().getRadius()) / 2);
        } else {
            this.translate(
                    Math.random() * (fieldSize - fixture.getShape().getRadius()) / 2,
                    Math.random() * (fieldSize - fixture.getShape().getRadius() * 2)
                            - (fieldSize - fixture.getShape().getRadius()) / 2);
        }
        this.mass = mass;
        this.setMass(new Mass(this.getFixtures().getFirst().getShape().getCenter(), this.mass, 1));

        this.setLinearVelocity(getVelocityForParticle(speed));
    }

    public double mass() {
        return this.mass;
    }

    public Vector2 velocity() {
        return this.getLinearVelocity();
    }

    public void render(Graphics2D g) {
        AffineTransform ot = g.getTransform();

        AffineTransform lt = new AffineTransform();

        lt.translate(this.transform.getTranslationX(), this.transform.getTranslationY());
        lt.rotate(this.transform.getRotationAngle());
        g.transform(lt);

        for (BodyFixture fixture : this.fixtures) {
            this.renderFixture(g, fixture);
        }
        g.setTransform(ot);
    }

    private void renderFixture(Graphics2D g, BodyFixture fixture) {
        Circle circle = (Circle) fixture.getShape();
        double radius = circle.getRadius();
        double radius2 = radius * 2;
        Vector2 center = circle.getCenter();

        Ellipse2D.Double c = new Ellipse2D.Double(
                (center.x - radius), (center.y - radius),
                radius2, radius2
        );
        g.setColor(this.color);
        g.fill(c);
    }
}
