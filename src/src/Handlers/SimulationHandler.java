package Handlers;

import Frames.SimulationFrame;
import Particles.AirParticle;
import Particles.Particle;

import java.util.ArrayList;

public class SimulationHandler {
    private final ArrayList<Particle> particles;
    private final int[] fieldSize;
    private final SimulationFrame field;
    private boolean action = true;

    public SimulationHandler(int[] fieldSize) {
         particles = new ArrayList<>();
         field = new SimulationFrame(fieldSize);
         this.fieldSize = fieldSize;
         for (int i = 0; i < 100; i++) {
             particles.add(new AirParticle(fieldSize) {
             });
         }
    }

    public void show() {
        for (Particle p : particles) {
            field.drawParticle(p);
        }
        if(action) {this.show();}
    }

    public void setAction(boolean action) {this.action = action;}
}
