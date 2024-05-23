package DiffusionSimulator.SimulationClasses;

import DiffusionSimulator.SimulationClasses.SimulationObjects.SimulationFrame;
import DiffusionSimulator.SimulationClasses.SimulationObjects.ParticleParams;
import DiffusionSimulator.SimulationClasses.SimulationObjects.SimulationBody;
import DiffusionSimulator.SimulationClasses.SimulationObjects.Particle;
import DiffusionSimulator.SimulationClasses.SimulationObjects.Walls;

import org.dyn4j.world.World;

import java.util.ArrayList;

public class DiffusionSimulator extends SimulationFrame {
	final double fieldSize = 200;

	public static void main(String[] args) {
		DiffusionSimulator simulation = new DiffusionSimulator();
		simulation.run();
	}

	public DiffusionSimulator() {
		super("Diffusion Simulator");
	}

	protected void initializeWorld() {
		this.world.setGravity(World.ZERO_GRAVITY);
		this.world.addBody(new Walls(this.fieldSize));

		ParticleParams params = new ParticleParams(
				5,
				100,
				3,
				100,
				0,
				0,
				this.fieldSize
		);

		ArrayList<SimulationBody> particles = new ArrayList<>();
		for (int i = 0; i < 100; i++) {
			particles.add(new Particle(params, this.world));
		}
	}
}
