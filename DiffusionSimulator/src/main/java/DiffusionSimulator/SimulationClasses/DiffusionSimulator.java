package DiffusionSimulator.SimulationClasses;

import DiffusionSimulator.SimulationClasses.Other.ParentClasses.SimulationFrame;

import DiffusionSimulator.Simulation.SimulationMainClasses.SimulationModel;

import org.dyn4j.world.World;

public class DiffusionSimulator extends SimulationFrame {
	private final SimulationModel model;

	public static void main(String[] args) {
		DiffusionSimulator simulation = new DiffusionSimulator();
		simulation.run();
	}

	public DiffusionSimulator() {
		super("Diffusion Simulator");

		this.model = new SimulationModel(this.world);
	}

	protected void initializeWorld() {
		this.world.setGravity(World.ZERO_GRAVITY);

		this.model.updateObjects(
				100,
				100,
				4,
				1,
				100,
				6,
				2,
				150
		);
	}
}
