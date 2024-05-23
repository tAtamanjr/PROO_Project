package DiffusionSimulator.SimulationClasses.SimulationObjects;

import org.dyn4j.collision.CategoryFilter;

import org.dyn4j.dynamics.BodyFixture;

import org.dyn4j.geometry.MassType;
import org.dyn4j.geometry.Geometry;

public class ParticleParams {
    public double fieldSize;

    public double radius;
    public BodyFixture fixture;

    public MassType massType = MassType.NORMAL;
    public double linearVelocity;
    public double linearDamping;
    public double angularDamping;

    public ParticleParams(double density, double restitution, double radius,
                          double linearVelocity, double linearDamping, double angularDamping,
                          double fieldSize) {
        this.fieldSize = fieldSize;

        this.radius = radius;
        this.fixture = new BodyFixture(Geometry.createCircle(radius));
        fixture.setDensity(density);
        fixture.setRestitution(restitution);
        fixture.setFilter(new CategoryFilter(2, Long.MAX_VALUE));

        this.linearVelocity = linearVelocity;
        this.linearDamping = linearDamping;
        this.angularDamping = angularDamping;
    }
}
