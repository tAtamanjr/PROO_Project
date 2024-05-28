package DiffusionSimulator.Simulation.SimulationObjects;

import static DiffusionSimulator.Simulation.Other.UsefulParametersAndMethods.getVelocityForParticle;
import static DiffusionSimulator.Simulation.Other.UsefulParametersAndMethods.fieldSize;

import DiffusionSimulator.Simulation.Other.ParticlesParameters;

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

public class Particle extends Body {
    private final Color color;

    public Particle(ParticlesParameters parameters) {
        this.color = parameters.getColor();

        this.addFixture(parameters.getFixture());

        this.translate(
                Math.random() * (fieldSize - parameters.getFixture().getShape().getRadius() * 2)
                        - (fieldSize - parameters.getFixture().getShape().getRadius()) / 2,
                Math.random() * (fieldSize - parameters.getFixture().getShape().getRadius() * 2)
                        - (fieldSize - parameters.getFixture().getShape().getRadius()) / 2);

        this.setMass(new Mass(this.getFixtures().getFirst().getShape().getCenter(), parameters.getMass(), 1));

        this.setLinearVelocity(getVelocityForParticle(parameters.getSpeed()));
    }

    public void render(Graphics2D g, double scale) {
        AffineTransform ot = g.getTransform();

        AffineTransform lt = new AffineTransform();

        lt.translate(this.transform.getTranslationX() * scale, this.transform.getTranslationY() * scale);
        lt.rotate(this.transform.getRotationAngle());
        g.transform(lt);

        for (BodyFixture fixture : this.fixtures) {
            this.renderFixture(g, scale, fixture);
        }
        g.setTransform(ot);
    }

    private void renderFixture(Graphics2D g, double scale, BodyFixture fixture) {
        Circle circle = (Circle) fixture.getShape();
        double radius = circle.getRadius();
        double radius2 = radius * 2 * scale;
        Vector2 center = circle.getCenter();

        Ellipse2D.Double c = new Ellipse2D.Double(
                (center.x - radius) * scale, (center.y - radius) * scale,
                radius2, radius2
        );
        g.setColor(this.color);
        g.fill(c);

        Line2D.Double line = new Line2D.Double(
                center.x * scale, center.y * scale,
                (center.x + radius) * scale, center.y * scale);
        g.draw(line);
    }
}
