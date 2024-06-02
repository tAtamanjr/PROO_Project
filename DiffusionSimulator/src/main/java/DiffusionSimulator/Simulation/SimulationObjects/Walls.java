package DiffusionSimulator.Simulation.SimulationObjects;

import static DiffusionSimulator.Simulation.Other.UsefulParametersAndMethods.fieldSize;

import static org.dyn4j.geometry.MassType.INFINITE;

import org.dyn4j.geometry.Geometry;
import org.dyn4j.geometry.Vector2;
import org.dyn4j.geometry.Link;

import org.dyn4j.dynamics.Body;

import java.util.List;

public class Walls extends Body {
    public Walls() {
        this.setMass(INFINITE);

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
    }
}
