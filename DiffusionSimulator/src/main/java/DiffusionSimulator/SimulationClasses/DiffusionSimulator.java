package DiffusionSimulator.SimulationClasses;

import DiffusionSimulator.SimulationClasses.Particles.ParticleParams;
import DiffusionSimulator.SimulationClasses.Other.ParentClasses.SimulationFrame;
import DiffusionSimulator.SimulationClasses.Particles.Particle;
import DiffusionSimulator.SimulationClasses.Particles.SimulationParams;
import DiffusionSimulator.SimulationClasses.Walls.Walls;

import org.dyn4j.world.World;

public class DiffusionSimulator extends SimulationFrame {
	final SimulationParams simParams = new SimulationParams(4, 1, 100, 100, 8, 2, 200, 50);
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

		ParticleParams params1 = new ParticleParams(fieldSize, simParams.getParticles1());

		for (int i = 0; i < simParams.getCount1(); i++) {
			world.addBody(new Particle(params1));
		}

		ParticleParams params2 = new ParticleParams(fieldSize, simParams.getParticles2());

		for (int i = 0; i < simParams.getCount2(); i++) {
			world.addBody(new Particle(params2));
		}
	}
}
