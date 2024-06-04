package DiffusionSimulator;

import DiffusionSimulator.Simulation.SimulationMainClasses.SimulationModel;
import DiffusionSimulator.Simulation.SimulationObjects.Particle;

import java.util.*;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class PlotDataModel implements Runnable{

    private ArrayList<Double> energyData;
    private HashMap<Integer,Integer> energyHistogram;

    private SimulationModel model;
    private HashSet<Particle> inputData;
    private double maxEnergy = 0;
    private int maxEnergyCount = 0;
    private int numberOfParticles = 0;

    private int xScalePoints = 10;
    private int yScalePoints = 10;

    private PlotFrame view = null;
    private int refreshPeriod = 5;

    public PlotDataModel(SimulationModel model, int xScalePoints, int yScalePoints, int refreshPeriod) {

        energyData = new ArrayList<>();

        energyHistogram = new LinkedHashMap<>();

        this.model = model;

        if (xScalePoints > 0) {
            this.xScalePoints = xScalePoints;
        }

        if (yScalePoints > 0) {
            this.yScalePoints = yScalePoints;
        }
        
        if (refreshPeriod > 0) {
            this.refreshPeriod = refreshPeriod;
        }
        
    }

    //Getters

    public double getMaxEnergy() {
        return maxEnergy;
    }

    public int getNumberOfParticles() {
        return numberOfParticles;
    }

    public int getMaxEnergyCount() {
        return maxEnergyCount;
    }

    public HashMap<Integer,Integer> getEnergyMap() {
        return energyHistogram;
    }

    public int getXScale() {
        return xScalePoints;
    }

    public int getYScale() {
        return yScalePoints;
    }

    public void setView(PlotFrame v) { 
        view = v; 
    }

    public void calculateData() {
        energyData.clear();
        energyHistogram.clear();

        inputData = model.getParticles();
        numberOfParticles = inputData.size();

        inputData.forEach(particle -> energyData.add((particle.mass() * (Math.pow(particle.velocity().x, 2) + Math.pow(particle.velocity().y, 2)))/2));

        maxEnergy = Collections.max(energyData);

        //Add rescaled X points if not already present
        for (Double inputEnergyPoint : energyData) {
            if (!(energyHistogram.containsValue(inputEnergyPoint.intValue()))) {
                energyHistogram.put((int)((((double)xScalePoints)/maxEnergy)*inputEnergyPoint.doubleValue()), 0);
            }
        }

        //Assign Y values
        for(Integer energyScaleKey : energyHistogram.keySet()) {
            for (Double energyInputValue : energyData) {
                if ((int)((((double)xScalePoints)/maxEnergy)*energyInputValue.doubleValue()) == energyScaleKey) {
                    energyHistogram.put(energyScaleKey, energyHistogram.get(energyScaleKey) + 1);
                }
            }
        }

        Map.Entry<Integer,Integer> maxEnergyCountEntry = null;

        for(Map.Entry<Integer,Integer> energyCount : energyHistogram.entrySet()) {

			if (maxEnergyCountEntry == null || energyCount.getValue().compareTo(maxEnergyCountEntry.getValue()) > 0)
			{
				maxEnergyCountEntry = energyCount;
			}
		}

        maxEnergyCount = maxEnergyCountEntry.getValue();

        //Rescale Y
        for(Integer energyScaleKey : energyHistogram.keySet()) {
            energyHistogram.put(energyScaleKey, ((yScalePoints/maxEnergyCount) * energyHistogram.get(energyScaleKey)));
        }
    }

    public void run() {
        while(true) {
            try {
                Thread.sleep(refreshPeriod);
            } 
            catch (InterruptedException ie) { 
                JOptionPane.showMessageDialog(new JFrame(), "Interruption has occured!");
            }
            calculateData();
            view.repaint();
        }
    }   
}