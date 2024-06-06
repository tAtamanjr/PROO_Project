package DiffusionSimulator.Simulation.SimulationMainClasses;

import static DiffusionSimulator.Simulation.Other.UsefulParametersAndMethods.colorForRightSideParticles;
import static DiffusionSimulator.Simulation.Other.UsefulParametersAndMethods.colorForLeftSideParticles;

import DiffusionSimulator.Simulation.SimulationObjects.Particle;
import DiffusionSimulator.Simulation.SimulationObjects.Walls;

import DiffusionSimulator.Simulation.Other.SimulationParameters;

import org.dyn4j.collision.CategoryFilter;

import org.dyn4j.dynamics.BodyFixture;
import org.dyn4j.dynamics.Body;

import org.dyn4j.geometry.Geometry;

import org.dyn4j.world.World;

import java.util.HashSet;

public class SimulationModel {
    private final World<Body> world;
    private boolean active = false;

    private SimulationParameters simulationParameters;

    private final HashSet<Particle> leftSideParticles = new HashSet<>();
    private final HashSet<Particle> rightSideParticles = new HashSet<>();

    public SimulationModel(World<Body> world) {
        this.world = world;
    }

    public void updateObjects() {
        this.active = false;
        this.clear();

        this.world.addBody(new Walls());

        addParticles(
                0, simulationParameters.leftAmount(),
                simulationParameters.leftSize(), simulationParameters.leftMass(), simulationParameters.leftSpeed()
        );

        addParticles(
                1, simulationParameters.rightAmount(),
                simulationParameters.rightSize(), simulationParameters.rightMass(), simulationParameters.rightSpeed()
        );
        this.active = true;
    }

    public HashSet<Particle> getParticles() {
        if(!this.active) return null;
        HashSet<Particle> particles = new HashSet<>();
        particles.addAll(leftSideParticles);
        particles.addAll(rightSideParticles);
        return particles;
    }

    public void setSimulationParameters(SimulationParameters sp) {
        this.simulationParameters = sp;
    }

    private void clear() {
        this.leftSideParticles.clear();
        this.rightSideParticles.clear();
    }

    private BodyFixture getFixture(double size) {
        BodyFixture fixture = new BodyFixture(Geometry.createCircle(size / 2));
        fixture.setFilter(new CategoryFilter(2, Long.MAX_VALUE));
        fixture.setRestitutionVelocity(0.001);
        fixture.setDensity(217.97925);
        fixture.setRestitution(0.9);

        return fixture;
    }

    private void addParticle(int op, Particle particle) {
        if (op == 0) {
            this.leftSideParticles.add(particle);
        } else {
            this.rightSideParticles.add(particle);
        }
        this.world.addBody(particle);
    }

    private void addParticles(int op, int amount, double size, double mass, double speed) {
           for (int i = 0; i < amount; i++) {
               Particle particle = new Particle(
                       ((op == 0) ? colorForLeftSideParticles : colorForRightSideParticles),
                       getFixture(size),
                       mass,
                       speed * 5.0,
                       op
               );
               this.addParticle(op, particle);
           }
    }
}
