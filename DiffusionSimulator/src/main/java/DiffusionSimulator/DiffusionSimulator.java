package DiffusionSimulator;

import DiffusionSimulator.Framework.SimulationFrame;
import DiffusionSimulator.Framework.SimulationBody;
import DiffusionSimulator.Framework.Camera;

import org.dyn4j.collision.CategoryFilter;

import org.dyn4j.dynamics.BodyFixture;

import org.dyn4j.geometry.Geometry;
import org.dyn4j.geometry.MassType;
import org.dyn4j.geometry.Vector2;
import org.dyn4j.geometry.Link;

import org.dyn4j.world.World;

import java.util.ArrayList;
import java.util.List;

import java.awt.*;

public class DiffusionSimulator extends SimulationFrame {
	private static final CategoryFilter ALL = new CategoryFilter(1, Long.MAX_VALUE);
	private static final CategoryFilter BALL = new CategoryFilter(2, Long.MAX_VALUE);

	public static void main(String[] args) {
		DiffusionSimulator simulation = new DiffusionSimulator();
		simulation.run();
	}

	public DiffusionSimulator() {
		super("Diffusion Simulator");
	}

	protected void initializeWorld() {
		this.world.setGravity(World.ZERO_GRAVITY);
		SimulationBody floor = new SimulationBody(Color.BLACK);
		BodyFixture fixture = floor.addFixture(Geometry.createRectangle(15.0, 0.2), 0.9);
		fixture.setFilter(ALL);

		SimulationBody channel = new SimulationBody(Color.BLACK);
		Vector2[] walls = new Vector2[] {
				new Vector2(10.0, 10.0),
				new Vector2(10.0, -10.0),
				new Vector2(-10.0, -10.0),
				new Vector2(-10.0, 10.0),
				new Vector2(10.0, 10.0),
		};
		List<Link> links = Geometry.createLinks(walls, false);
		for (Link link : links) {
			channel.addFixture(link);
		}
		channel.setMass(MassType.INFINITE);
		this.world.addBody(channel);

		fixture = new BodyFixture(Geometry.createCircle(0.5));
		fixture.setDensity(1000);
		fixture.setRestitution(0.5);
		fixture.setFilter(BALL);

		ArrayList<SimulationBody> particles = new ArrayList<>();
		for (int i = 0; i < 100; i++) {
			particles.add(new SimulationBody(Color.GRAY));
		}

		for (SimulationBody particle : particles) {
			particle.addFixture(fixture);
			particle.setMass(MassType.NORMAL);
			particle.setLinearVelocity(new Vector2(Math.random() * 20 - 10, Math.random() * 20 - 10));
			particle.setAngularDamping(0.01);
			particle.translate(Math.random() * 10 - 5, Math.random() * 10 - 5);
			this.world.addBody(particle);
		}
	}
	
	protected void initializeCamera(Camera camera) {
		super.initializeCamera(camera);
		camera.scale = 30;
		camera.offsetX = 0;
		camera.offsetY = 0;
	}
}
