package Frames;

import OtherClasses.Turtle;
import Particles.Particle;

import static java.lang.Math.random;

public class SimulationFrame {
    Turtle myTurtle;
    private final int[] fieldSize;

    public SimulationFrame(int[] fieldSize) {
        this.fieldSize = fieldSize;
        myTurtle = new Turtle(fieldSize[0], fieldSize[1]);
        myTurtle.hide();
        myTurtle.up();
        myTurtle.speed(0.5);
    }

    public void drawParticle(Particle particle) {
        myTurtle.setPosition(particle.getX() - 250, particle.getY() - 250);
        myTurtle.penColor("white");
        myTurtle.width(2);
        myTurtle.dot();
        particle.setX(random() * fieldSize[0]);
        particle.setY(random() * fieldSize[1]);
        myTurtle.setPosition(particle.getX() - 250, particle.getY() - 250);
        myTurtle.penColor(particle.getColor());
        myTurtle.width(1.5);
        myTurtle.dot();
    }
}
