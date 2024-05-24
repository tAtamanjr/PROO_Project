package DiffusionSimulator.SimulationClasses.Other.ParentClasses;

import org.dyn4j.dynamics.BodyFixture;
import org.dyn4j.dynamics.Body;

import java.awt.geom.AffineTransform;
import java.awt.Graphics2D;
import java.awt.Color;

public abstract class SimulationBody extends Body {
	protected final Color color;

	public SimulationBody(Color color) {
		this.color = color;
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

	protected abstract void renderFixture(Graphics2D g, double scale, BodyFixture fixture);
}
