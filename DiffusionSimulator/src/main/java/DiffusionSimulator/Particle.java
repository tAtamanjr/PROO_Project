package DiffusionSimulator;

import java.util.Vector;

public class Particle {
    public double mass;
    public Vector<Double> velocity;

    public Particle(double mass, double vx, double vy) {
        this.mass = mass;
        this.velocity = new Vector<Double>();
        velocity.add(vx);
        velocity.add(vy);
    }
}
