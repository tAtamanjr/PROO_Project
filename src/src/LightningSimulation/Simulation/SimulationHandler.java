package LightningSimulation.Simulation;

import LightningSimulation.Simulation.Frame.SimulationFrame;
import LightningSimulation.Simulation.Frame.Particles.AirParticle;
import LightningSimulation.Simulation.Frame.Particles.Particle;

import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

public class SimulationHandler {
    private final ArrayList<Particle> particles;
    private ArrayList<int[]> road = new ArrayList<>();
    private final SimulationFrame field;
    private final int[] cloudPosition = new int[]{0, 235};
    private final int[] lightningСonductorPosition = new int[]{0, -220};
    private boolean action = true;

    public SimulationHandler(int[] fieldSize) {
        particles = new ArrayList<>();
        field = new SimulationFrame(fieldSize);
        for (int i = 0; i < 100; i++) {
            particles.add(new AirParticle(fieldSize) {
            });
        }
    }

    public void show() {
        for (Particle p : particles) {
            field.drawParticle(p);
        }
        try {
            TimeUnit.SECONDS.sleep(2);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        if (action) {
            field.restart();
            this.show();
        }
    }

    public void makeRoad() {
        road.add(cloudPosition);
        while (true) {
            road.add(lightningСonductorPosition);
            for (Particle p : particles) {
                break;
            }
            if (road.getLast() == lightningСonductorPosition) {
                break;
            }
        }
        road = new ArrayList<>();
    }

    public void setAction(boolean action) {
        this.action = action;
    }
}
