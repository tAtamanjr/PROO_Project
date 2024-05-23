package DiffusionSimulator.SimulationClasses.SimulationObjects;

import static java.awt.Color.GRAY;

import org.dyn4j.dynamics.BodyFixture;
import org.dyn4j.geometry.Circle;
import org.dyn4j.geometry.Vector2;
import org.dyn4j.world.World;

import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;
import java.awt.Graphics2D;

public class Particle extends SimulationBody {
    public Particle(ParticleParams params, World<SimulationBody> world) {
        super(GRAY);

        this.addFixture(params.fixture);
        this.setMass(params.massType);
        this.setLinearVelocity(Math.random() * params.linearVelocity - params.linearVelocity / 2,
                               Math.random() * params.linearVelocity - params.linearVelocity / 2);
        this.setLinearDamping(params.linearDamping);
        this.setAngularDamping(params.angularDamping);
        this.translate(Math.random() * (params.fieldSize - params.radius * 2) - (params.fieldSize - params.radius) / 2,
                       Math.random() * (params.fieldSize - params.radius * 2) - (params.fieldSize - params.radius) / 2);

        world.addBody(this);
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
}
