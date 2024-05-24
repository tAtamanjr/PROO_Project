package DiffusionSimulator;

import java.awt.*;
import java.util.*;
import javax.swing.*;

public class Plotter extends JPanel implements Runnable {
    private ArrayList<Particle> inputData;
    private ArrayList<Double> energyData;
    
    private double epsilon = 20;

    //private LinkedHashMap energyHistogram;

    private ArrayList<Double> energyScale;
    private ArrayList<Integer> energyCount;

    public Plotter(double epsilon) {

        inputData = new ArrayList<>();

        energyData = new ArrayList<>();
        
        energyScale = new ArrayList<>();

        energyCount = new ArrayList<>();
        
    }

    public ArrayList<Double> getEnergyData() {
        return energyData;
    }

    public ArrayList<Integer> getEnergyCount() {
        return energyCount;
    }

    public void setEspislon(double newEpsilon) {
        this.epsilon = newEpsilon;
    }

    private void calculateData (ArrayList<Particle> inputData) {

        this.inputData = new ArrayList<>(inputData);

        inputData.forEach(particle -> energyData.add((particle.mass * (Math.pow(particle.velocity.get(0), 2) + Math.pow(particle.velocity.get(1), 2)))/2));
        
        double maxEnergy = Collections.max(energyData);

        for (double i = 1; i <= maxEnergy/epsilon + 1; i++) {
            energyScale.add(i*epsilon);
        }

        for (int i = 0; i <= energyScale.size(); i++) {
            energyCount.add(i, 0);
        }

        for (int i =  0; i < energyScale.size(); i++) {
            for (Double energyInputValue : energyData) {
                if (Math.abs(energyScale.get(i) - energyInputValue) < epsilon) {
                    energyCount.set(i,energyCount.get(i) + 1);
                }
            }
        }

    }

    @Override
    public void run() {
        
        calculateData(inputData);

    }
}