package DiffusionSimulator.SimulationClasses.Particles;

import static java.awt.Color.GRAY;

import DiffusionSimulator.SimulationClasses.Other.ParentClasses.SimulationBody;
import org.dyn4j.dynamics.BodyFixture;
import org.dyn4j.geometry.Mass;
import org.dyn4j.geometry.Vector2;
import org.dyn4j.geometry.Circle;

import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;
import java.awt.Graphics2D;

public class Particle extends SimulationBody {
    public Particle(ParticleParams params) {
        super(params.getColor());

        double[] parameters = params.getParams();

        this.addFixture(params.getFixture());

        this.translate(Math.random() * (parameters[0] - parameters[1] * 2) - (parameters[0] - parameters[1]) / 2,
                       Math.random() * (parameters[0] - parameters[1] * 2) - (parameters[0] - parameters[1]) / 2);

        this.setMass(new Mass(this.getFixtures().getFirst().getShape().getCenter(), parameters[2], 1));

        this.setLinearVelocity(getVelocity(parameters[3]));
    }

    protected void renderFixture(Graphics2D g, double scale, BodyFixture fixture) {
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

    private Vector2 getVelocity(double speed) {
        double x = Math.random() * speed - speed / 2;
        double y = ((Math.random() <= 0.5) ? -1 : 1) * Math.sqrt(speed * speed - x * x);

        return new Vector2(x, y);
    }
}
