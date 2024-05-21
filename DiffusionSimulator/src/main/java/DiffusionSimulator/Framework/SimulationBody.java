package DiffusionSimulator.Framework;

import org.dyn4j.dynamics.BodyFixture;
import org.dyn4j.dynamics.Body;

import org.dyn4j.geometry.Convex;

import java.awt.geom.AffineTransform;

import java.awt.Graphics2D;
import java.awt.Color;

public class SimulationBody extends Body {
	private final Color color;

	public SimulationBody(Color color) {
		this.color = color;
	}

	public Color getColor() {
		return this.color;
	}

	public void render(Graphics2D g, double scale, Color color) {
		AffineTransform ot = g.getTransform();
		
		AffineTransform lt = new AffineTransform();

		lt.translate(this.transform.getTranslationX() * scale, this.transform.getTranslationY() * scale);
		lt.rotate(this.transform.getRotationAngle());
		g.transform(lt);

		for (BodyFixture fixture : this.fixtures) {
			this.renderFixture(g, scale, fixture, color);
		}
		g.setTransform(ot);
	}

	private void renderFixture(Graphics2D g, double scale, BodyFixture fixture, Color color) {
		Convex convex = fixture.getShape();
		Graphics2DRenderer.render(g, convex, scale, color);
	}
}
