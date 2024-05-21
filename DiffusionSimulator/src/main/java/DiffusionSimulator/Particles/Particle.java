package DiffusionSimulator.Particles;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.geom.Ellipse2D;

import DiffusionSimulator.Framework.Graphics2DRenderer;
import org.dyn4j.dynamics.Body;
import org.dyn4j.dynamics.BodyFixture;
import org.dyn4j.geometry.Circle;
import org.dyn4j.geometry.Convex;

public class Particle extends Body {
    protected Color color;

    public Particle() {
        this.color = Graphics2DRenderer.getRandomColor();
    }

    public Particle(Color color) {
        this.color = color;
    }

    public void render(Graphics2D g) {
        this.render(g, 1, this.color);
    }

    public void render(Graphics2D g, double scale) {
        this.render(g, scale, this.color);
    }

    public void render(Graphics2D g, double scale, Color color) {
        final int pr = 4;

        AffineTransform ot = g.getTransform();

        AffineTransform lt = new AffineTransform();
        lt.translate(this.transform.getTranslationX() * scale, this.transform.getTranslationY() * scale);
        lt.rotate(this.transform.getRotationAngle());

        g.transform(lt);

        for (BodyFixture fixture : this.fixtures) {
            this.renderFixture(g, scale, fixture, color);
        }

        Ellipse2D.Double ce = new Ellipse2D.Double(
                this.getLocalCenter().x * scale - pr * 0.5,
                this.getLocalCenter().y * scale - pr * 0.5,
                pr,
                pr);
        g.setColor(Color.WHITE);
        g.fill(ce);
        g.setColor(Color.DARK_GRAY);
        g.draw(ce);

        g.setTransform(ot);
    }

    protected void renderFixture(Graphics2D g, double scale, BodyFixture fixture, Color color) {
        Convex convex = fixture.getShape();

        if (this.isAtRest()) {
            color = color.brighter();
        }

        Graphics2DRenderer.render(g, convex, scale, color);
    }

    public Color getColor() {
        return this.color;
    }

    public void setColor(Color color) {
        this.color = color;
    }
}
