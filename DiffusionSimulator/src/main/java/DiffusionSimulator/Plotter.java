package DiffusionSimulator;

import java.awt.*;
import java.util.*;
import javax.swing.*;

public class Plotter extends JPanel {
    private ArrayList<Particle> inputData;
    private ArrayList<Double> energiesData;
    private ArrayList<Integer> energyCount;

    public Plotter(ArrayList<Particle> inputData) {
        this.inputData = new ArrayList<>(inputData);
        this.energiesData = new ArrayList<>();
        this.energyCount = new ArrayList<>();

        inputData.forEach(particle -> energiesData.add((particle.mass * (Math.pow(particle.velocity.get(0), 2) + Math.pow(particle.velocity.get(1), 2)))/2));
    }

    public ArrayList<Double> getEnergiesData() {
        return energiesData;
    }
}