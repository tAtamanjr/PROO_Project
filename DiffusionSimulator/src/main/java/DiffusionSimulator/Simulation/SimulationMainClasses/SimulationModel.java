package DiffusionSimulator.Simulation.SimulationMainClasses;

import static DiffusionSimulator.Simulation.Other.UsefulParametersAndMethods.colorForRightSideParticles;
import static DiffusionSimulator.Simulation.Other.UsefulParametersAndMethods.colorForLeftSideParticles;

import DiffusionSimulator.Simulation.SimulationObjects.Particle;
import DiffusionSimulator.Simulation.SimulationObjects.Walls;

import org.dyn4j.collision.CategoryFilter;

import org.dyn4j.dynamics.BodyFixture;
import org.dyn4j.dynamics.Body;

import org.dyn4j.geometry.Geometry;

import org.dyn4j.world.World;

import java.util.HashSet;

public class SimulationModel {
    private final World<Body> world;

    private final HashSet<Particle> leftSideParticles = new HashSet<>();
    private final HashSet<Particle> rightSideParticles = new HashSet<>();

    public SimulationModel(World<Body> world) {
        this.world = world;

        this.world.addBody(new Walls());
    }

    public void updateObjects(
            int leftSideParticlesAmount, int rightSideParticlesAmount,
            double leftSideParticlesSize, double leftSideParticlesMass, double leftSideParticlesSpeed,
            double rightSideParticlesSize, double rightSideParticlesMass, double rightSideParticlesSpeed
    ) {

        this.clear();

        for (int i = 0; i < leftSideParticlesAmount; i++) {
            Particle particle = new Particle(
                    colorForLeftSideParticles,
                    getFixture(leftSideParticlesSize),
                    leftSideParticlesMass,
                    leftSideParticlesSpeed
            );
            this.leftSideParticles.add(particle);
            this.world.addBody(particle);
        }

        for (int i = 0; i < rightSideParticlesAmount; i++) {
            Particle particle = new Particle(
                    colorForRightSideParticles,
                    getFixture(rightSideParticlesSize),
                    rightSideParticlesMass,
                    rightSideParticlesSpeed
            );
            this.rightSideParticles.add(particle);
            this.world.addBody(particle);
        }
    }

    public HashSet<Particle> getLeftSideParticles() {
        return this.leftSideParticles;
    }

    public HashSet<Particle> getRightSideParticles() {
        return this.rightSideParticles;
    }

    private void clear() {
        this.leftSideParticles.clear();
        this.rightSideParticles.clear();
    }

    private BodyFixture getFixture(double size) {
        BodyFixture fixture = new BodyFixture(Geometry.createCircle(size / 2));
        fixture.setFilter(new CategoryFilter(2, Long.MAX_VALUE));

        return fixture;
    }
}
