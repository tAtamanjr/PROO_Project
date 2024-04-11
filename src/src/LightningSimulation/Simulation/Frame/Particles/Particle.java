package LightningSimulation.Simulation.Frame.Particles;

import static java.lang.Math.random;

abstract public class Particle {
    protected double x;
    protected double y;
    protected String color;

    public Particle(int[] fieldSize) {
        this.x = random() * (fieldSize[0] - 100);
        this.y = random() * (fieldSize[1] - 100);
    }

    public double getX() {
        return this.x;
    }

    public double getY() {
        return this.y;
    }

    public String getColor() {
        return this.color;
    }

    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }

    public void setPosition(double[] newPosition) {
        this.x = newPosition[0];
        this.y = newPosition[1];
    }
}
