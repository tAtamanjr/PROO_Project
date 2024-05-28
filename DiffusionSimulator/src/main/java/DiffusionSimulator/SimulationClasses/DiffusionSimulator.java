package DiffusionSimulator.SimulationClasses;

import DiffusionSimulator.Simulation.Other.SimulationParameters;
import DiffusionSimulator.SimulationClasses.Other.ParentClasses.SimulationFrame;

import org.dyn4j.world.World;

public class DiffusionSimulator extends SimulationFrame {

	public static void main(String[] args) {
		DiffusionSimulator simulation = new DiffusionSimulator();
		simulation.run();
	}

	public DiffusionSimulator() {
		super("Diffusion Simulator");
	}

	protected void initializeWorld() {
		this.world.setGravity(World.ZERO_GRAVITY);

		this.model.updateObjects(sp);
	}
}
