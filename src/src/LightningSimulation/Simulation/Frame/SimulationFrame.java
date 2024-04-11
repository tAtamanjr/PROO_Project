package LightningSimulation.Simulation.Frame;

import LightningSimulation.Other.Turtle;
import LightningSimulation.Simulation.Frame.Particles.Particle;

import static java.lang.Math.random;

public class SimulationFrame {
    Turtle myTurtle;
    private final int[] fieldSize;

    public SimulationFrame(int[] fieldSize) {
        this.fieldSize = fieldSize;
        myTurtle = new Turtle(fieldSize[0], fieldSize[1]);
        myTurtle.hide();
        myTurtle.up();
        myTurtle.speed(0);
        drawField();
    }

    public void drawParticle(Particle particle) {
        myTurtle.setPosition(particle.getX() - 200, particle.getY() - 200);
        myTurtle.penColor(particle.getColor());
        myTurtle.dot();
        particle.setX(random() * (fieldSize[0] - 100));
        particle.setY(random() * (fieldSize[1] - 100));
    }

    public void restart() {
        myTurtle.clear();
        drawField();
    }

    private void drawField() {
        myTurtle.setPosition(0, -((double) fieldSize[1] / 2));
        myTurtle.penColor("black");
        myTurtle.width(3);
        myTurtle.down();
        myTurtle.setPosition(0, -((double) fieldSize[1] / 2) + 30);
        myTurtle.dot();
        myTurtle.up();
        myTurtle.width(5);
        myTurtle.setPosition(-25, ((double) fieldSize[1] / 2) - 15);
        myTurtle.dot();
        myTurtle.width(8);
        myTurtle.setPosition(-15, ((double) fieldSize[1] / 2) - 20);
        myTurtle.dot();
        myTurtle.width(8);
        myTurtle.setPosition(-5, ((double) fieldSize[1] / 2) - 10);
        myTurtle.dot();
        myTurtle.width(8);
        myTurtle.setPosition(5, ((double) fieldSize[1] / 2) - 20);
        myTurtle.dot();
        myTurtle.width(8);
        myTurtle.setPosition(15, ((double) fieldSize[1] / 2) - 10);
        myTurtle.dot();
        myTurtle.width(5);
        myTurtle.setPosition(25, ((double) fieldSize[1] / 2) - 15);
        myTurtle.dot();
        myTurtle.width(2);
    }
}
