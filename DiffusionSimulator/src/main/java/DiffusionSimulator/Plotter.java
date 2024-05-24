package DiffusionSimulator;

import java.awt.*;
import java.util.*;
import javax.swing.*;

public class Plotter extends JPanel {
    private ArrayList<Particle> inputData;
    private ArrayList<Double> energyData;
    
    private double epsilon = 20;

    private LinkedHashMap<Double,Integer> energyHistogram;

    public Plotter(double epsilon) {

        inputData = new ArrayList<>();

        energyData = new ArrayList<>();

        energyHistogram = new LinkedHashMap<>();
        
    }

    public ArrayList<Double> getEnergyData() {
        return energyData;
    }

    public void setEspislon(double newEpsilon) {
        this.epsilon = newEpsilon;
    }

    public void calculateData (ArrayList<Particle> inputData) {

        this.inputData = new ArrayList<>(inputData);

        inputData.forEach(particle -> energyData.add((particle.mass * (Math.pow(particle.velocity.get(0), 2) + Math.pow(particle.velocity.get(1), 2)))/2));
        
        double maxEnergy = Collections.max(energyData);

        for (double i = 1; i <= maxEnergy/epsilon + 1; i++) {
            energyHistogram.put(i*epsilon, 0);
        }

        for(Double energyScaleKey : energyHistogram.keySet()) {
            for (Double energyInputValue : energyData) {
                if (Math.abs(energyScaleKey - energyInputValue) < epsilon) {
                    energyHistogram.put(energyScaleKey, energyHistogram.get(energyScaleKey) + 1);
                }
            }
        }
    }
}