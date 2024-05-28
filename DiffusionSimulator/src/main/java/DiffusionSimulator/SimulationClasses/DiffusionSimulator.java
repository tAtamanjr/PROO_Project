package DiffusionSimulator.SimulationClasses;

import DiffusionSimulator.Simulation.SimulationObjects.Particle;
import DiffusionSimulator.SimulationClasses.Other.ParentClasses.SimulationFrame;

import DiffusionSimulator.Simulation.Other.SimulationParameters;

import DiffusionSimulator.Simulation.SimulationMainClasses.SimulationModel;

import org.dyn4j.world.World;

public class DiffusionSimulator extends SimulationFrame {
	private final SimulationModel model;

	final SimulationParameters simulationParameters = new SimulationParameters(
			100,
			4,
			1,
			50,
			100,
			6,
			2,
			70);

	public static void main(String[] args) {
		DiffusionSimulator simulation = new DiffusionSimulator();
		simulation.run();
	}

	public DiffusionSimulator() {
		super("Diffusion Simulator");

		this.model = new SimulationModel();
	}

	protected void initializeWorld() {
		this.world.setGravity(World.ZERO_GRAVITY);

		this.model.setObjects(simulationParameters);

		this.world.addBody(this.model.getWalls());

		for (Particle particle : this.model.getLeftSideParticles()) {
			world.addBody(particle);
		}

		for (Particle particle : this.model.getRightSideParticles()) {
			world.addBody(particle);
		}
	}
}
