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

    public void updateObjects(int lspa, int rspa,
                              double lsps, double lspm, double lspse,
                              double rsps, double rspm, double rspse) {
        this.clear();

        addParticles(
                0, lspa,
                lsps, lspm, lspse
        );

        addParticles(
                1, rspa,
                rsps, rspm, rspse
        );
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
                       speed
               );
               this.addParticle(op, particle);
           }
    }
}
