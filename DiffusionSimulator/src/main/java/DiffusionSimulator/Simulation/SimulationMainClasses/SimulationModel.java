package DiffusionSimulator.Simulation.SimulationMainClasses;

import static DiffusionSimulator.Simulation.Other.UsefulParametersAndMethods.colorForRightSideParticles;
import static DiffusionSimulator.Simulation.Other.UsefulParametersAndMethods.colorForLeftSideParticles;

import DiffusionSimulator.Simulation.Other.ParticlesParameters;
import DiffusionSimulator.Simulation.Other.SimulationParameters;
import DiffusionSimulator.Simulation.SimulationObjects.Particle;
import DiffusionSimulator.Simulation.SimulationObjects.Walls;

import java.util.HashSet;

public class SimulationModel {
    private final Walls walls = new Walls();

    private final HashSet<Particle> leftSideParticles;
    private final HashSet<Particle> rightSideParticles;

    public SimulationModel() {
        leftSideParticles = new HashSet<>();
        rightSideParticles = new HashSet<>();
    }

    public void setObjects(SimulationParameters simulationParameters) {
        this.leftSideParticles.clear();
        this.rightSideParticles.clear();

        ParticlesParameters parametersForLeftSideParticles = new ParticlesParameters(
                colorForLeftSideParticles,
                simulationParameters.getLeftSideParticlesParameters()
        );

        for (int i = 0; i < simulationParameters.getLeftSideParticlesAmount(); i++) {
            Particle particle = new Particle(parametersForLeftSideParticles);
            this.leftSideParticles.add(particle);
        }

        ParticlesParameters parametersForRightSideParticles = new ParticlesParameters(
                colorForRightSideParticles,
                simulationParameters.getRightSideParticlesParameters()
        );

        for (int i = 0; i < simulationParameters.getRightSideParticlesAmount(); i++) {
            Particle particle = new Particle(parametersForRightSideParticles);
            this.rightSideParticles.add(particle);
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
