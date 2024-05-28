package DiffusionSimulator.Simulation;

import static DiffusionSimulator.Simulation.Other.UsefulParametersAndMethods.colorForRightSideParticles;
import static DiffusionSimulator.Simulation.Other.UsefulParametersAndMethods.colorForLeftSideParticles;

import DiffusionSimulator.Simulation.Other.ParticlesParameters;
import DiffusionSimulator.Simulation.Other.SimulationParameters;
import DiffusionSimulator.Simulation.SimulationObjects.Particle;
import DiffusionSimulator.Simulation.SimulationObjects.Walls;

import org.dyn4j.dynamics.Body;

import org.dyn4j.world.World;

import java.util.HashSet;

public class SimulationModel {
    private final World<Body> world;

    private final Walls walls = new Walls();

    private final HashSet<Particle> leftSideParticles;
    private final HashSet<Particle> rightSideParticles;

    public SimulationModel(World<Body> world) {
        this.world = world;

        leftSideParticles = new HashSet<>();
        rightSideParticles = new HashSet<>();
    }

    public void setObjects(SimulationParameters simulationParameters) {
        this.world.removeAllBodiesAndJoints();
        this.leftSideParticles.clear();
        this.rightSideParticles.clear();

        this.world.addBody(this.walls);

        ParticlesParameters parametersForLeftSideParticles = new ParticlesParameters(
                colorForLeftSideParticles,
                simulationParameters.getLeftSideParticlesParameters()
        );

        for (int i = 0; i < simulationParameters.getLeftSideParticlesAmount(); i++) {
            Particle particle = new Particle(parametersForLeftSideParticles);
            this.leftSideParticles.add(particle);
            this.world.addBody(particle);
        }

        ParticlesParameters parametersForRightSideParticles = new ParticlesParameters(
                colorForRightSideParticles,
                simulationParameters.getRightSideParticlesParameters()
        );

        for (int i = 0; i < simulationParameters.getRightSideParticlesAmount(); i++) {
            Particle particle = new Particle(parametersForRightSideParticles);
            this.rightSideParticles.add(particle);
            this.world.addBody(particle);
        }
    }

    public Walls getWalls() {
        return this.walls;
    }

    public HashSet<Particle> getLeftSideParticles() {
        return this.leftSideParticles;
    }

    public HashSet<Particle> getRightSideParticles() {
        return this.rightSideParticles;
    }
}
