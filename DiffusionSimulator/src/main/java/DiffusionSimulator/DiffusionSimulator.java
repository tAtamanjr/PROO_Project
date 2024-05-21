package DiffusionSimulator;

import DiffusionSimulator.Framework.Camera;
import DiffusionSimulator.Framework.SimulationFrame;

import DiffusionSimulator.Particles.Particle;
import org.dyn4j.collision.CategoryFilter;
import org.dyn4j.dynamics.BodyFixture;
import org.dyn4j.geometry.Geometry;
import org.dyn4j.geometry.Link;
import org.dyn4j.geometry.MassType;
import org.dyn4j.geometry.Vector2;

import java.util.List;

public class DiffusionSimulator extends SimulationFrame {
    private static final CategoryFilter ALL = new CategoryFilter(1, Long.MAX_VALUE);
    private static final CategoryFilter BALL = new CategoryFilter(2, Long.MAX_VALUE);
    private static final CategoryFilter PIN = new CategoryFilter(4, 1 | 2 | 8);
    private static final CategoryFilter NOT_BALL = new CategoryFilter(8, 1 | 4);

    public DiffusionSimulator() {
        super("Diffusion Simulator");
    }

    protected void initializeWorld() {
        Particle floor = new Particle();
        BodyFixture fixture = floor.addFixture(Geometry.createRectangle(15.0, 0.2), 0.9);
        fixture.setFilter(ALL);
        floor.setMass(MassType.INFINITE);
        this.world.addBody(floor);

        Particle wall = new Particle();
        fixture = wall.addFixture(Geometry.createRectangle(0.2, 3.0));
        fixture.setFilter(NOT_BALL);
        wall.setMass(MassType.INFINITE);
        wall.translate(7.0, 1.5);
        this.world.addBody(wall);

        Particle top = new Particle();
        fixture = top.addFixture(Geometry.createRectangle(2.0, 0.2));
        fixture.setFilter(ALL);
        fixture = top.addFixture(Geometry.createRectangle(1.0, 0.2));
        fixture.setFilter(ALL);
        fixture.getShape().rotate(Math.toDegrees(60));
        fixture.getShape().translate(-1.25, -0.25);
        top.setMass(MassType.INFINITE);
        top.translate(6.0, 2.0);
        this.world.addBody(top);

        Particle channel = new Particle();
        Vector2[] verts = new Vector2[] {
                new Vector2(7.0, 0.5),
                new Vector2(8.0, 0.5),
                new Vector2(8.5, 0.25),
                new Vector2(9.0, 0.0),
                new Vector2(8.5, -0.25),
                new Vector2(8.0, -0.5),
                new Vector2(-8.0, -1.0),
                new Vector2(-9.0, -0.5),
                new Vector2(-10.0, 0.0),
                new Vector2(-9.0, 0.5),
                new Vector2(-8.0, 1.0)
        };
        List<Link> links = Geometry.createLinks(verts, false);
        for (Link link : links) {
            channel.addFixture(link);
        }
        channel.setMass(MassType.INFINITE);
        this.world.addBody(channel);

        Particle bowlingBall = new Particle();
        fixture = new BodyFixture(Geometry.createCircle(0.109));
        fixture.setDensity(194.82);
        fixture.setRestitution(0.5);
        fixture.setFilter(BALL);
        bowlingBall.addFixture(fixture);
        bowlingBall.setMass(MassType.NORMAL);
        bowlingBall.setLinearVelocity(new Vector2(10.0, 0.0));
        bowlingBall.setAngularDamping(0.5);
        bowlingBall.translate(-3.0, 0.1);
        this.world.addBody(bowlingBall);

        // create some pins
        double x = 6;
        for (int i = 0; i < 10; i++) {
            Particle pin = new Particle();
            BodyFixture bf = pin.addFixture(Geometry.createRectangle(0.1, 0.5), 2.0, 0.5, 0.6);
            bf.setFilter(PIN);
            pin.setMass(MassType.NORMAL);
            pin.translate(x, 0.1 + 0.25);
            this.world.addBody(pin);
            x += 0.06;
        }
    }

    protected void initializeSettings() {}

    protected void initializeCamera(Camera camera) {
        super.initializeCamera(camera);
        camera.scale = 64.0;
        camera.offsetX = -150.0;
        camera.offsetY = -100.0;
    }

    public static void main(String[] args) {
        DiffusionSimulator simulation = new DiffusionSimulator();
        simulation.run();
    }
}
