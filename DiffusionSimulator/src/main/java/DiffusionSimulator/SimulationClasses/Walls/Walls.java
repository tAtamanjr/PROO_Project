package DiffusionSimulator.SimulationClasses.Walls;

import static org.dyn4j.geometry.MassType.INFINITE;
import static java.awt.Color.BLACK;

import DiffusionSimulator.SimulationClasses.Other.ParentClasses.SimulationBody;
import org.dyn4j.dynamics.BodyFixture;
import org.dyn4j.geometry.Geometry;
import org.dyn4j.geometry.Vector2;
import org.dyn4j.geometry.Link;

import java.awt.Graphics2D;
import java.util.List;

public class Walls extends SimulationBody {
    public Walls(double fieldSize) {
        super(BLACK);

        Vector2[] walls = new Vector2[] {
                new Vector2( fieldSize / 2,  fieldSize / 2),
                new Vector2( fieldSize / 2, -fieldSize / 2),
                new Vector2(-fieldSize / 2, -fieldSize / 2),
                new Vector2(-fieldSize / 2,  fieldSize / 2),
                new Vector2( fieldSize / 2,  fieldSize / 2)
        };

        List<Link> links = Geometry.createLinks(walls, false);
        for (Link link : links) {
            this.addFixture(link);
        }
        this.setMass(INFINITE);
    }

    protected void renderFixture(Graphics2D g, double scale, BodyFixture fixture) {}
}
